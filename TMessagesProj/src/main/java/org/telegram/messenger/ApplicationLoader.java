/*
 * This is the source code of Telegram for Android v. 5.x.x.
 * It is licensed under GNU GPL v. 2 or later.
 * You should have received a copy of the license in this archive (see LICENSE).
 *
 * Copyright Nikolai Kudashov, 2013-2018.
 */

package org.telegram.messenger;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;

import org.json.JSONObject;
import org.telegram.messenger.utils.Choreographer60FpsContent;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.ConnectionsManager;
import vpn.sdk.VpnSDK;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.ForegroundDetector;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.IUpdateLayout;
import org.telegram.ui.LauncherIconController;

import java.io.File;
import java.util.Locale;

public class ApplicationLoader extends Application {

    public static ApplicationLoader applicationLoaderInstance;

    @SuppressLint("StaticFieldLeak")
    public static volatile Context applicationContext;
    public static volatile NetworkInfo currentNetworkInfo;
    public static volatile Handler applicationHandler;

    private static ConnectivityManager connectivityManager;
    private static volatile boolean applicationInited = false;
    private static volatile  ConnectivityManager.NetworkCallback networkCallback;
    private static long lastNetworkCheckTypeTime;
    private static int lastKnownNetworkType = -1;

    public static long startTime;

    public static volatile boolean isScreenOn = false;
    public static volatile boolean mainInterfacePaused = true;
    public static volatile boolean mainInterfaceStopped = true;
    public static volatile boolean externalInterfacePaused = true;
    public static volatile boolean mainInterfacePausedStageQueue = true;
    public static boolean canDrawOverlays;
    public static volatile long mainInterfacePausedStageQueueTime;

    private static PushListenerController.IPushListenerServiceProvider pushProvider;
    private static IMapsProvider mapsProvider;
    private static ILocationServiceProvider locationServiceProvider;

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        // PrimeGram: was only called from onCreate() - too late on some OEM launchers/API levels,
        // where the very first Activity window (and on API 31+, the SplashScreen-API preview) can
        // already be resolving its theme/background off the process's Configuration before
        // Application.onCreate() ever runs. attachBaseContext() is the earliest hook this class
        // gets called at all, so this is the earliest point our own dark/light preference can
        // possibly beat the OS's own uiMode default to that resolution.
        PrimeLaunchTheme.applyEarly();
    }

    public static ILocationServiceProvider getLocationServiceProvider() {
        if (locationServiceProvider == null) {
            locationServiceProvider = applicationLoaderInstance.onCreateLocationServiceProvider();
            locationServiceProvider.init(applicationContext);
        }
        return locationServiceProvider;
    }

    protected ILocationServiceProvider onCreateLocationServiceProvider() {
        return new GoogleLocationProvider();
    }

    public static IMapsProvider getMapsProvider() {
        if (mapsProvider == null) {
            mapsProvider = applicationLoaderInstance.onCreateMapsProvider();
        }
        return mapsProvider;
    }

    protected IMapsProvider onCreateMapsProvider() {
        return new GoogleMapsProvider();
    }

    public static PushListenerController.IPushListenerServiceProvider getPushProvider() {
        if (pushProvider == null) {
            pushProvider = applicationLoaderInstance.onCreatePushProvider();
        }
        return pushProvider;
    }

    protected PushListenerController.IPushListenerServiceProvider onCreatePushProvider() {
        return PushListenerController.GooglePushListenerServiceProvider.INSTANCE;
    }

    public static String getApplicationId() {
        return applicationLoaderInstance.onGetApplicationId();
    }

    protected String onGetApplicationId() {
        return null;
    }

    public static boolean isHuaweiStoreBuild() {
        return applicationLoaderInstance.isHuaweiBuild();
    }

    public static boolean isStandaloneBuild() {
        return applicationLoaderInstance.isStandalone();
    }

    public static boolean isBetaBuild() {
        return applicationLoaderInstance.isBeta();
    }

    public static boolean isAndroidTestEnvironment() {
        return applicationLoaderInstance.isAndroidTestEnv();
    }

    protected boolean isHuaweiBuild() {
        return false;
    }

    protected boolean isStandalone() {
        return false;
    }

    protected boolean isBeta() {
        return false;
    }

    protected boolean isAndroidTestEnv() {
        return false;
    }

    public static File getFilesDirFixed() {
        for (int a = 0; a < 10; a++) {
            File path = ApplicationLoader.applicationContext.getFilesDir();
            if (path != null) {
                return path;
            }
        }
        try {
            ApplicationInfo info = applicationContext.getApplicationInfo();
            File path = new File(info.dataDir, "files");
            path.mkdirs();
            return path;
        } catch (Exception e) {
            FileLog.e(e);
        }
        return new File("/data/data/org.telegram.messenger/files");
    }

    public static File getFilesDirFixed(String child) {
        try {
            File path = getFilesDirFixed();
            File dir = new File(path, child);
            dir.mkdirs();

            return dir;
        } catch (Exception e) {
            FileLog.e(e);
        }
        return null;
    }

    public static void postInitApplication() {
        if (applicationInited || applicationContext == null) {
            return;
        }
        // PrimeGram PIN gate: deliberately checked before applicationInited is set, not after -
        // a locked launch must be able to retry this same call once the gate clears, not be
        // permanently short-circuited by the flag this method sets for itself on a real run.
        // Nothing past this point (controllers, DB, network) starts until the gate is cleared.
        if (!PrimePinSession.isUnlocked()) {
            return;
        }
        applicationInited = true;
        NativeLoader.initNativeLibs(ApplicationLoader.applicationContext);
        PrimeStartupTrace.mark("postInitApplication: native libs");

        try {
            LocaleController.getInstance(); //TODO improve
        } catch (Exception e) {
            e.printStackTrace();
        }
        PrimeStartupTrace.mark("postInitApplication: locale");

        try {
            connectivityManager = (ConnectivityManager) ApplicationLoader.applicationContext.getSystemService(Context.CONNECTIVITY_SERVICE);
            BroadcastReceiver networkStateReceiver = new BroadcastReceiver() {
                @Override
                public void onReceive(Context context, Intent intent) {
                    try {
                        currentNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    } catch (Throwable ignore) {

                    }

                    boolean isSlow = isConnectionSlow();
                    Utilities.stageQueue.postRunnable(() -> {
                        for (int a = 0; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
                            // Without this guard the first network change would instantiate the very
                            // per-account stacks startup just avoided building.
                            if (!UserConfig.getInstance(a).isClientActivated()) {
                                continue;
                            }
                            ConnectionsManager.getInstance(a).checkConnection();
                            FileLoader.getInstance(a).onNetworkChanged(isSlow);
                        }
                        try {
                            VpnSDK.onNetworkChanged();
                        } catch (Throwable ignore) {}
                    });
                }
            };
            IntentFilter filter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
            if (Build.VERSION.SDK_INT >= 33) {
                ApplicationLoader.applicationContext.registerReceiver(networkStateReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
            } else {
                ApplicationLoader.applicationContext.registerReceiver(networkStateReceiver, filter);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            final IntentFilter filter = new IntentFilter(Intent.ACTION_SCREEN_ON);
            filter.addAction(Intent.ACTION_SCREEN_OFF);
            final BroadcastReceiver mReceiver = new ScreenReceiver();
            if (Build.VERSION.SDK_INT >= 33) {
                applicationContext.registerReceiver(mReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
            } else {
                applicationContext.registerReceiver(mReceiver, filter);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        LiteMode.registerBatteryReceiver();

        try {
            PowerManager pm = (PowerManager) ApplicationLoader.applicationContext.getSystemService(Context.POWER_SERVICE);
            isScreenOn = pm.isScreenOn();
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("screen state = " + isScreenOn);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        PrimeStartupTrace.mark("postInitApplication: receivers");
        SharedConfig.loadConfig();
        PrimeStartupTrace.mark("postInitApplication: SharedConfig.loadConfig");
        SharedConfig.loadProxyList();
        PrimeStartupTrace.mark("postInitApplication: proxy list");
        SharedPreferences mainconfig = applicationContext.getSharedPreferences("mainconfig", Context.MODE_PRIVATE);
        if (mainconfig.getBoolean("primegram_tgws_enabled", true) && !PrimeBackgroundProxy.shouldSkipColdStart()) {
            try {
                // postInitApplication() runs on the UI thread (see PushListenerController /
                // GcmPushListenerService, which call it from AndroidUtilities.runOnUIThread on
                // every cold-start push). Blocking here to wait for the socket to bind used to
                // stall push processing by up to 1.5s on every cold start. The service binds
                // its socket within milliseconds in practice, and if ConnectionsManager still
                // races ahead of it, onConnectionStateChanged() already detects an unbound
                // socket and restarts the service — so no synchronous wait is needed here.
                TgWsProxyService.startService(ApplicationLoader.applicationContext);
            } catch (Exception e) {
                FileLog.e("Failed to start TgWsProxyService", e);
            }
        }
        PrimeStartupTrace.mark("postInitApplication: proxy service started");
        SharedPrefsHelper.init(applicationContext);
        PrimeStartupTrace.mark("postInitApplication: SharedPrefsHelper");
        // PrimeGram: this used to build the whole per-account stack for every slot, logged in or
        // not - a MessagesController, a MessagesStorage (which opens and migrates a SQLite
        // database) and a native ConnectionsManager each. Empty slots paid the same price as real
        // ones, so the cost of starting up scaled with MAX_ACCOUNT_COUNT rather than with how many
        // accounts the user actually has.
        //
        // loadConfig() is just a SharedPreferences read, so it still runs for every slot - that is
        // what tells us whether the slot is in use. Everything after it is skipped for empty slots
        // and gets built on first real use instead, because all of these are lazy singletons.
        // Only the account being displayed is on the critical path. The others are needed for
        // notifications and for unsent messages, neither of which is worth a millisecond of the
        // first frame, so they are built once the list of chats is on screen.
        final int primaryAccount = UserConfig.selectedAccount;
        final java.util.ArrayList<Integer> deferredAccounts = new java.util.ArrayList<>();
        for (int a = 0; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
            final UserConfig config = UserConfig.getInstance(a);
            config.loadConfig();
            if (a != primaryAccount && config.isClientActivated()) {
                deferredAccounts.add(a);
            }
        }
        PrimeStartupTrace.mark("postInitApplication: user configs read");
        initAccountStack(primaryAccount);
        PrimeAutoDelete.ensureRegistered();
        GreyZone.ensureStrangerAutoLiftRegistered();
        PrimeStartupTrace.mark("postInitApplication: account stack built");
        SharedConfig.pushStringStatus = "__FIREBASE_GENERATING_SINCE_" + ConnectionsManager.getInstance(primaryAccount).getCurrentTime() + "__";
        PrimeStartupTrace.mark("postInitApplication: account " + primaryAccount + " ready, " + deferredAccounts.size() + " deferred");

        // A background account only has to be running if its notifications are wanted. When they
        // are not, it stays cold until the user switches to it, and switchToAccount() brings it up
        // through the same lazy singletons.
        if (!SharedConfig.showNotificationsForAllAccounts) {
            PrimeStartupTrace.mark("background accounts stay cold (notifications are current-account only)");
            deferredAccounts.clear();
        }

        if (!deferredAccounts.isEmpty()) {
            // Staggered rather than all at once: each account brings up its own storage thread and
            // its own network stack, and firing them together is what turns several accounts into
            // a stutter. 400 ms apart keeps them out of each other's way.
            final Runnable startDeferred = new Runnable() {
                private boolean started;
                @Override public void run() {
                    if (started) {
                        return;
                    }
                    started = true;
                    int delay = 0;
                    for (int account : deferredAccounts) {
                        AndroidUtilities.runOnUIThread(() -> {
                            initAccountStack(account);
                            ContactsController.getInstance(account).checkAppAccount();
                            DownloadController.getInstance(account);
                            PrimeStartupTrace.mark("background account " + account + " ready");
                        }, delay);
                        delay += 400;
                    }
                }
            };
            // The comment above (empty-slot skipping) already states the intent: background accounts
            // are "built once the list of chats is on screen". A fixed 2000 ms delay did NOT honour
            // that - on a real account the primary dialog load owns the storage read queue until
            // ~6 s, so the background account's own openDatabase landed right in the middle of it
            // (measured: background account up at ~3.2 s, dead centre of the 2.6-6.5 s dialog read).
            // Gate on the actual "dialogs visible" signal instead: the primary account's first
            // dialogsNeedReload that carries dialogs (DialogsActivity keys "dialogs visible" off the
            // same condition). A fixed fallback still fires so an account with no cached dialogs -
            // or any path that never posts the reload - always comes up.
            final int primary = primaryAccount;
            final NotificationCenter primaryNc = NotificationCenter.getInstance(primary);
            final NotificationCenter.NotificationCenterDelegate[] holder = new NotificationCenter.NotificationCenterDelegate[1];
            holder[0] = (id, account, args) -> {
                if (!MessagesController.getInstance(primary).getDialogs(0).isEmpty()) {
                    primaryNc.removeObserver(holder[0], NotificationCenter.dialogsNeedReload);
                    startDeferred.run();
                }
            };
            primaryNc.addObserver(holder[0], NotificationCenter.dialogsNeedReload);
            AndroidUtilities.runOnUIThread(() -> {
                primaryNc.removeObserver(holder[0], NotificationCenter.dialogsNeedReload);
                startDeferred.run();
            }, 10000);
        }

        ApplicationLoader app = (ApplicationLoader) ApplicationLoader.applicationContext;
        app.initPushServices();
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d("app initied");
        }

        MediaController.getInstance();
        // Only the displayed account here; the deferred ones do this as they come up. Note that
        // checkAppAccount() talks to the system AccountManager over IPC, so it is far from free.
        ContactsController.getInstance(primaryAccount).checkAppAccount();
        // PrimeGram: nothing needs DownloadController until the user actually views/downloads
        // media - deferred off the synchronous startup path the same way VpnSDK.setup() already
        // is above, instead of eagerly constructing it (and its Presets) before first paint. See
        // the "Cold Start Optimization" plan's Part 3.
        final int downloadControllerAccount = primaryAccount;
        Utilities.globalQueue.postRunnable(() ->
                AndroidUtilities.runOnUIThread(() -> DownloadController.getInstance(downloadControllerAccount)));
        PrimeStartupTrace.mark("postInitApplication: contacts and downloads ready");
        BillingController.getInstance().startConnection();
        // HTML widgets: the isolated engine's process up front, after the app's own start, so that a widget's first
        // frame does not wait for it.
        AndroidUtilities.runOnUIThread(() -> Utilities.globalQueue.postRunnable(() -> {
            org.telegram.utils.twidget.WidgetSandboxSession.prewarmEngine(applicationContext);
            org.telegram.ui.Dictation.DictationLid.ensureOnStartup(applicationContext);
        }), 3000);
        PrimeStartupTrace.mark("postInitApplication end");
    }

    /**
     * Brings one account's stack up. Every one of these is a lazy singleton, so simply asking for
     * it is what creates it; the ordering here is the one the original startup loop used.
     */
    private static void initAccountStack(int account) {
        MessagesController.getInstance(account);
        ConnectionsManager.getInstance(account);
        TLRPC.User user = UserConfig.getInstance(account).getCurrentUser();
        if (user != null) {
            MessagesController.getInstance(account).putUser(user, true);
            SendMessagesHelper.getInstance(account).checkUnsentMessages();
            FeedReports.resume(account);
        }
    }

    public ApplicationLoader() {
        super();
    }

    @Override
    public void onCreate() {
        applicationLoaderInstance = this;
        try {
            applicationContext = getApplicationContext();
        } catch (Throwable ignore) {

        }

        // Already applied in attachBaseContext(), the earliest hook available - kept out of here
        // now, not duplicated.
        super.onCreate();
        // The widget engine's isolated process (and any Android isolated/AppZygote process) has no
        // UserManager, SharedPreferences, files, network or accounts: none of the client starts there.
        if (org.telegram.utils.twidget.WidgetEngineService.isEngineProcess()
                || (Build.VERSION.SDK_INT >= 28 && android.os.Process.isIsolated())) {
            return;
        }
        PrimeStartupTrace.mark("Application.onCreate");

        // As early as possible so it catches crashes from the rest of startup too, not just
        // ones that happen once the UI is up.
        PrimeCrashLog.install();
        if (PrimeLogOverlayState.isEnabled()) {
            PrimeLogCollector.start();
        }
        // PrimeGram E2E: registers the interactive handshake-prompt cell with
        // PrimeInteractiveCellRegistry once per process, before any chat could possibly
        // need to look it up.
        org.telegram.ui.Cells.PrimeE2EHandshakeCell.register();


        // Off the main thread on purpose: this is pure object construction (an HTTP client,
        // some repositories) for a proxy nobody has asked to use yet - there is no tunnel here,
        // that only gets built on first real use (see TunnelFactory.getTunnelManager's own
        // "do not call from the main thread" note). Measured at ~600ms, over 60% of
        // Application.onCreate, entirely because building the Ktor client engine is slow on a
        // cold JVM - nothing about it needs to finish before the chat list can appear. Same
        // "off the critical path" treatment PrimeVpnGuard.start and the push service already
        // get further down this method.
        Utilities.globalQueue.postRunnable(() -> {
            VpnSDK.setup(applicationContext, BuildVars.DEBUG_VERSION);
            PrimeStartupTrace.mark("VpnSDK.setup done");
            VpnSDK.setLogListener(new kotlin.jvm.functions.Function1<String, kotlin.Unit>() {
                @Override
                public kotlin.Unit invoke(String msg) {
                    org.telegram.messenger.TgWsProxyService.addLog("[VLESS] " + msg);
                    return kotlin.Unit.INSTANCE;
                }
            });
            // The xray runtime lives only as long as this process does - there is no
            // VpnService/foreground-service equivalent behind it (see vpn/proxy's own README,
            // which documents this call but it had gone missing here), so any process death
            // (OS/OEM background kill after some hours, low memory, a plain cold relaunch)
            // silently drops it with nothing to bring it back - the settings toggle then just
            // reflects reality ("off") until the user reopens that screen and flips it again.
            // Real users reported exactly this ("через несколько часов сам вырубается").
            // Resume iff the user had one of their own servers active last time - never
            // unconditionally, or this would silently re-enable something they turned off. The
            // old backend-issued "emergency" key is gone: with no server of the user's own
            // selected, whatever config is still stored came from that backend and is dropped.
            MessagesController.getGlobalMainSettings().edit().remove("primegram_emergency_vless_enabled").apply();
            final PrimeVpnServerStore.Server active = PrimeVpnServerStore.getActiveServer();
            if (active == null) {
                VpnSDK.forgetConfig();
            } else if (PrimeVpnServerStore.PROTOCOL_AWG.equals(active.protocol)) {
                // Only with VPN consent already granted: a cold start cannot show the dialog.
                if (android.net.VpnService.prepare(applicationContext) == null) {
                    VpnSDK.connectAwg(active.rawUrl, applicationContext.getPackageName(), null);
                    PrimeStartupTrace.mark("AmneziaWG resumed");
                }
            } else if (VpnSDK.startProxy()) {
                applyXrayProxyToConnectionsManager();
                PrimeStartupTrace.mark("VpnSDK.startProxy resumed");
            }
        });

        // PrimeGram Blocks: wire the interpreter's NotificationCenter observers for every
        // already-logged-in account, so a script's trigger fires from a cold start, not only
        // once some other screen happens to touch that account. Same activated-accounts guard
        // used for the network-change broadcast above. loadIfNeeded() previously only ran when
        // the user opened the "Блоки" screen, which meant an installed script's triggers stayed
        // silent (PrimeBlocksController.count() == 0) for anyone who never opened that screen -
        // it has to run here unconditionally instead.
        org.telegram.messenger.blocks.PrimeBlocksController.getInstance().loadIfNeeded();
        for (int a = 0; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
            if (UserConfig.getInstance(a).isClientActivated()) {
                org.telegram.messenger.blocks.PrimeBlocksRuntime.getInstance(a).attach();
            }
        }

        // AndroidUtilities must be initialized before FileLog
        final String helloWorld = AndroidUtilities.getHelloWorld();

        if (BuildVars.LOGS_ENABLED) {
            FileLog.d(helloWorld);
            FileLog.d("app start time = " + (startTime = SystemClock.elapsedRealtime()));
            try {
                final PackageInfo info = ApplicationLoader.applicationContext.getPackageManager().getPackageInfo(ApplicationLoader.applicationContext.getPackageName(), 0);
                final String abi;
                switch (info.versionCode % 10) {
                    case 1:
                    case 2:
                        abi = "store bundled " + Build.CPU_ABI + " " + Build.CPU_ABI2;
                        break;
                    default:
                    case 9:
                        if (ApplicationLoader.isStandaloneBuild()) {
                            abi = "direct " + Build.CPU_ABI + " " + Build.CPU_ABI2;
                        } else {
                            abi = "universal " + Build.CPU_ABI + " " + Build.CPU_ABI2;
                        }
                        break;
                }
                FileLog.d("buildVersion = " + String.format(Locale.US, "v%s (%d[%d]) %s", info.versionName, info.versionCode / 10, info.versionCode % 10, abi));
            } catch (Exception e) {
                FileLog.e(e);
            }
            FileLog.d("device = manufacturer=" + Build.MANUFACTURER + ", device=" + Build.DEVICE + ", model=" + Build.MODEL + ", product=" + Build.PRODUCT);
        }
        if (applicationContext == null) {
            applicationContext = getApplicationContext();
        }

        NativeLoader.initNativeLibs(ApplicationLoader.applicationContext);
        PrimeStartupTrace.mark("tgnet native libs loaded");

        try {
            ConnectionsManager.native_setJava(false);
        } catch (UnsatisfiedLinkError error) {
            throw new RuntimeException("can't load native libraries " +  Build.CPU_ABI + " lookup folder " + NativeLoader.getAbiFolder());
        }

        GreyZone.migrateLocalPremiumIfNeeded();
        new ForegroundDetector(this) {
            @Override
            public void onActivityStarted(Activity activity) {
                boolean wasInBackground = isBackground();
                super.onActivityStarted(activity);
                if (wasInBackground) {
                    ensureCurrentNetworkGet(true);
                }
            }
        };
        if (BuildConfig.DEBUG_VERSION) {
            new ANRDetector(FileLog::dumpANR);
        }

        if (BuildVars.LOGS_ENABLED) {
            FileLog.d("load libs time = " + (SystemClock.elapsedRealtime() - startTime));
        }

        applicationHandler = new Handler(applicationContext.getMainLooper());

        // PrimeGram Music: starts recording play history immediately, regardless of
        // whether the custom Music tab is even enabled yet - by the time a user turns
        // it on, "Recommended for you" already has real listening history to work from.
        // Must run after applicationHandler is set - NotificationCenter.addObserver
        // asserts against it in debug builds.
        org.telegram.messenger.music.PrimeMusicPlaybackTracker.register();
        org.telegram.messenger.music.PrimeEqualizer.register();

        // registerNetworkCallback is a real binder call into system_server - fine any time after
        // cold start, but doing it inline in onCreate was one more synchronous hop on the path
        // users felt as a startup freeze. Off the critical path, same as the push service below.
        applicationHandler.postDelayed(() -> PrimeVpnGuard.start(applicationContext), 1500);

        Utilities.globalQueue.postRunnable(ApplicationLoader::startPushService);

        LauncherIconController.tryFixLauncherIconIfNeeded();
        ProxyRotationController.init();

        //if (BuildConfig.DEBUG_PRIVATE_VERSION) {
        //    Choreographer60FpsContent.getInstance().addFrameCallback(debugEverySecondChecks, 1);
        //}
        PrimeStartupTrace.mark("Application.onCreate end");
        PrimeStartupTrace.startMainThreadWatchdog();
    }

    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        try {
            ImageLoader.getInstance().onTrimMemory(level);
        } catch (Throwable e) {
            FileLog.e(e);
        }
    }

    public static void applyXrayProxyToConnectionsManager() {
        ConnectionsManager.setProxySettings(
                true,
                VpnSDK.getProxySocksHost(),
                VpnSDK.getProxySocksPort(),
                "", "", ""
        );
    }

    private final Runnable debugEverySecondChecks = () -> AndroidUtilities.runOnUIThread(() -> {
        NotificationCenter.sanitize();
    });

    public static void startPushService() {
        SharedPreferences preferences = MessagesController.getGlobalNotificationsSettings();
        boolean enabled;
        if (preferences.contains("pushService")) {
            enabled = preferences.getBoolean("pushService", true);
        } else {
            enabled = MessagesController.getMainSettings(UserConfig.selectedAccount).getBoolean("keepAliveService", false);
        }
        if (enabled) {
            try {
                applicationContext.startService(new Intent(applicationContext, NotificationsService.class));
            } catch (Throwable ignore) {

            }
        } else {
            applicationContext.stopService(new Intent(applicationContext, NotificationsService.class));
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        // The widget engine's isolated process skips the client's start in onCreate, and so does every callback after it.
        if (org.telegram.utils.twidget.WidgetEngineService.isEngineProcess()) {
            return;
        }
        try {
            LocaleController.getInstance().onDeviceConfigurationChange(newConfig);
            AndroidUtilities.checkDisplaySize(applicationContext, newConfig);
            VideoCapturerDevice.checkScreenCapturerSize();
            AndroidUtilities.resetTabletFlag();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initPushServices() {
        AndroidUtilities.runOnUIThread(() -> {
            if (getPushProvider().hasServices()) {
                getPushProvider().onRequestPushToken();
            } else {
                if (BuildVars.LOGS_ENABLED) {
                    FileLog.d("No valid " + getPushProvider().getLogTitle() + " APK found.");
                }
                SharedConfig.pushStringStatus = "__NO_GOOGLE_PLAY_SERVICES__";
                PushListenerController.sendRegistrationToServer(getPushProvider().getPushType(), null);
            }
        }, 1000);
    }

    private boolean checkPlayServices() {
        try {
            int resultCode = GooglePlayServicesUtil.isGooglePlayServicesAvailable(this);
            return resultCode == ConnectionResult.SUCCESS;
        } catch (Exception e) {
            FileLog.e(e);
        }
        return true;
    }

    private static long lastNetworkCheck = -1;
    private static void ensureCurrentNetworkGet() {
        final long now = System.currentTimeMillis();
        ensureCurrentNetworkGet(now - lastNetworkCheck > 5000);
        lastNetworkCheck = now;
    }

    private static void ensureCurrentNetworkGet(boolean force) {
        if (force || currentNetworkInfo == null) {
            try {
                if (connectivityManager == null) {
                    connectivityManager = (ConnectivityManager) ApplicationLoader.applicationContext.getSystemService(Context.CONNECTIVITY_SERVICE);
                }
                currentNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    if (networkCallback == null) {
                        networkCallback = new ConnectivityManager.NetworkCallback() {
                            @Override
                            public void onAvailable(@NonNull Network network) {
                                lastKnownNetworkType = -1;
                            }

                            @Override
                            public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
                                lastKnownNetworkType = -1;
                            }
                        };
                        connectivityManager.registerDefaultNetworkCallback(networkCallback);
                    }
                }
            } catch (Throwable ignore) {

            }
        }
    }

    public static boolean isRoaming() {
        try {
            ensureCurrentNetworkGet(false);
            return currentNetworkInfo != null && currentNetworkInfo.isRoaming();
        } catch (Exception e) {
            FileLog.e(e);
        }
        return false;
    }

    public static boolean isConnectedOrConnectingToWiFi() {
        try {
            ensureCurrentNetworkGet(false);
            if (currentNetworkInfo != null && (currentNetworkInfo.getType() == ConnectivityManager.TYPE_WIFI || currentNetworkInfo.getType() == ConnectivityManager.TYPE_ETHERNET)) {
                NetworkInfo.State state = currentNetworkInfo.getState();
                if (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING || state == NetworkInfo.State.SUSPENDED) {
                    return true;
                }
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
        return false;
    }

    public static boolean isConnectedToWiFi() {
        try {
            ensureCurrentNetworkGet(false);
            if (currentNetworkInfo != null && (currentNetworkInfo.getType() == ConnectivityManager.TYPE_WIFI || currentNetworkInfo.getType() == ConnectivityManager.TYPE_ETHERNET) && currentNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                return true;
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
        return false;
    }

    public static boolean isConnectionSlow() {
        try {
            ensureCurrentNetworkGet(false);
            if (currentNetworkInfo != null && currentNetworkInfo.getType() == ConnectivityManager.TYPE_MOBILE) {
                switch (currentNetworkInfo.getSubtype()) {
                    case TelephonyManager.NETWORK_TYPE_1xRTT:
                    case TelephonyManager.NETWORK_TYPE_CDMA:
                    case TelephonyManager.NETWORK_TYPE_EDGE:
                    case TelephonyManager.NETWORK_TYPE_GPRS:
                    case TelephonyManager.NETWORK_TYPE_IDEN:
                        return true;
                }
            }
        } catch (Throwable ignore) {

        }
        return false;
    }

    public static int getAutodownloadNetworkType() {
        try {
            ensureCurrentNetworkGet(false);
            if (currentNetworkInfo == null) {
                return StatsController.TYPE_MOBILE;
            }
            if (currentNetworkInfo.getType() == ConnectivityManager.TYPE_WIFI || currentNetworkInfo.getType() == ConnectivityManager.TYPE_ETHERNET) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N && (lastKnownNetworkType == StatsController.TYPE_MOBILE || lastKnownNetworkType == StatsController.TYPE_WIFI) && System.currentTimeMillis() - lastNetworkCheckTypeTime < 5000) {
                    return lastKnownNetworkType;
                }
                if (connectivityManager.isActiveNetworkMetered()) {
                    lastKnownNetworkType = StatsController.TYPE_MOBILE;
                } else {
                    lastKnownNetworkType = StatsController.TYPE_WIFI;
                }
                lastNetworkCheckTypeTime = System.currentTimeMillis();
                return lastKnownNetworkType;
            }
            if (currentNetworkInfo.isRoaming()) {
                return StatsController.TYPE_ROAMING;
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
        return StatsController.TYPE_MOBILE;
    }

    public static int getCurrentNetworkType() {
        if (isConnectedOrConnectingToWiFi()) {
            return StatsController.TYPE_WIFI;
        } else if (isRoaming()) {
            return StatsController.TYPE_ROAMING;
        } else {
            return StatsController.TYPE_MOBILE;
        }
    }

    public static boolean isNetworkOnlineFast() {
        try {
            ensureCurrentNetworkGet(false);
            if (currentNetworkInfo == null) {
                return true;
            }
            if (currentNetworkInfo.isConnectedOrConnecting() || currentNetworkInfo.isAvailable()) {
                return true;
            }

            NetworkInfo netInfo = connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE);
            if (netInfo != null && netInfo.isConnectedOrConnecting()) {
                return true;
            } else {
                netInfo = connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI);
                if (netInfo != null && netInfo.isConnectedOrConnecting()) {
                    return true;
                }
            }
        } catch (Exception e) {
            FileLog.e(e);
            return true;
        }
        return false;
    }

    public static boolean isNetworkOnlineRealtime() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ApplicationLoader.applicationContext.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo netInfo = connectivityManager.getActiveNetworkInfo();
            if (netInfo != null && (netInfo.isConnectedOrConnecting() || netInfo.isAvailable())) {
                return true;
            }

            netInfo = connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE);

            if (netInfo != null && netInfo.isConnectedOrConnecting()) {
                return true;
            } else {
                netInfo = connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI);
                if (netInfo != null && netInfo.isConnectedOrConnecting()) {
                    return true;
                }
            }
        } catch (Exception e) {
            FileLog.e(e);
            return true;
        }
        return false;
    }

    public static boolean isNetworkOnline() {
        boolean result = isNetworkOnlineRealtime();
        if (BuildVars.DEBUG_PRIVATE_VERSION) {
            boolean result2 = isNetworkOnlineFast();
            if (result != result2) {
                FileLog.d("network online mismatch");
            }
        }
        return result;
    }

    public static void startAppCenter(Activity context) {
        applicationLoaderInstance.startAppCenterInternal(context);
    }

    public static void checkForUpdates() {
        applicationLoaderInstance.checkForUpdatesInternal();
    }

    public static void appCenterLog(Throwable e) {
        applicationLoaderInstance.appCenterLogInternal(e);
    }

    protected void appCenterLogInternal(Throwable e) {

    }

    protected void checkForUpdatesInternal() {

    }

    protected void startAppCenterInternal(Activity context) {

    }

    public static void logDualCamera(boolean success, boolean vendor) {
        applicationLoaderInstance.logDualCameraInternal(success, vendor);
    }

    protected void logDualCameraInternal(boolean success, boolean vendor) {

    }

    public boolean checkApkInstallPermissions(final Context context) {
        return false;
    }

    public boolean openApkInstall(Activity activity, TLRPC.Document document) {
        return false;
    }

    public boolean showUpdateAppPopup(Context context, TLRPC.TL_help_appUpdate update, int account) {
        return false;
    }

    public boolean showCustomUpdateAppPopup(Context context, BetaUpdate update, int account) {
        return false;
    }

    public IUpdateLayout takeUpdateLayout(Activity activity, ViewGroup sideMenuContainer) {
        return null;
    }

    public TLRPC.Update parseTLUpdate(int constructor) {
        return null;
    }

    public void processUpdate(int currentAccount, TLRPC.Update update) {

    }

    public boolean onSuggestionFill(String suggestion, CharSequence[] output, boolean[] closeable) {
        return false;
    }

    public boolean onSuggestionClick(String suggestion) {
        return false;
    }

    public void addItemOptions(ItemOptions itemOptions) {

    }

    public boolean checkRequestPermissionResult(int requestCode, String[] permissions, int[] grantResults) {
        return false;
    }

    public boolean consumePush(int account, JSONObject json) {
        return false;
    }

    public void onResume() {

    }

    public boolean onPause() {
        return false;
    }

    public BaseFragment openSettings(int n) {
        return null;
    }

    public boolean isCustomUpdate() {
        return false;
    }
    public void downloadUpdate() {}
    public void cancelDownloadingUpdate() {}
    public boolean isDownloadingUpdate() {
        return false;
    }
    public float getDownloadingUpdateProgress() {
        return 0.0f;
    }
    public void checkUpdate(boolean force, Runnable whenDone) {}
    public BetaUpdate getUpdate() {
        return null;
    }
    public File getDownloadedUpdateFile() {
        return null;
    }
}
