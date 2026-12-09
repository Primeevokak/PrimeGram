package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.InputType;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import vpn.sdk.VpnSDK;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.IconBackgroundColors;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import java.util.ArrayList;

public class PrimeGramSettingsActivity extends UniversalFragment {

    private static final int ID_LIMIT_FOLDERS = 1;
    private static final int ID_LIMIT_PINNED_FOLDER = 2;
    private static final int ID_LIMIT_PINNED_SAVED = 3;
    private static final int ID_LIMIT_CHANNELS = 4;
    private static final int ID_LIMIT_GIFS = 5;
    private static final int ID_LIMIT_STICKERS = 6;
    private static final int ID_LIMIT_CHATS_IN_FOLDER = 7;
    private static final int ID_LIMIT_PUBLIC_LINKS = 8;
    private static final int ID_LIMIT_CAPTION = 9;
    private static final int ID_LIMIT_ABOUT = 10;
    private static final int ID_SIDEBAR_ENABLED = 11;
    private static final int ID_SUPPORT_PROJECT = 12;
    private static final int ID_GRANT_PERMISSIONS = 13;
    private static final int ID_AUTO_UPDATES = 14;
    private static final int ID_CHECK_UPDATES = 15;
    private static final int ID_FEED_EXCLUDE_MUTED = 16;
    private static final int ID_FEED_EXCLUDE_ARCHIVED = 17;
    private static final int ID_EMERGENCY_PROXY = 18;
    private static final int ID_TGWS_PROXY = 20;
    private static final int ID_HW_ACCEL = 19;
    private static final int ID_BATTERY_OPTIMIZATION = 21;
    private static final int ID_MUSIC_SETTINGS = 22;
    private static final int ID_HIDE_PHONE = 23;
    private static final int ID_FAKE_PHONE = 24;
    private static final int ID_GREY_ZONE = 25;
    private static final int ID_MESSAGE_TAGS = 26;
    private static final int ID_SEARCH_PLUS = 27;
    private static final int ID_TEMP_SUBS = 28;
    private static final int ID_TEXT_TOOLBAR = 29;
    private static final int ID_BOT_LOGIN = 30;
    private static final int ID_LINK_PREVIEW = 31;
    private static final int ID_STARTUP_TRACE = 33;
    private static final int ID_PUSH_STATUS = 32;
    private static final int ID_FEED_HIDDEN = 34;
    private static final int ID_ADBLOCK = 35;
    private static final int ID_ADBLOCK_DNS = 36;
    private static final int ID_DNS_ENABLED = 37;
    private static final int ID_DNS_PRESET = 38;
    private static final int ID_LIMIT_RECENT_STICKERS = 39;
    private static final int ID_ONLINE_DOTS = 40;
    private static final int ID_STT_ENABLED = 41;
    private static final int ID_STT_SMART_DNS = 138;
    private static final int ID_STT_TOKEN = 42;
    private static final int ID_STT_ENDPOINT = 43;
    private static final int ID_STT_MODEL = 44;
    private static final int ID_RELATIVE_LAST_SEEN = 45;
    private static final int ID_NO_NUMBER_ROUNDING = 46;
    private static final int ID_TIME_WITH_SECONDS = 47;
    private static final int ID_HIDE_STORIES = 48;
    private static final int ID_HIDE_FAB = 49;
    private static final int ID_ARCHIVE_ON_PULL = 50;
    private static final int ID_DISABLE_UNARCHIVE_SWIPE = 51;
    private static final int ID_HIDE_SHARE_BUTTON = 52;
    private static final int ID_EDITED_AS_ICON = 53;
    private static final int ID_COMMA_AFTER_MENTION = 54;
    private static final int ID_HIDE_KEYBOARD_ON_SCROLL = 55;
    private static final int ID_STICKER_SIZE = 56;
    private static final int ID_HIDE_REACTIONS_CHANNELS = 57;
    private static final int ID_HIDE_REACTIONS_GROUPS = 58;
    private static final int ID_HIDE_REACTIONS_PRIVATE = 59;
    private static final int ID_HIDE_SEND_AS_PEER = 60;
    private static final int ID_SQUARE_FAB = 61;
    private static final int ID_HW_BENCHMARK = 62;
    private static final int ID_HIDE_STICKER_TIME = 63;
    private static final int ID_SHOW_ID_AND_DC = 64;
    private static final int ID_FORCE_SNOW = 65;
    private static final int ID_CENTER_TITLE = 66;
    private static final int ID_REMOVE_TAIL = 67;
    private static final int ID_DOUBLE_TAP = 68;
    private static final int ID_HIDE_ARCHIVE_FOLDER = 69;
    private static final int ID_HIDE_ALL_CHATS = 70;
    private static final int ID_AVATAR_CORNERS = 71;
    private static final int ID_ICON_PACKS = 139;
    private static final int ID_NON_ISLAND_UI = 140;
    private static final int ID_NAVIGATION_DRAWER = 141;
    private static final int ID_MAIN_TABS_COMPACT = 142;
    private static final int ID_MAIN_TABS_HIDE = 143;
    private static final int ID_VPN_GUARD = 144;
    private static final int ID_VPN_GUARD_WHITELIST = 145;
    private static final int ID_NARROW_NETWORK = 159;
    private static final int ID_WHATS_NEW = 146;
    private static final int ID_VLESS_CUSTOM_KEY = 147;
    private static final int ID_BATTERY_DIAG = 148;
    private static final int ID_VLESS_TOGGLE = 157;
    private static final int ID_FREE_KEY = 158;
    private static final int ID_UI_INSPECTOR = 149;
    private static final int ID_PERF_MONITOR = 150;
    private static final int ID_PERF_MONITOR_LOG = 151;
    private static final int ID_TGWS_BACKGROUND = 152;
    private static final int ID_TGWS_NOTIFICATION = 191;
    private static final int ID_CRASH_LOG_ENABLED = 153;
    private static final int ID_CRASH_LOG = 154;
    private static final int ID_PERF_SKIP_COUNT_REBIND = 155;
    private static final int ID_LAYOUT_ISOLATION = 156;
    private static final int ID_ADBLOCK_UPDATE = 72;
    private static final int ID_LOCKSCREEN_CALLS = 73;
    private static final int ID_MENU_SAVE = 74;
    private static final int ID_MENU_DETAILS = 75;
    private static final int ID_SENDER_MINI_AVATARS = 76;
    private static final int ID_ADMIN_SHORTCUTS = 77;
    private static final int ID_TRANSLATE_PROVIDER = 78;
    private static final int ID_SAVE_ROUND_VOICE = 79;
    private static final int ID_SEND_UNCOMPRESSED = 80;
    private static final int ID_CACHE = 81;
    private static final int ID_VIDEO_QUALITY = 82;
    private static final int ID_PRELOAD_VIDEO_MOBILE = 83;
    private static final int ID_AUTODOWNLOAD = 84;
    private static final int ID_WHISPER_ENABLED = 85;
    private static final int ID_WHISPER_MODEL = 86;
    private static final int ID_WHISPER_DOWNLOAD = 87;
    private static final int ID_WHISPER_LANGUAGE = 88;
    private static final int ID_WHISPER_PREFER = 111;
    private static final int ID_ROUND_VIDEO_REAR = 89;
    private static final int ID_CAMERA2 = 90;
    private static final int ID_LIVE_PREVIEW = 91;
    private static final int ID_CHAT_PREVIEW = 106;
    private static final int ID_DOUBLE_TAP_CARDS = 92;
    private static final int ID_STICKER_SIZE_CARDS = 93;
    private static final int ID_TRANSLATOR_CARDS = 94;
    private static final int ID_VIDEO_QUALITY_CARDS = 95;
    // Deliberately NOT reusing ID_SQUARE_FAB/ID_SENDER_MINI_AVATARS/ID_CENTER_TITLE/
    // ID_REMOVE_TAIL/ID_HIDE_STICKER_TIME for the card versions below: those ids are still in
    // primeTweakKeyFor()'s table for the old plain-switch rows, and onClick() unconditionally
    // flips whatever that table maps an id to. Reusing them would double-toggle the value
    // whenever a card view's own onSelected happened to also let the click reach onClick().
    private static final int ID_FAB_SHAPE_CARDS = 112;
    private static final int ID_SENDER_AVATAR_CARDS = 113;
    private static final int ID_HEADER_ALIGN_CARDS = 114;
    private static final int ID_BUBBLE_TAIL_CARDS = 115;
    private static final int ID_STICKER_TIME_CARDS = 116;
    private static final int ID_BUBBLE_RADIUS_EDITOR = 117;
    private static final int ID_DESIGN_SYSTEM_CARDS = 118;
    /** Ids for the explanation cells, kept clear of everything else. */
    private static final int ID_LOGS_ENABLED = 96;
    private static final int ID_HIDE_SETTINGS_HEADER = 97;
    private static final int ID_MAIN_TITLE_USERNAME = 98;
    private static final int ID_HIDE_EMOJI_STATUS = 99;
    private static final int ID_OPTIMIZATIONS = 100;
    private static final int ID_DOUBLE_TAP_REACTION = 101;
    private static final int ID_STICKER_SIZE_SLIDER = 102;
    private static final int ID_SIDEBAR_ZONE = 103;
    private static final int ID_PLUGINS = 104;
    private static final int ID_BLOCKS = 119;
    private static final int ID_TGWS_SETTINGS = 105;
    private static final int ID_TOOLBAR_BUTTONS = 107;
    private static final int ID_GUIDE = 108;
    private static final int ID_BIGFILE = 109;
    private static final int ID_BIGFILE_EXPERIMENTAL = 110;
    private static final int ID_PIN_ENABLE = 160;
    private static final int ID_PIN_LOCK_POLICY = 161;
    private static final int ID_PIN_DISABLE = 162;
    private static final int ID_PIN_EMERGENCY = 163;
    private static final int ID_AUTO_DELETE_ENABLE = 164;
    private static final int ID_AUTO_DELETE_PERIOD = 165;
    private static final int ID_ANON_FILENAMES = 166;
    private static final int ID_STRIP_METADATA = 167;
    private static final int ID_PIN_EMERGENCY_DISABLE = 168;
    private static final int ID_HIDE_NOTIFICATION_TEXT = 169;
    private static final int ID_LOG_OVERLAY = 170;
    private static final int ID_DOWNLOAD_BOOST = 171;
    private static final int ID_MUSIC_TAB_SHOWN = 172;
    private static final int ID_MUSIC_PLAYER_SETTINGS = 173;

    // ── The guided tour ────────────────────────────────────────────────────────────────────
    //
    // The script lives here, next to the section and row ids it points at, so a renumbered row
    // breaks the compiler rather than quietly aiming the tour at the wrong switch.
    //
    // Chosen by one rule: does the row's own name tell you what it does? "Снег круглый год"
    // needs no explanation and is not here. "Зона активации", "TgWs-сервер" and "Плагины" are
    // here because a user has no way to guess. Expanded well past its original eleven stops - a
    // bundled row that used to get one shared paragraph for three settings ("Три настройки
    // архива", "Фон, батарея и VPN") now gets one stop per setting, since a shared paragraph
    // makes it hard to tell which sentence belongs to which switch once you're actually looking
    // at three toggles on screen. Length is proportional to what genuinely needs explaining, not
    // to how many rows exist - most rows still aren't here at all.

    private static org.telegram.messenger.PrimeGuide.Step[] primeGuideSteps() {
        final java.util.ArrayList<org.telegram.messenger.PrimeGuide.Step> steps = new java.util.ArrayList<>();

        // ── Корень ──────────────────────────────────────────────────────────────────────
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, 0,
                "Коротко, что тут происходит",
                "Это PrimeGram — Telegram с добавленным сверху набором своих функций, и часть из них не объясняет себя сама одним только названием строки. Дальше — не полный список всего подряд, а те места, где легко нажать не туда или не понять, что вообще произошло.\n\nШаг можно пропустить в любой момент, а гайд запустить заново отсюда же, снизу этого экрана — ничего не потеряется."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, ID_PLUGINS,
                "Плагины",
                "Сюда ставятся расширения на Python, написанные под протокол exteraGram — сторонний, но широко используемый формат плагинов для модифицированных клиентов Telegram. Файл с расширением .plugin можно прислать себе в любой чат и просто нажать на него: приложение само предложит установку.\n\nВажный момент: плагин — это исполняемый код внутри вашего приложения, а не изолированный виджет. Он может делать всё, до чего дотянется само приложение. Ставьте только то, что пришло от источника, которому вы доверяете."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, ID_BLOCKS,
                "Блоки",
                "Тут пока пусто — нажмёте, и экран честно скажет, что раздел в разработке, вместо того чтобы притворяться рабочим. Раньше на этом месте была ранняя система автоматизаций для чатов; её строят заново, и когда она будет готова к использованию, об этом напишут в списке изменений."));

        // ── Интерфейс ───────────────────────────────────────────────────────────────────
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, ID_SECTION_BASE + SECTION_INTERFACE,
                "Интерфейс",
                "Самый крупный раздел из всех — сюда свалено вообще всё, что касается того, как приложение выглядит и ведёт себя визуально: список чатов, сами чаты, оформление, реакции, лента и плеер. Заходим внутрь по одному подразделу за раз."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_INTERFACE, ID_SIDEBAR_ENABLED,
                "Боковая панель",
                "Свайп от левого края экрана раскрывает вертикальную панель — переключение между аккаунтами, кошелёк, прокси и настройки собраны в одном месте, без похода к иконке-бургеру в углу. Работает поверх обычных вкладок снизу, не заменяет их."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_INTERFACE, ID_SIDEBAR_ZONE,
                "Зона активации",
                "По умолчанию панель выше реагирует на свайп с любой точки левой трети экрана. Здесь можно нарисовать пальцем свою собственную область — уже панели, точнее, где угодно.\n\nПригодится, если этот свайп конфликтует с перелистыванием вкладок: сузьте зону и сдвиньте её туда, где обычно лежит большой палец, а не там, где Telegram решил, что ему удобнее."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_DIALOGS, 0,
                "Локальные папки внутри архива",
                "У этой функции нет отдельного переключателя на экранах настроек — она живёт целиком внутри самого архива. Долгий тап по чату в архиве открывает «Добавить в папку»: такая папка существует только на этом устройстве и никак не пересекается с обычными облачными папками Telegram — их не увидят другие ваши устройства.\n\nПереименовать или удалить такую папку — долгий тап уже по её вкладке наверху экрана архива, не по чату."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_DIALOGS, ID_ARCHIVE_ON_PULL,
                "Архив открывается потягиванием",
                "Возвращает архиву поведение из оригинального Telegram: список чатов тянется вниз пальцем, и архив выезжает сверху как разворачивающаяся панель, вместо того чтобы быть обычной строкой в общем списке.\n\nЭто чисто про способ открытия — что внутри архива, от переключателя не меняется."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_DIALOGS, ID_DISABLE_UNARCHIVE_SWIPE,
                "Не разархивировать свайпом",
                "Отключает конкретно жест «Архивировать/Разархивировать» по свайпу на чате. Если у вас на свайп уже назначено что-то другое — «Прочитать» или «Закрепить» — они этим переключателем не затрагиваются и продолжат работать как обычно."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_DIALOGS, ID_HIDE_ARCHIVE_FOLDER,
                "Убрать строку «Архив»",
                "Прячет саму строку архива из списка чатов — но не то, что в нём лежит. Все заархивированные чаты остаются на месте, просто вход к ним теперь только через боковую панель, а не через список."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_DIALOGS, ID_SENDER_AVATAR_CARDS,
                "Аватарка отправителя в превью",
                "Маленькая круглая аватарка перед текстом последнего сообщения в списке чатов — только для групп, и только в этом превью, не в самой переписке. В личных чатах строка и так уже показывает аватарку собеседника рядом, повторять её незачем."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_CHAT, ID_EDITED_AS_ICON,
                "«Изменено» заменяется значком",
                "Небольшая косметика: вместо слова «изменено» перед временем сообщения появляется значок карандаша. Экономит место в и так плотной строке, ничего не скрывает — по-прежнему видно, что сообщение правили."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_CHAT, ID_DOUBLE_TAP_REACTION,
                "Двойное нажатие по сообщению",
                "Выбирает, что случится, если дважды тапнуть по сообщению: поставится реакция, откроется ответ на сообщение, или вообще ничего — как решите.\n\nЕсли выбрана реакция, строка ниже даёт выбрать какую именно — открывается тот же самый пикер эмодзи, что и в обычном Telegram, так что все правила Premium и кастомных эмодзи работают без исключений."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_CHAT, ID_MENU_SAVE,
                "Новое в меню долгого нажатия",
                "«В избранное» кидает сообщение — или целиком альбом, если это медиагруппа — прямо в Saved Messages одним нажатием, без экрана выбора чата, который иначе пришлось бы проходить.\n\n«Подробности» показывает служебную информацию о сообщении: числовой ID, кто отправитель, точное время отправки и последней правки — каждое поле копируется одним тапом."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_CHAT, ID_ADMIN_SHORTCUTS,
                "Быстрые действия администратора",
                "Добавляет «Забанить» и «Удалить все сообщения этого пользователя» прямо в меню долгого нажатия. Появляется только там, где у вас реально есть право банить, и только на сообщениях других людей — на постах от имени самого канала пункт не покажется. Оба действия переспрашивают перед выполнением, случайный тап их не запустит."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_APPEARANCE, ID_DESIGN_SYSTEM_CARDS,
                "Дизайн-система (пилот)",
                "Меняет визуальный язык настроек PrimeGram целиком: скругления и тени у карточек, плиток, переключателей и чипов. «Плоский» — как было, «Material» — крупнее формы и тени у плиток. Пузыри сообщений и остальной интерфейс Telegram пока не затронуты: они будут подключаться по одному."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_APPEARANCE, ID_NON_ISLAND_UI,
                "Классический плоский вид",
                "Откатывает визуальный стиль на старый, плоский Telegram — панель ввода текста, вкладки снизу, шапки чатов и списка чатов теряют скругления и «стеклянный» эффект современных плавающих островков. Уже открытые экраны подхватят изменение при следующем заходе на них, пересоздавать вручную ничего не нужно."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_APPEARANCE, ID_NAVIGATION_DRAWER,
                "Навигация: нижние вкладки или боковое меню",
                "Полностью меняет способ перемещения по приложению — с привычных вкладок снизу на классическое меню-бургер, как было в Telegram много версий назад. Требует перезапуск приложения и сам собой включает боковую панель, чтобы у вас остался путь в настройки, если вкладок больше нет.\n\nЧуть ниже есть отдельный переключатель «Скрыть вкладки снизу» — он тоже требует перезапуск и тоже принудительно врубает боковую панель, ровно по той же причине."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_APPEARANCE, ID_AVATAR_CORNERS,
                "Форма аватарок",
                "Скругление углов задаётся в процентах от размера самой аватарки, а не в фиксированных пикселях — поэтому выглядит одинаково на маленьких аватарках в списке чатов и на большой в профиле. Изменение применяется сразу везде разом. То, что и без этого рисуется кругом по другой причине — кружки видеосообщений, служебные значки — переключатель не трогает."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_REACTIONS, ID_HIDE_REACTIONS_CHANNELS,
                "Скрыть реакции",
                "Три независимых переключателя — отдельно для каналов, отдельно для групп, отдельно для личных чатов. Каждый скрывает только визуальный ряд реакций под сообщением: сама возможность поставить реакцию через меню сообщения никуда не девается, реакция просто не отображается на экране после этого."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_FORMAT, ID_RELATIVE_LAST_SEEN,
                "«Был(а) 5 минут назад»",
                "Меняет формат статуса «был(а) в сети» на относительный — но только для последних суток. Дальше показывается точная дата: «3 недели назад» не несёт полезной информации, а точная дата несёт."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_FORMAT, ID_NO_NUMBER_ROUNDING,
                "Числа без округления",
                "Счётчики подписчиков и просмотров Telegram сам сокращает — «1M» вместо точного значения. Этот переключатель возвращает полное число с разрядами: 1 234 567."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_FORMAT, ID_TIME_WITH_SECONDS,
                "Секунды во времени",
                "Добавляет секунды к любому времени, показанному в приложении, сохраняя при этом 12- или 24-часовой формат, заданный локалью вашего устройства — само переключение 12/24 часов этот пункт не трогает."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_PROFILE, ID_SHOW_ID_AND_DC,
                "ID и дата-центр собеседника",
                "Числовой ID виден всегда и копируется нажатием. Дата-центр — только когда у собеседника есть аватарка; без неё определить дата-центр попросту нечем."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_FEED, ID_FEED_HIDDEN,
                "Вкладка «Лента»",
                "Отдельная вкладка внизу — общая прокручиваемая лента постов из каналов и групп, которые вы читаете, вместо захода в каждый чат по отдельности. Скрыта по умолчанию, поскольку нужна не всем; включается этим переключателем без перезапуска приложения."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_FEED, ID_FEED_EXCLUDE_MUTED,
                "Фильтры ленты",
                "Двумя переключателями ниже можно убрать из ленты чаты, которые вы заглушили, и чаты из архива — оба работают одновременно и независимо друг от друга, чтобы в ленте оставалось только то, что реально хочется читать."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_UI_MUSIC, ID_MUSIC_TAB_SHOWN,
                "Вкладка «Музыка»",
                "Ещё одна опциональная вкладка — собственный музыкальный плеер со своими рекомендациями, плейлистами, сохранёнными текстами песен и локальной библиотекой треков на устройстве, независимо от того, что происходит в чатах. Тоже скрыта по умолчанию.\n\nПосле включения ниже появляется отдельный пункт «Эквалайзер и звук» — настройки звучания именно этого плеера."));

        // ── Соединение ──────────────────────────────────────────────────────────────────
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, ID_SECTION_BASE + SECTION_CONNECTION,
                "Соединение",
                "О том, как приложение обходит блокировки и как оно ведёт себя, пока свёрнуто в фоне — туннели, прокси и всё, что с ними связано."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_CONNECTION, ID_TGWS_SETTINGS,
                "TgWs-сервер",
                "Основной механизм обхода блокировок — локальный туннель, поднятый прямо на устройстве, через который приложение и ходит в сеть вместо прямого соединения.\n\nНа этом экране видно, работает ли он сейчас, через какой домен идёт трафик и с какой задержкой отвечают остальные доступные варианты. Домен можно закрепить вручную — пригодится, если провайдер блокирует конкретные адреса, а не протокол целиком."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_CONNECTION, ID_VLESS_CUSTOM_KEY,
                "Свои серверы",
                "Отдельный от TgWs способ подключения — на случай, если основной туннель заблокирован целиком. Работает только с вашими ключами: VLESS, VMess, Trojan, Shadowsocks, SOCKS или конфиг AmneziaWG.\n\nКлючи вы добавляете сами. Приложение не получает ключей и настроек от сторонних серверов."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_CONNECTION, ID_TGWS_BACKGROUND,
                "Работа TgWs в фоне",
                "Останавливает локальный сервер вскоре после того, как вы свернули приложение, и снова поднимает его при возврате — экономит батарею на слабых устройствах. Уведомления это не ломает: они приходят через отдельный канал (Firebase), а не через сам туннель, так что новые сообщения продолжат приходить как обычно, даже пока сервер остановлен."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_CONNECTION, ID_TGWS_NOTIFICATION,
                "Уведомление о работе TgWs",
                "Постоянное уведомление — это условие Android для foreground-сервиса: пока оно показано, система реже останавливает прокси в фоне. Если уведомление выключить, оно исчезнет из шторки, но сервис потеряет foreground-статус, и в фоне система может его остановить. Пока приложение открыто, прокси работает в обоих случаях."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_CONNECTION, ID_BATTERY_OPTIMIZATION,
                "Отключить оптимизацию батареи",
                "На некоторых прошивках — MIUI, OneUI и похожих — система очень агрессивно убивает фоновые процессы приложений, из-за чего локальный прокси то и дело отключается, а уведомления запаздывают. Разрешение «Без ограничений» для батареи именно эту проблему и решает; на чистом Android эффект обычно менее заметен."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_CONNECTION, ID_VPN_GUARD,
                "Отключать прокси при включённом VPN",
                "Держать локальный прокси и системный VPN включёнными одновременно почти всегда бессмысленно — они начинают мешать друг другу. Этот переключатель сам гасит прокси, пока активен VPN, и снова включает его, когда VPN пропадает.\n\nСписок исключений ниже нужен для случаев, когда Android по соображениям приватности не сообщает приложению, какое именно VPN-приложение сейчас работает — тогда решение принимает общий переключатель, а исключения позволяют сделать по-другому для конкретных приложений."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_CONNECTION, ID_NARROW_NETWORK,
                "Работа в узких сетях",
                "Режим для медленного и ограниченного интернета (до 256 КБ/с): уменьшает размер чанков и число одновременных загрузок, отключает фоновую предзагрузку и автовоспроизведение, а также задаёт строгий приоритет загрузки: сначала текст, затем медиа, и только в конце гифки и стикеры."));

        // ── Приватность ─────────────────────────────────────────────────────────────────
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, ID_SECTION_BASE + SECTION_PRIVACY,
                "Приватность",
                "Раздел небольшой по числу строк, но в нём почти каждый пункт работает не совсем так, как первая мысль о нём подсказывает — стоит пройтись по всем."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_PRIVACY, ID_PIN_ENABLE,
                "PIN-код при запуске",
                "Отдельный от системного код-пароля Telegram экран блокировки — свой PIN, который спрашивается при открытии приложения. Ниже появляются «Когда запрашивать» (сразу, через минуту бездействия и так далее) и настройка аварийного PIN.\n\nВажно понимать границы: это защита входа в интерфейс, а не шифрование базы данных на диске. Тот, кто получит доступ к файлам устройства напрямую, PIN не встретит."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_PRIVACY, ID_PIN_EMERGENCY,
                "Аварийный PIN-код",
                "Второй, отдельный от основного PIN-код: если ввести именно его на экране блокировки, приложение вместо разблокировки безвозвратно удалит локальные данные этого устройства. Настраивается только когда уже включён обычный PIN. Действие необратимо — сообщения на сервере и у собеседников это не трогает, но всё, что было на этом телефоне, будет стёрто."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_PRIVACY, ID_HIDE_PHONE,
                "Скрыть свой номер в профиле",
                "Действует только на то, что видите вы сами на своём экране, — полезно перед тем, как сделать скриншот. Сервер и собеседники по-прежнему видят настоящий номер без изменений: это не приватность в сторону других людей, а маскировка ради ваших собственных снимков экрана."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_PRIVACY, ID_GREY_ZONE,
                "Серая зона",
                "Набор функций, снимающих часть ограничений у собеседника — например, показ статуса прочтения даже при включённом «режиме призрака» у вас самих. Сам автор прямо пишет, что не одобряет такое использование; включается только после осознанного подтверждения, не по умолчанию."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_PRIVACY, ID_AUTO_DELETE_ENABLE,
                "Автоудаление своих сообщений",
                "Ваши собственные сообщения — обычный текст, не пересланные и без таймера самоуничтожения медиа — сами удаляются через заданное время после отправки, во всех обычных чатах сразу. Секретные чаты не затрагивает: там уже есть свой встроенный таймер Telegram.\n\nВремя жизни сообщений задаётся строкой «Удалять через», которая появляется сразу под этим переключателем. Для конкретного чата поведение можно переопределить отдельно, через меню самого чата."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_PRIVACY, ID_HIDE_NOTIFICATION_TEXT,
                "Скрывать текст в уведомлениях",
                "В пуш-уведомлении остаётся видно только имя отправителя или название чата — без текста сообщения, вложений и подписей на кнопках. Открыв уведомление или само приложение, вы, разумеется, увидите сообщение целиком как обычно; скрывается только то, что показывается на экране блокировки и в шторке, пока вы туда не заглянули."));

        // ── Инструменты ─────────────────────────────────────────────────────────────────
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, ID_SECTION_BASE + SECTION_TOOLS,
                "Инструменты",
                "Разношёрстный раздел: форматирование текста, поиск, метки на сообщениях, расшифровка голосовых, встроенный браузер. Два из этих подразделов — теги и браузер — появились совсем недавно."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_TOOLS_MAIN, ID_TEXT_TOOLBAR,
                "Панель форматирования",
                "Выделите текст в поле ввода — над клавиатурой сразу появится ряд кнопок: жирный, курсив, моноширинный шрифт, спойлер, цитата, ссылка. Ничего нажимать заранее не нужно, панель реагирует на само выделение.\n\nСостав и порядок кнопок настраиваются здесь же на экране — перетащите их прямо на изображении панели, которое показано ниже, в нужном вам порядке."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_TOOLS_MAIN, ID_LINK_PREVIEW,
                "Предпросмотр ссылок долгим тапом",
                "Долгое нажатие на ссылку внутри чата открывает мини-окно с превью страницы, не выходя из Telegram. Стоит иметь в виду: страница при этом реально загружается на устройство — расходуется трафик, а сам сайт увидит визит с вашего IP так же, как при обычном открытии в браузере."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_TOOLS_MAIN, ID_SEARCH_PLUS,
                "Поиск+",
                "Находит человека по числовому ID, номеру телефона или ссылке — то, что стандартный поиск Telegram по имени сделать не может.\n\nПоиск по ID при этом заодно встроен и в обычную строку поиска: наберите там просто цифры, и результат появится отдельным разделом внизу выдачи, без захода на этот экран специально."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_TOOLS_MAIN, ID_TEMP_SUBS,
                "Временные подписки",
                "Этот экран — только просмотр: список каналов, на которых уже стоит таймер автоматической отписки. Сам таймер на канал ставится не здесь, а из меню самого канала — экран лишь собирает всё, что уже настроено, в одном месте."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_TOOLS_TAGS, ID_MESSAGE_TAGS,
                "Помеченные сообщения",
                "Совсем новый раздел. Долгий тап по любому сообщению в любом чате открывает пункт «Пометить тегом» — метка видна только вам, хранится локально на устройстве, и собеседник никак не узнаёт о её существовании.\n\nСам этот экран нужен для просмотра и пересылки уже помеченных сообщений; ставится метка из чата, а не отсюда."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_TOOLS_STT, ID_STT_ENABLED,
                "Расшифровка голосовых через сервис",
                "Превращает голосовое сообщение в текст с помощью внешнего сервиса распознавания речи — работает без подписки Telegram Premium. Плата за это: само аудио уходит с устройства к третьей стороне для обработки."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_TOOLS_STT, ID_WHISPER_ENABLED,
                "Расшифровка на самом устройстве",
                "Альтернатива способу выше: модель распознавания речи один раз скачивается на телефон и дальше работает полностью офлайн, без пересылки аудио куда-либо. Одновременно активен только один из двух способов расшифровки — включение второго автоматически выключает первый."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_TOOLS_BROWSER, ID_ADBLOCK,
                "Блокировка рекламы во встроенном браузере",
                "Новый подраздел. Работает только когда страница открыта внутри встроенного браузера PrimeGram, и блокирует по домену целиком — точечных правил на отдельный элемент страницы нет, только списки доменов. Прямо на странице показывается счётчик того, что заблокировано за текущую сессию."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_TOOLS_BROWSER, ID_DNS_ENABLED,
                "Свой DNS",
                "Резолвит адреса сайтов через зашифрованный DNS-over-HTTPS вместо DNS, который выдаёт ваш интернет-провайдер. Стоит знать: самый дешёвый и распространённый способ блокировки сайтов на уровне провайдера устроен именно через подмену DNS-ответа, поэтому смена DNS часто снимает такую блокировку сама по себе."));

        // ── Медиа и музыка ──────────────────────────────────────────────────────────────
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, ID_SECTION_BASE + SECTION_MEDIA,
                "Медиа и музыка",
                "Про отправку файлов, качество загрузок, камеру и перевод сообщений — последнее особенно стоит внимания, если вы регулярно пользуетесь встроенным переводчиком Telegram."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_MEDIA_SEND, ID_BIGFILE,
                "Отправка больших файлов",
                "Обходит собственный лимит размера файла у Telegram: приложение само режет файл на пронумерованные части при отправке и склеивает их обратно при получении на другом устройстве с PrimeGram.\n\nВажная оговорка: получатель без PrimeGram увидит те же пронумерованные части по отдельности и будет вынужден склеивать их вручную сторонним инструментом — это не универсальный формат, работающий у всех."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_MEDIA_QUALITY, ID_VIDEO_QUALITY_CARDS,
                "Качество видео при загрузке",
                "Ограничивает, какую дорожку видео СКАЧИВАТЬ — не то, что уже скачано. Если подходящего качества нет, скачается обычная дорожка."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_MEDIA_CAMERA, ID_CAMERA2,
                "Camera2",
                "На практике сейчас влияет только на съёмку кружочков — видеосообщений. На обычное фото и видео задней камерой этот более новый API камеры в Telegram отключён отдельно и независимо от этого переключателя, так что ждать от него эффекта там не стоит."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_MEDIA_TRANSLATE, ID_TRANSLATOR_CARDS,
                "Провайдер перевода сообщений",
                "Три варианта ведут себя по-разному. Через Telegram перевод идёт тем же туннелем, что и остальной трафик, расходует лимиты аккаунта, но сохраняет форматирование — жирный текст, ссылки. Google и Yandex работают отдельным запросом в обход туннеля и без необходимости в Premium, но полностью теряют форматирование. Multiplay распределяет запросы между Google и Yandex и подстраховывает: если один недоступен, автоматически пробует второй.\n\nСтатьи в режиме Instant View переводятся через Telegram всегда, независимо от выбора здесь — эта настройка на них не распространяется."));

        // ── Дополнительно ───────────────────────────────────────────────────────────────
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, ID_SECTION_BASE + SECTION_ADVANCED,
                "Дополнительно",
                "Обновления, быстродействие, диагностика проблем и экспериментальные функции — включая пару совсем новых инструментов для поиска багов, которые раньше приходилось описывать словами."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ADVANCED_PERFORMANCE, ID_OPTIMIZATIONS,
                "Оптимизации PrimeGram",
                "Ускоряют работу приложения ценой памяти и лишних фоновых действий: вкладки «Профиль» и «Настройки» готовятся заранее, ещё до того как вы их открыли, соединения туннеля прогреваются заново при возврате в приложение, а лента историй держит про запас несколько соединений под медиа.\n\nЕсли приложение стало вести себя нестабильно или телефон начал заметно греться именно во время его использования — выключите этот пункт и проверьте, станет ли лучше."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ADVANCED_DIAGNOSTICS, ID_PERF_MONITOR,
                "Мониторинг нагрузки",
                "Новый инструмент диагностики, а не просто счётчик FPS в углу экрана. Раз в две секунды пишет в лог: какой сейчас открыт экран, реальный FPS, долю просевших кадров и какая именно фаза отрисовки кадра съедает больше всего времени — а для самого тяжёлого кадра в каждом окне ещё и настоящий стек вызовов главного потока в момент подвисания, а не догадку, построенную по одним цифрам."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ADVANCED_DIAGNOSTICS, ID_CRASH_LOG_ENABLED,
                "Запись крашей",
                "Тоже новое, и отдельно от подробных логов диагностики выше. Пишет исключительно реальные крахи приложения — никогда не запишет обычный выход из аккаунта или закрытие сессии как ошибку.\n\nНа новых установках включена сразу по умолчанию; у тех, кто уже пользовался приложением до появления этой функции, остаётся выключенной, пока не включите сами — чтобы не начать втихую собирать данные без вашего ведома."));
        if (org.telegram.ui.Components.AnimatedFileNative.isHardwareDecodingAvailable()) {
            steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ADVANCED_EXPERIMENTAL, ID_HW_ACCEL,
                    "Аппаратное ускорение видео",
                    "Способно заметно экономить батарею при просмотре видео, но ведёт себя нестабильно на части устройств и прошивок. Есть встроенная страховка: если приложение упало именно при включённом ускорении, при следующем запуске оно само отключит эту настройку и объяснит почему. Изменение требует перезапуска приложения."));
        }

        // ── Premium и о приложении ──────────────────────────────────────────────────────
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_PREMIUM, 0,
                "Локальный Premium",
                "Часть ограничений обычного аккаунта Telegram — число папок, закреплённых чатов, длина подписи к медиа — снимается прямо на этом устройстве, без реальной подписки.\n\nВажно понимать, что именно это меняет: только то, как выглядит интерфейс лично у вас. Сервер об этих значениях ничего не знает, и другие люди в переписке никаких изменений не увидят — это не способ обмануть сервер, а локальная косметика поверх лимитов."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_PREMIUM_MEDIA, ID_LIMIT_RECENT_STICKERS,
                "Исключение среди этих лимитов",
                "В отличие от прочих пунктов на этом экране — это не подмена того, что видит сервер, а настоящее снятие ограничения на стороне клиента: список недавно использованных стикеров у вас больше не обрезается вообще, независимо от статуса аккаунта."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ABOUT, ID_LOCKSCREEN_CALLS,
                "Звонки на заблокированном экране",
                "Без выданного этой строкой разрешения входящий звонок на заблокированном экране покажет только обычное уведомление, которое легко пропустить, — а не полноэкранный вызов с кнопками ответа и сброса, как ожидается от звонка."));
        steps.add(org.telegram.messenger.PrimeGuide.step(SECTION_ROOT, ID_GUIDE,
                "На этом всё",
                "Остальные строки в настройках подписаны достаточно понятно сами по себе и ждут вас в своих разделах, когда понадобятся. Гайд всегда можно перезапустить с самого начала отсюда же — эта кнопка никуда не денется."));
        return steps.toArray(new org.telegram.messenger.PrimeGuide.Step[0]);
    }

    private org.telegram.ui.Components.PrimeGuideOverlay guideOverlay;

    /** PrimeGram: which page "Гайд" was tapped from, so the tour can pop back to it when it ends -
     *  see {@link #primeCloseGuideTabs()}. Static like {@link org.telegram.messenger.PrimeGuide}'s
     *  own state, for the same reason: the tour outlives this exact fragment instance. */
    private static java.lang.ref.WeakReference<PrimeGramSettingsActivity> guideStartFragment;

    private void primeStartGuide() {
        guideStartFragment = new java.lang.ref.WeakReference<>(this);
        org.telegram.messenger.PrimeGuide.setSteps(primeGuideSteps());
        org.telegram.messenger.PrimeGuide.start();
        primeShowGuideStep();
    }

    /**
     * Shows the current step if it belongs to this page, and otherwise leaves it alone - the
     * fragment for its own section will pick it up when it opens.
     */
    private void primeShowGuideStep() {
        final org.telegram.messenger.PrimeGuide.Step step = org.telegram.messenger.PrimeGuide.currentStep();
        if (step == null || step.section != section || getContext() == null
                || !(fragmentView instanceof android.widget.FrameLayout)) {
            return;
        }
        final android.widget.FrameLayout container = (android.widget.FrameLayout) fragmentView;
        if (guideOverlay == null) {
            guideOverlay = new org.telegram.ui.Components.PrimeGuideOverlay(getContext());
            container.addView(guideOverlay, LayoutHelper.createFrame(
                    LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));
        }
        primeBindGuideStep(step);
    }

    private void primeBindGuideStep(org.telegram.messenger.PrimeGuide.Step step) {
        final Runnable bind = () -> {
            if (guideOverlay == null) {
                return;
            }
            guideOverlay.setStep(primeGuideTargetBounds(step.itemId), step.title, step.text,
                    org.telegram.messenger.PrimeGuide.currentIndex() + 1,
                    org.telegram.messenger.PrimeGuide.total(),
                    this::primeGuideNext, this::primeGuideStop);
        };
        if (step.itemId == 0) {
            bind.run();
            return;
        }
        if (primeScrollToItem(step.itemId)) {
            // One frame for the scroll to land, otherwise the hole is cut where the row used to be.
            AndroidUtilities.runOnUIThread(bind, 220);
            return;
        }
        // The row is not on this page at all - "Зона активации" only exists while the sidebar is
        // switched on, and there are others like it. Explaining a control the reader cannot see is
        // worse than saying nothing, so the step is skipped rather than shown pointing at air.
        primeGuideNext();
    }

    /**
     * The root shows sections as tiles now; guide steps still name them by their old row ids.
     * Maps such an id to the tile that stands for it, or returns it unchanged.
     */
    private static int primeGuideTileId(int itemId) {
        if (itemId >= ID_SECTION_BASE && itemId < ID_SECTION_BASE + 100) {
            return TILE_SECTION_BASE + (itemId - ID_SECTION_BASE);
        }
        return itemId;
    }

    private static boolean primeGuideMatches(UItem item, int itemId) {
        return item != null && (item.id == itemId
                || org.telegram.ui.Components.primeui.PrimeTileRow.contains(item, primeGuideTileId(itemId)));
    }

    /** Scrolls the row into view. Returns false when this page has no such row. */
    private boolean primeScrollToItem(int itemId) {
        if (listView == null || listView.adapter == null) {
            return false;
        }
        for (int i = 0; i < listView.adapter.getItemCount(); i++) {
            final UItem item = listView.adapter.getItem(i);
            if (primeGuideMatches(item, itemId)) {
                if (listView.getLayoutManager() instanceof androidx.recyclerview.widget.LinearLayoutManager) {
                    ((androidx.recyclerview.widget.LinearLayoutManager) listView.getLayoutManager())
                            .scrollToPositionWithOffset(i, AndroidUtilities.dp(120));
                }
                return true;
            }
        }
        return false;
    }

    /** Where the row sits in the overlay's coordinates, or null when it is not on screen. */
    private android.graphics.RectF primeGuideTargetBounds(int itemId) {
        if (itemId == 0 || listView == null || listView.adapter == null || guideOverlay == null) {
            return null;
        }
        for (int i = 0; i < listView.getChildCount(); i++) {
            final View child = listView.getChildAt(i);
            final int position = listView.getChildAdapterPosition(child);
            final UItem item = position >= 0 ? listView.adapter.getItem(position) : null;
            if (primeGuideMatches(item, itemId)) {
                final int[] childLocation = new int[2];
                final int[] overlayLocation = new int[2];
                child.getLocationInWindow(childLocation);
                guideOverlay.getLocationInWindow(overlayLocation);
                final float left = childLocation[0] - overlayLocation[0];
                final float top = childLocation[1] - overlayLocation[1];
                if (item.id != itemId && child instanceof org.telegram.ui.Components.primeui.PrimeTileRow) {
                    // Only the tile, not the whole row of two.
                    final android.graphics.RectF tile = ((org.telegram.ui.Components.primeui.PrimeTileRow) child)
                            .tileBounds(primeGuideTileId(itemId));
                    if (tile != null) {
                        tile.offset(left, top);
                        return tile;
                    }
                }
                return new android.graphics.RectF(left, top,
                        left + child.getWidth(), top + child.getHeight());
            }
        }
        return null;
    }

    private void primeGuideNext() {
        final org.telegram.messenger.PrimeGuide.Step next = org.telegram.messenger.PrimeGuide.next();
        if (next == null) {
            primeGuideStop();
            return;
        }
        if (next.section == section) {
            primeBindGuideStep(next);
            return;
        }
        // The step lives elsewhere. Close the sheet here and open that page; its own fragment
        // finds the tour still running and picks up where this one left off.
        primeDismissGuide(() -> presentFragment(new PrimeGramSettingsActivity(next.section)));
    }

    private void primeGuideStop() {
        org.telegram.messenger.PrimeGuide.stop();
        primeDismissGuide(this::primeCloseGuideTabs);
    }

    /**
     * primeGuideNext() opens a fresh {@link PrimeGramSettingsActivity} per section the tour
     * visits ({@code presentFragment}, not a replace) - each one stacks on top of the last.
     * Left alone, finishing the tour dropped the user on whichever section it ended on, with
     * every section it passed through (plus wherever "Гайд" was originally tapped from) still
     * underneath, needing several manual backs to get out. Instead, the tour ending is treated
     * as "done with settings for now" - pop the whole settings stack and land on the main chats
     * list, covering both a normal finish and an early "Пропустить", since both funnel through
     * {@link #primeGuideStop()}.
     */
    private void primeCloseGuideTabs() {
        guideStartFragment = null;
        final org.telegram.ui.ActionBar.INavigationLayout parentLayout = getParentLayout();
        if (parentLayout == null) {
            return;
        }
        // Everything below the current top can be dropped synchronously - none of it is
        // visible, so there is no transition to run. The top fragment is different:
        // removeFragmentFromStack() on whatever is currently on top always routes through
        // finishFragment()/closeLastFragment() internally (an animated-or-not transition),
        // regardless of the "immediate" flag. The previous version of this loop walked the
        // *live* fragment stack top-down and called removeFragmentFromStack() on every entry
        // including the top one repeatedly as it kept becoming the new top after each
        // removal - tearing a fragment down again while it was still mid-close-transition is
        // what crashed the app here instead of landing it on the chats list. Keeping index 1
        // out of the close-transition path until it is genuinely the last one left avoids
        // that: the loop only ever touches background fragments, and the actual top gets
        // exactly one explicit close call.
        final java.util.List<org.telegram.ui.ActionBar.BaseFragment> stack = parentLayout.getFragmentStack();
        while (stack.size() > 2) {
            parentLayout.removeFragmentFromStack(stack.get(1), true);
        }
        if (stack.size() == 2) {
            stack.get(1).finishFragment(false);
        }
        org.telegram.ui.MainTabsActivity.switchToChatsTab();
    }

    private void primeDismissGuide(Runnable after) {
        if (guideOverlay == null) {
            if (after != null) {
                after.run();
            }
            return;
        }
        final org.telegram.ui.Components.PrimeGuideOverlay overlay = guideOverlay;
        guideOverlay = null;
        overlay.dismiss(after);
    }
    private static final int ID_INFO_BASE = 600;
    /** One id per blocking list, taken from a range nothing else uses. */
    private static final int ID_ADBLOCK_LIST_BASE = 200;

    // PrimeGram settings design system (ui/Components/primeui).
    private static final int ID_TILES_QUICK_1 = 174;
    private static final int ID_TILES_QUICK_2 = 175;
    private static final int ID_TILES_SECTIONS_1 = 176;
    private static final int ID_TILES_SECTIONS_2 = 177;
    private static final int ID_TILES_SECTIONS_3 = 178;
    private static final int ID_TILES_SECTIONS_4 = 179;
    private static final int ID_TILES_SECTIONS_5 = 180;
    private static final int ID_START_FOLDER_MODE = 181;
    private static final int ID_START_FOLDER_CHIPS = 182;
    private static final int ID_HIDE_CONTACTS_SUGGEST = 183;
    private static final int ID_STICKER_DYNAMIC_ORDER = 184;
    private static final int ID_HW_ACCEL_BANNER = 185;
    private static final int ID_CALLS_BANNER = 186;
    private static final int ID_NOTIFICATIONS_BANNER = 187;
    private static final int ID_AUTHOR_CHANNEL = 188;
    private static final int ID_UPDATE_NOTIFY = 189;
    private static final int ID_BETA_CHANNEL = 190;
    /** Tiles that open a whole section rather than toggling something. */
    private static final int TILE_SECTION_BASE = 10_000;

    /**
     * Plain on/off tweaks all behave identically, so they share one handler. Returns the
     * preference key for such an item, or null if the item needs its own handling.
     */
    private static String primeTweakKeyFor(int id) {
        if (id == ID_HIDE_STORIES) return org.telegram.messenger.PrimeTweaks.HIDE_STORIES;
        if (id == ID_HIDE_CONTACTS_SUGGEST) return org.telegram.messenger.PrimeTweaks.HIDE_CONTACTS_SUGGEST;
        if (id == ID_HIDE_FAB) return org.telegram.messenger.PrimeTweaks.HIDE_FLOATING_BUTTON;
        if (id == ID_DISABLE_UNARCHIVE_SWIPE) return org.telegram.messenger.PrimeTweaks.DISABLE_UNARCHIVE_SWIPE;
        if (id == ID_HIDE_SHARE_BUTTON) return org.telegram.messenger.PrimeTweaks.HIDE_SHARE_BUTTON;
        if (id == ID_EDITED_AS_ICON) return org.telegram.messenger.PrimeTweaks.EDITED_AS_ICON;
        if (id == ID_COMMA_AFTER_MENTION) return org.telegram.messenger.PrimeTweaks.COMMA_AFTER_MENTION;
        if (id == ID_HIDE_KEYBOARD_ON_SCROLL) return org.telegram.messenger.PrimeTweaks.HIDE_KEYBOARD_ON_SCROLL;
        if (id == ID_HIDE_REACTIONS_CHANNELS) return org.telegram.messenger.PrimeTweaks.HIDE_REACTIONS_CHANNELS;
        if (id == ID_HIDE_REACTIONS_GROUPS) return org.telegram.messenger.PrimeTweaks.HIDE_REACTIONS_GROUPS;
        if (id == ID_HIDE_REACTIONS_PRIVATE) return org.telegram.messenger.PrimeTweaks.HIDE_REACTIONS_PRIVATE;
        if (id == ID_HIDE_SEND_AS_PEER) return org.telegram.messenger.PrimeTweaks.HIDE_SEND_AS_PEER;
        if (id == ID_SQUARE_FAB) return org.telegram.messenger.PrimeTweaks.SQUARE_FAB;
        if (id == ID_HIDE_STICKER_TIME) return org.telegram.messenger.PrimeTweaks.HIDE_STICKER_TIME;
        if (id == ID_SHOW_ID_AND_DC) return org.telegram.messenger.PrimeTweaks.SHOW_ID_AND_DC;
        if (id == ID_FORCE_SNOW) return org.telegram.messenger.PrimeTweaks.FORCE_SNOW;
        if (id == ID_CENTER_TITLE) return org.telegram.messenger.PrimeTweaks.CENTER_TITLE;
        if (id == ID_REMOVE_TAIL) return org.telegram.messenger.PrimeTweaks.REMOVE_MESSAGE_TAIL;
        if (id == ID_HIDE_ARCHIVE_FOLDER) return org.telegram.messenger.PrimeTweaks.HIDE_ARCHIVE_FOLDER;
        if (id == ID_HIDE_ALL_CHATS) return org.telegram.messenger.PrimeTweaks.HIDE_ALL_CHATS;
        if (id == ID_MENU_SAVE) return org.telegram.messenger.PrimeTweaks.MENU_SAVE_TO_SAVED;
        if (id == ID_MENU_DETAILS) return org.telegram.messenger.PrimeTweaks.MENU_DETAILS;
        if (id == ID_SENDER_MINI_AVATARS) return org.telegram.messenger.PrimeTweaks.SENDER_MINI_AVATARS;
        if (id == ID_ROUND_VIDEO_REAR) return org.telegram.messenger.PrimeTweaks.ROUND_VIDEO_REAR;
        if (id == ID_HIDE_SETTINGS_HEADER) return org.telegram.messenger.PrimeTweaks.HIDE_SETTINGS_HEADER;
        if (id == ID_MAIN_TITLE_USERNAME) return org.telegram.messenger.PrimeTweaks.MAIN_TITLE_USERNAME;
        if (id == ID_HIDE_EMOJI_STATUS) return org.telegram.messenger.PrimeTweaks.HIDE_EMOJI_STATUS;
        if (id == ID_OPTIMIZATIONS) return org.telegram.messenger.PrimeTweaks.OPTIMIZATIONS;
        if (id == ID_ADMIN_SHORTCUTS) return org.telegram.messenger.PrimeTweaks.ADMIN_SHORTCUTS;
        if (id == ID_SAVE_ROUND_VOICE) return org.telegram.messenger.PrimeTweaks.SAVE_ROUND_AND_VOICE;
        if (id == ID_SEND_UNCOMPRESSED) return org.telegram.messenger.PrimeTweaks.SEND_UNCOMPRESSED;
        return null;
    }

    /**
     * Which page this instance shows. The screen had grown to a single scroll of roughly
     * forty items, where finding anything meant reading everything; it is now a short hub of
     * categories, each opening this same fragment with a different section.
     */
    private static final int SECTION_ROOT = 0;
    private static final int SECTION_INTERFACE = 1;
    private static final int SECTION_CONNECTION = 2;
    private static final int SECTION_PRIVACY = 3;
    private static final int SECTION_TOOLS = 4;
    private static final int SECTION_MEDIA = 5;
    private static final int SECTION_ADVANCED = 6;
    private static final int SECTION_PREMIUM = 7;
    private static final int SECTION_ABOUT = 8;

    /**
     * Sub-pages.
     *
     * <p>Three of the categories above had themselves grown past a screenful — "Интерфейс" alone
     * held eleven headers and most of the media settings, because that is where they happened to
     * be written rather than where anyone would look for them. A category that needs scrolling to
     * be read is a category that has stopped helping, so those three became hubs of their own and
     * their contents moved here, one page per idea.
     */
    private static final int SECTION_UI_DIALOGS = 10;
    private static final int SECTION_UI_CHAT = 11;
    private static final int SECTION_UI_APPEARANCE = 12;
    private static final int SECTION_UI_FEED = 13;
    private static final int SECTION_UI_REACTIONS = 14;
    private static final int SECTION_UI_FORMAT = 15;
    private static final int SECTION_UI_PROFILE = 16;
    private static final int SECTION_UI_MUSIC = 17;

    private static final int SECTION_TOOLS_MAIN = 20;
    private static final int SECTION_TOOLS_TAGS = 21;
    private static final int SECTION_TOOLS_STT = 22;
    private static final int SECTION_TOOLS_BROWSER = 23;

    private static final int SECTION_MEDIA_SEND = 30;
    private static final int SECTION_MEDIA_QUALITY = 31;
    private static final int SECTION_MEDIA_CAMERA = 32;
    private static final int SECTION_MEDIA_TRANSLATE = 33;
    private static final int SECTION_MEDIA_MUSIC = 34;

    // PrimeGram: SECTION_ADVANCED and SECTION_PREMIUM used to pack every one of their headers
    // into a single flat leaf screen while every sibling top-level section (Interface, Media)
    // already drilled into its own picker of sub-screens. On a screen with this many settings,
    // an ungrouped list reads as "too much" regardless of how any one row looks - splitting it
    // the same way the others already are is what actually fixes that, not a prettier switch.
    private static final int SECTION_ADVANCED_UPDATES = 40;
    private static final int SECTION_ADVANCED_PERFORMANCE = 41;
    private static final int SECTION_ADVANCED_DIAGNOSTICS = 42;
    private static final int SECTION_ADVANCED_EXPERIMENTAL = 43;

    private static final int SECTION_PREMIUM_CHATS = 50;
    private static final int SECTION_PREMIUM_MEDIA = 51;
    private static final int SECTION_PREMIUM_PROFILE = 52;

    /** Tapping the masthead used to fall through to an unhandled section number and land on a
     *  blank screen - this gives it somewhere real to go, the app's own logo. */
    private static final int SECTION_LOGO = 90;

    /** Category rows on the hub. Offset well past the setting ids so they cannot collide. */
    private static final int ID_SECTION_BASE = 900;

    private final int section;

    public PrimeGramSettingsActivity() {
        this(SECTION_ROOT);
    }

    private PrimeGramSettingsActivity(int section) {
        this.section = section;
    }

    @Override
    public View createView(Context context) {
        final View view = super.createView(context);
        // Our card rows cover the highlight themselves; drawing it behind them keeps it from
        // spilling into the margins between a card and the edge of the screen. Rows that are not
        // cards - the category rows on a hub - are transparent, so it still shows through them.
        if (listView != null) {
            listView.setDrawSelectorBehind(true);
        }
        if (section == SECTION_UI_APPEARANCE && view instanceof android.widget.FrameLayout) {
            attachPinnedPreview(context, (android.widget.FrameLayout) view);
        }
        return view;
    }

    /**
     * Pins the appearance preview above the list instead of scrolling it away.
     *
     * <p>This section has more switches than fit on a screen, and every one of them changes what
     * the preview shows. A preview that scrolls off is a preview you cannot see while using the
     * bottom half of the section - which is where the bubble and avatar settings are, the ones with
     * the most to look at.
     *
     * <p>The list gets top padding equal to the preview's height, applied whenever that height
     * changes, because the preview grows and shrinks with the sticker size the user is dragging.
     */
    private void attachPinnedPreview(Context context, android.widget.FrameLayout contentView) {
        final org.telegram.ui.Components.PrimeLivePreviewCell preview = livePreviewCell();
        if (preview == null) {
            return;
        }
        final android.widget.FrameLayout holder = new android.widget.FrameLayout(context);
        holder.setBackgroundColor(getThemedColor(Theme.key_windowBackgroundGray));
        holder.addView(preview, LayoutHelper.createFrame(
                LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        // A hairline under it, so the pinned block reads as a header rather than as the first row
        // of the list sitting oddly still.
        final View divider = new View(context);
        divider.setBackgroundColor(getThemedColor(Theme.key_divider));
        holder.addView(divider, LayoutHelper.createFrame(
                LayoutHelper.MATCH_PARENT, 1f / AndroidUtilities.density, Gravity.BOTTOM));

        contentView.addView(holder, LayoutHelper.createFrame(
                LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP));

        holder.addOnLayoutChangeListener((v, left, top, right, bottom, ol, ot, or, ob) -> {
            final int height = bottom - top;
            if (listView == null || height <= 0 || listView.getPaddingTop() == height) {
                return;
            }
            final boolean first = listView.getPaddingTop() == 0;
            listView.setClipToPadding(false);
            listView.setPadding(listView.getPaddingLeft(), height,
                    listView.getPaddingRight(), listView.getPaddingBottom());
            // Only the first time. The preview changes height as settings change, and scrolling
            // to the top on every such change threw the list back to the start under the user's
            // finger - while they were dragging a slider halfway down the page.
            if (first) {
                listView.scrollToPosition(0);
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        if (org.telegram.messenger.PrimeGuide.isRunning()) {
            // The list is rebuilt just below, and the row the tour points at has to exist before
            // it can be measured, so this waits a beat rather than racing the adapter.
            AndroidUtilities.runOnUIThread(this::primeShowGuideStep, 120);
        }
        // Values here are edited on other screens (grey zone, music, tags), so the list has to
        // be rebuilt on return — otherwise it keeps showing what was true when it was opened.
        if (listView != null && listView.adapter != null) {
            listView.adapter.update(true);
        }
    }

    /**
     * PrimeGram: the hub.
     *
     * <p>Built from {@link SettingsActivity.SettingCell}, the same rows Telegram's own settings
     * screen uses - a coloured icon, a title and a description underneath. The previous version
     * used {@code UItem.asButton(id, title, value)}, which puts the second string on the *right*
     * as blue text: at this length it truncated to "Боковая панель, л…", so the one place a
     * description was supposed to help was the one place it could not be read.
     */
    private void fillRoot(ArrayList<UItem> items) {
        items.add(primeHeaderCell());
        items.add(UItem.asShadow(null));

        // Quick toggles: the few switches people flip often, big and readable by colour. A long
        // press opens the section the switch lives in.
        final boolean tunnel = MessagesController.getGlobalMainSettings().getBoolean("primegram_tgws_enabled", true);
        final boolean classic = org.telegram.messenger.NonIslandHelper.isEnabled();
        final boolean storiesHidden = org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.HIDE_STORIES);
        final boolean adBlock = org.telegram.messenger.browser.PrimeAdBlock.isEnabled();
        items.add(UItem.asHeader("Быстрые настройки"));
        items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(ID_TILES_QUICK_1, primeTileListener(),
                tile(ID_TGWS_PROXY, IconBackgroundColors.GREEN, R.drawable.msg_satellite, "Туннель",
                        tunnel ? "Включён" : "Выключен", true, tunnel),
                tile(ID_NON_ISLAND_UI, IconBackgroundColors.BLUE, R.drawable.msg_theme, "Классический вид",
                        classic ? "Плоский" : "Стекло", true, classic)));
        items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(ID_TILES_QUICK_2, primeTileListener(),
                tile(ID_HIDE_STORIES, IconBackgroundColors.PURPLE, R.drawable.msg_stories_myhide, "Скрыть истории",
                        storiesHidden ? "Скрыты" : "Показаны", true, storiesHidden),
                tile(ID_ADBLOCK, IconBackgroundColors.RED, R.drawable.msg_block2, "Блок рекламы",
                        adBlock ? "В браузере" : "Выключен", true, adBlock)));

        // Sections as a grid, each with a line about what is inside.
        items.add(UItem.asHeader("Разделы"));
        items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(ID_TILES_SECTIONS_1, primeTileListener(),
                sectionTile(SECTION_INTERFACE, IconBackgroundColors.BLUE, R.drawable.settings_folders,
                        "Интерфейс", "Чаты и оформление"),
                sectionTile(SECTION_CONNECTION, IconBackgroundColors.GREEN, R.drawable.settings_data,
                        "Соединение", tunnel ? "Туннель включён" : "Прокси и VLESS")));
        items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(ID_TILES_SECTIONS_2, primeTileListener(),
                sectionTile(SECTION_PRIVACY, IconBackgroundColors.RED, R.drawable.settings_privacy,
                        "Приватность", "Номер, серая зона"),
                sectionTile(SECTION_TOOLS, IconBackgroundColors.ORANGE, R.drawable.settings_features,
                        "Инструменты", "Теги, браузер")));
        items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(ID_TILES_SECTIONS_3, primeTileListener(),
                sectionTile(SECTION_MEDIA, IconBackgroundColors.CYAN, R.drawable.settings_sounds,
                        "Медиа и музыка", "Качество, кэш"),
                sectionTile(SECTION_ADVANCED, IconBackgroundColors.BLUE_DEEP, R.drawable.settings_power,
                        "Дополнительно", "Обновления")));
        items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(ID_TILES_SECTIONS_4, primeTileListener(),
                new org.telegram.ui.Components.primeui.PrimeTileRow.Tile(ID_PLUGINS, R.drawable.msg_puzzle,
                        IconBackgroundColors.ORANGE_DEEP.top, IconBackgroundColors.ORANGE_DEEP.bottom,
                        "Плагины", primePluginsSubtitle(), false, false),
                new org.telegram.ui.Components.primeui.PrimeTileRow.Tile(ID_BLOCKS, R.drawable.msg_calendar2,
                        IconBackgroundColors.CYAN.top, IconBackgroundColors.CYAN.bottom,
                        "Блоки", primeBlocksSubtitle(), false, false)));
        final org.telegram.ui.Components.primeui.PrimeTileRow.Tile about = sectionTile(SECTION_ABOUT,
                IconBackgroundColors.GRAY, R.drawable.settings_ask, "Поддержка", "Доступы и связь");
        if (org.telegram.messenger.GreyZone.isAccepted()) {
            items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(ID_TILES_SECTIONS_5, primeTileListener(),
                    sectionTile(SECTION_PREMIUM, IconBackgroundColors.PURPLE, R.drawable.settings_premium,
                            "Premium", "Лимиты на устройстве"),
                    about));
        } else {
            items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(ID_TILES_SECTIONS_5, primeTileListener(), about));
        }
        items.add(UItem.asShadow(null));
        items.add(SettingsActivity.SettingCell.Factory.of(ID_GUIDE,
                IconBackgroundColors.PURPLE.top, IconBackgroundColors.PURPLE.bottom,
                R.drawable.msg_info, "Гайд по PrimeGram",
                org.telegram.messenger.PrimeGuide.wasShown()
                        ? "Пройти ещё раз" : "Показать, что здесь настраивается"));
        items.add(SettingsActivity.SettingCell.Factory.of(ID_WHATS_NEW,
                IconBackgroundColors.GREEN.top, IconBackgroundColors.GREEN.bottom,
                R.drawable.msg_notifications, "Что нового в этой версии",
                org.telegram.messenger.PrimeWhatsNew.currentVersion()));
        items.add(UItem.asShadow(null));
    }

    private static org.telegram.ui.Components.primeui.PrimeTileRow.Tile tile(int id, IconBackgroundColors colors, int icon,
                                                                             CharSequence title, CharSequence status,
                                                                             boolean toggle, boolean checked) {
        return new org.telegram.ui.Components.primeui.PrimeTileRow.Tile(id, icon, colors.top, colors.bottom,
                title, status, toggle, checked);
    }

    private static org.telegram.ui.Components.primeui.PrimeTileRow.Tile sectionTile(int section, IconBackgroundColors colors,
                                                                                    int icon, CharSequence title, CharSequence status) {
        return tile(TILE_SECTION_BASE + section, colors, icon, title, status, false, false);
    }

    // Sub-sections on a hub page, collected and then laid out two to a row.
    private final ArrayList<org.telegram.ui.Components.primeui.PrimeTileRow.Tile> pendingHubTiles = new ArrayList<>();
    private static final int ID_HUB_TILES_BASE = 20_000;

    private void hubTile(int section, IconBackgroundColors colors, int icon, CharSequence title, CharSequence subtitle) {
        pendingHubTiles.add(sectionTile(section, colors, icon, title, subtitle));
    }

    private void flushHubTiles(ArrayList<UItem> items) {
        for (int i = 0; i < pendingHubTiles.size(); i += 2) {
            final org.telegram.ui.Components.primeui.PrimeTileRow.Tile a = pendingHubTiles.get(i);
            final int id = ID_HUB_TILES_BASE + i / 2;
            if (i + 1 < pendingHubTiles.size()) {
                items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(id, primeTileListener(), a, pendingHubTiles.get(i + 1)));
            } else {
                items.add(org.telegram.ui.Components.primeui.PrimeTileRow.Factory.of(id, primeTileListener(), a));
            }
        }
        pendingHubTiles.clear();
    }

    /** Runs the same handling a tap on the row with this id would. */
    private void primeClickById(int id) {
        final UItem proxy = new UItem(0, false);
        proxy.id = id;
        onClick(proxy, listView, -1, 0, 0);
    }

    /** Where a quick toggle's setting lives, for a long press on its tile. */
    private static int sectionOfQuickTile(int id) {
        if (id == ID_TGWS_PROXY) return SECTION_CONNECTION;
        if (id == ID_NON_ISLAND_UI) return SECTION_UI_APPEARANCE;
        if (id == ID_HIDE_STORIES) return SECTION_UI_DIALOGS;
        if (id == ID_ADBLOCK) return SECTION_TOOLS_BROWSER;
        return -1;
    }

    private org.telegram.ui.Components.primeui.PrimeTileRow.Listener primeTileListener;

    /**
     * Tiles go through the same click handling as rows with the same id, so a tile does exactly
     * what the matching switch does - side effects included - without a second copy of it.
     */
    private org.telegram.ui.Components.primeui.PrimeTileRow.Listener primeTileListener() {
        if (primeTileListener == null) {
            primeTileListener = (tile, longPress) -> {
                if (tile.id >= TILE_SECTION_BASE) {
                    presentFragment(new PrimeGramSettingsActivity(tile.id - TILE_SECTION_BASE));
                    return;
                }
                if (longPress) {
                    final int target = sectionOfQuickTile(tile.id);
                    if (target >= 0) {
                        presentFragment(new PrimeGramSettingsActivity(target));
                    }
                    return;
                }
                primeClickById(tile.id);
            };
        }
        return primeTileListener;
    }

    /** "Open on this folder" - a segmented choice, plus the folder chips when one is to be picked. */
    private void primeStartFolderRows(ArrayList<UItem> items) {
        final int mode = org.telegram.messenger.PrimeStartFolder.mode();
        final CharSequence subtitle = mode == org.telegram.messenger.PrimeStartFolder.MODE_LAST
                ? "Та, что была открыта в прошлый раз"
                : mode == org.telegram.messenger.PrimeStartFolder.MODE_CHOSEN
                ? "Всегда одна и та же" : "Как в Telegram: первая вкладка";
        row(org.telegram.ui.Components.primeui.PrimeSegmentedRow.Factory.of(ID_START_FOLDER_MODE,
                "Папка при запуске", subtitle, new String[]{"Обычно", "Последняя", "Выбранная"}, mode, index -> {
                    org.telegram.messenger.PrimeStartFolder.setMode(index);
                    listView.adapter.update(true);
                }));
        final ArrayList<MessagesController.DialogFilter> filters = getMessagesController().getDialogFilters();
        if (mode == org.telegram.messenger.PrimeStartFolder.MODE_CHOSEN && filters.size() > 1) {
            final int chosen = org.telegram.messenger.PrimeStartFolder.chosen(currentAccount);
            final int count = Math.min(filters.size(), 64);
            final String[] labels = new String[count];
            long mask = 0;
            for (int i = 0; i < count; i++) {
                final MessagesController.DialogFilter f = filters.get(i);
                labels[i] = f.isDefault() ? LocaleController.getString(R.string.FilterAllChats) : f.name;
                if (org.telegram.messenger.PrimeStartFolder.keyOf(f) == chosen) {
                    mask = 1L << i;
                }
            }
            row(org.telegram.ui.Components.primeui.PrimeChipsRow.Factory.of(ID_START_FOLDER_CHIPS, null, labels, mask, index -> {
                final ArrayList<MessagesController.DialogFilter> now = getMessagesController().getDialogFilters();
                if (index >= 0 && index < now.size()) {
                    org.telegram.messenger.PrimeStartFolder.setChosen(currentAccount,
                            org.telegram.messenger.PrimeStartFolder.keyOf(now.get(index)));
                    listView.adapter.update(true);
                }
            }));
        }
        endCard(items);
    }

    /**
     * Short explanation in the list, full one behind "Подробнее".
     *
     * <p>Cached by id because {@link UItem#asCustom} hands the list a view, and a new view on every
     * rebuild would drop the scroll position and rebuild the span every time a switch is flipped.
     */
    private final java.util.HashMap<Integer, org.telegram.ui.Cells.PrimeInfoCell> infoCells = new java.util.HashMap<>();

    private UItem info(int id, String title, CharSequence summary, CharSequence details) {
        org.telegram.ui.Cells.PrimeInfoCell cell = infoCells.get(id);
        if (cell == null && getContext() != null) {
            cell = new org.telegram.ui.Cells.PrimeInfoCell(getContext(), title, summary, details);
            infoCells.put(id, cell);
        }
        return cell == null ? UItem.asShadow(summary) : UItem.asCustom(ID_INFO_BASE + id, cell);
    }

    private org.telegram.ui.Components.PrimeLivePreviewCell livePreviewCell;

    private org.telegram.ui.Components.PrimeLivePreviewCell livePreviewCell() {
        if (livePreviewCell == null && getContext() != null && getParentLayout() != null) {
            livePreviewCell = new org.telegram.ui.Components.PrimeLivePreviewCell(
                    getContext(), getParentLayout(), 0, null);
        }
        return livePreviewCell;
    }

    private org.telegram.ui.Components.PrimeStickerPreviewCell stickerPreviewCell;

    /**
     * The sticker preview. Not the theme preview cell, which draws text bubbles and no sticker at
     * all - it sat above the sticker size controls showing nothing that they changed.
     */
    private org.telegram.ui.Components.PrimeStickerPreviewCell stickerPreviewCell() {
        if (stickerPreviewCell == null && getContext() != null) {
            stickerPreviewCell = new org.telegram.ui.Components.PrimeStickerPreviewCell(
                    getContext(), getResourceProvider());
        }
        return stickerPreviewCell;
    }

    /** Pushes a settings change into whichever previews are on screen. */
    private void updateLivePreview() {
        if (livePreviewCell != null) {
            livePreviewCell.update();
        }
        if (stickerPreviewCell != null) {
            stickerPreviewCell.update();
        }
    }

    private View primeHeaderView;

    /**
     * The masthead: icon, name, build.
     *
     * <p>Costs one screenful of scroll and earns it back - this screen is reached from a row
     * inside Telegram's own settings, and without a header there is nothing to tell you which
     * application's settings you are now in, nor which build to quote when something breaks.
     */
    private UItem primeHeaderCell() {
        if (primeHeaderView == null && getContext() != null) {
            final Context context = getContext();
            final LinearLayout layout = new LinearLayout(context);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setGravity(Gravity.CENTER_HORIZONTAL);
            layout.setPadding(0, AndroidUtilities.dp(18), 0, AndroidUtilities.dp(18));

            final ImageView logo = new ImageView(context);
            // Not setImageResource(R.mipmap.ic_launcher_sa): that resource is an adaptive icon
            // (background+foreground+monochrome layers), and AdaptiveIconDrawable drawn straight
            // into a plain ImageView - with no launcher to apply the platform's mask/inset - can
            // render as a blank fill instead of the icon, depending on OEM and API level. Asking
            // PackageManager for the icon gets back whatever the OS actually composited for the
            // launcher, which is guaranteed to already be a plain, correctly-sized Drawable.
            try {
                logo.setImageDrawable(context.getPackageManager().getApplicationIcon(context.getPackageName()));
            } catch (Throwable t) {
                // Falls back to a resource TMessagesProj actually owns: ic_launcher_sa only
                // exists in the app module (TMessagesProj_AppStandalone), which is why the
                // library-only compile of this file (:TMessagesProj:compileReleaseJavaWithJavac)
                // could not even resolve it as a fallback reference here.
                logo.setImageResource(R.mipmap.ic_launcher_round);
            }
            layout.addView(logo, org.telegram.ui.Components.LayoutHelper.createLinear(72, 72));

            final TextView name = new TextView(context);
            name.setText("PrimeGram");
            name.setTextSize(android.util.TypedValue.COMPLEX_UNIT_DIP, 20);
            name.setTypeface(AndroidUtilities.bold());
            name.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
            name.setGravity(Gravity.CENTER);
            layout.addView(name, org.telegram.ui.Components.LayoutHelper.createLinear(
                    org.telegram.ui.Components.LayoutHelper.MATCH_PARENT,
                    org.telegram.ui.Components.LayoutHelper.WRAP_CONTENT, 0, 10, 0, 0));

            final TextView version = new TextView(context);
            version.setText(org.telegram.messenger.BuildVars.BUILD_VERSION_STRING);
            version.setTextSize(android.util.TypedValue.COMPLEX_UNIT_DIP, 13);
            version.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText));
            version.setGravity(Gravity.CENTER);
            layout.addView(version, org.telegram.ui.Components.LayoutHelper.createLinear(
                    org.telegram.ui.Components.LayoutHelper.MATCH_PARENT,
                    org.telegram.ui.Components.LayoutHelper.WRAP_CONTENT, 0, 3, 0, 0));

            primeHeaderView = layout;
        }
        return UItem.asCustom(ID_SECTION_BASE + SECTION_LOGO, primeHeaderView);
    }

    private View primeLogoOnlyView;

    /** Where tapping the masthead leads: just the logo, large, on black - the masthead itself
     *  already says the name and version, so there is nothing else this screen needs to add. */
    private UItem primeLogoOnlyCell() {
        if (primeLogoOnlyView == null && getContext() != null) {
            final Context context = getContext();
            final android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(context);
            frameLayout.setBackgroundColor(0xFF000000);

            final ImageView logo = new ImageView(context);
            try {
                logo.setImageDrawable(context.getPackageManager().getApplicationIcon(context.getPackageName()));
            } catch (Throwable t) {
                logo.setImageResource(R.mipmap.ic_launcher_round);
            }
            frameLayout.addView(logo, org.telegram.ui.Components.LayoutHelper.createFrame(180, 180, Gravity.CENTER));

            primeLogoOnlyView = frameLayout;
        }
        return UItem.asCustom(primeLogoOnlyView, 400);
    }

    /**
     * The plugins row's second line. Deliberately says how many are installed rather than
     * describing what plugins are: someone who has three wants to know they still have three, and
     * someone who has none is told what the screen is for once they open it.
     */
    private CharSequence primePluginsSubtitle() {
        final int count = org.telegram.messenger.plugins.PrimePluginsController.getInstance().count();
        if (count == 0) {
            return "Расширения на Python, совместимые с exteraGram";
        }
        final int tens = count % 100, ones = count % 10;
        final String word;
        if (tens >= 11 && tens <= 14) {
            word = "плагинов";
        } else if (ones == 1) {
            word = "плагин";
        } else if (ones >= 2 && ones <= 4) {
            word = "плагина";
        } else {
            word = "плагинов";
        }
        // The active count only means something once the interpreter has actually run every
        // plugin at least once - before that it is just "0", which would read as every plugin
        // being broken rather than as "hasn't started yet".
        final int active = org.telegram.messenger.plugins.PrimePluginHooks.activeCount();
        if (active > 0 && active < count) {
            return count + " " + word + " · " + active + " активно";
        }
        return count + " " + word;
    }

    private CharSequence primeBlocksSubtitle() {
        final int count = org.telegram.messenger.blocks.PrimeBlocksController.getInstance().count();
        if (count == 0) {
            return "Автоматизация из готовых блоков, без кода";
        }
        final int tens = count % 100, ones = count % 10;
        final String word;
        if (tens >= 11 && tens <= 14) {
            word = "скриптов";
        } else if (ones == 1) {
            word = "скрипт";
        } else if (ones >= 2 && ones <= 4) {
            word = "скрипта";
        } else {
            word = "скриптов";
        }
        return count + " " + word;
    }

    private CharSequence toolbarSummary() {
        final int count = org.telegram.messenger.PrimeToolbarSettings.items().size();
        return org.telegram.messenger.PrimeToolbarSettings.isDefaultOrder()
                ? "все, по умолчанию" : count + " из " + org.telegram.messenger.PrimeToolbarSettings.ALL.length;
    }

    /**
     * The toolbar's buttons, arranged by dragging them on a drawing of the toolbar itself.
     *
     * <p>Saved on every movement, like the sidebar zone and for the same reason: the obvious place
     * to save - the sheet's dismiss listener - is replaced by {@code showDialog}, so anything left
     * there is silently thrown away.
     */
    private void showToolbarButtonsSheet() {
        if (getParentActivity() == null) {
            return;
        }
        final Context context = getParentActivity();
        final LinearLayout content = new LinearLayout(context);
        content.setOrientation(LinearLayout.VERTICAL);

        final org.telegram.ui.Components.PrimeToolbarEditor editor =
                new org.telegram.ui.Components.PrimeToolbarEditor(context, getResourceProvider());
        content.addView(editor, LayoutHelper.createLinear(
                LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 10, 0, 0));

        final TextView hintView = new TextView(context);
        hintView.setGravity(Gravity.CENTER);
        hintView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13);
        hintView.setTextColor(getThemedColor(Theme.key_windowBackgroundWhiteGrayText2));
        hintView.setText("Перетащите кнопку, чтобы поменять порядок или убрать её с панели. Короткое нажатие делает то же самое одним движением.");
        content.addView(hintView, LayoutHelper.createLinear(
                LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 21, 4, 21, 4));

        editor.setOnChange(() -> {
            org.telegram.messenger.PrimeToolbarSettings.setItems(editor.getItems());
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });

        final LinearLayout buttons = new LinearLayout(context);
        buttons.setOrientation(LinearLayout.HORIZONTAL);
        content.addView(buttons, LayoutHelper.createLinear(
                LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 16, 12, 16, 8));

        final TextView resetView = new TextView(context);
        resetView.setGravity(Gravity.CENTER);
        resetView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
        resetView.setTypeface(AndroidUtilities.bold());
        resetView.setText("Сбросить");
        resetView.setTextColor(getThemedColor(Theme.key_windowBackgroundWhiteBlueText));
        resetView.setBackground(Theme.createRadSelectorDrawable(
                getThemedColor(Theme.key_listSelector), 8, 8));
        resetView.setOnClickListener(v -> editor.resetToDefaults());
        buttons.addView(resetView, LayoutHelper.createLinear(0, 44, 1f));

        final TextView doneView = new TextView(context);
        doneView.setGravity(Gravity.CENTER);
        doneView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
        doneView.setTypeface(AndroidUtilities.bold());
        doneView.setText(LocaleController.getString(R.string.Done));
        doneView.setTextColor(getThemedColor(Theme.key_featuredStickers_buttonText));
        doneView.setBackground(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(8),
                getThemedColor(Theme.key_featuredStickers_addButton),
                getThemedColor(Theme.key_featuredStickers_addButtonPressed)));
        buttons.addView(doneView, LayoutHelper.createLinear(0, 44, 1f, 8, 0, 0, 0));

        final BottomSheet sheet = new BottomSheet.Builder(context, false, getResourceProvider())
                .setTitle("Кнопки панели", true)
                .setCustomView(content)
                .create();
        doneView.setOnClickListener(v -> sheet.dismiss());
        showDialog(sheet, dialog -> {
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
    }

    /** Port and domain on one line - the two things the sub-screen can change. */
    private CharSequence tgWsSummary() {
        final String pinned = org.telegram.messenger.TgWsProxyService.forcedDomain();
        return "порт " + org.telegram.messenger.TgWsProxyService.configuredPort()
                + " · " + (pinned.isEmpty() ? "домен авто" : pinned);
    }

    private CharSequence iconPackSummary() {
        final String activeId = org.telegram.messenger.PrimeIconPacks.getActivePackId();
        if (activeId == null) {
            return "родные иконки";
        }
        for (org.telegram.messenger.PrimeIconPacks.Pack pack : org.telegram.messenger.PrimeIconPacks.listPacks()) {
            if (pack.id.equals(activeId)) {
                return pack.name;
            }
        }
        return "родные иконки";
    }

    // ---------------------------------------------------------------------------------------
    // Cards.
    //
    // A card is a run of related rows drawn as one rounded block. The rows are collected here
    // first and only handed to the list by endCard(), because a row cannot know whether it is
    // the last one in its card until the card is finished — and the corners depend on that.
    // ---------------------------------------------------------------------------------------

    private final ArrayList<UItem> cardRows = new ArrayList<>();

    private void row(UItem item) {
        cardRows.add(item);
    }

    private void endCard(ArrayList<UItem> items) {
        final int count = cardRows.size();
        for (int i = 0; i < count; i++) {
            final int position = count == 1
                    ? org.telegram.ui.Cells.PrimeCheckCell.POS_SINGLE
                    : i == 0 ? org.telegram.ui.Cells.PrimeCheckCell.POS_TOP
                    : i == count - 1 ? org.telegram.ui.Cells.PrimeCheckCell.POS_BOTTOM
                    : org.telegram.ui.Cells.PrimeCheckCell.POS_MIDDLE;
            org.telegram.ui.Cells.PrimeCheckCell.Factory.position(cardRows.get(i), position);
        }
        items.addAll(cardRows);
        cardRows.clear();
    }

    /** A switch row. */
    private UItem check(int id, IconBackgroundColors colors, int icon, CharSequence title, boolean checked) {
        return check(id, colors, icon, title, null, checked);
    }

    private UItem check(int id, IconBackgroundColors colors, int icon, CharSequence title,
                        CharSequence subtitle, boolean checked) {
        return org.telegram.ui.Cells.PrimeCheckCell.Factory.check(
                id, 0, colors.top, colors.bottom, icon, title, subtitle, checked);
    }

    /** A switch row wired straight to a {@link org.telegram.messenger.PrimeTweaks} key. */
    private UItem tweak(int id, IconBackgroundColors colors, int icon, CharSequence title, String key) {
        return tweak(id, colors, icon, title, null, key);
    }

    private UItem tweak(int id, IconBackgroundColors colors, int icon, CharSequence title,
                        CharSequence subtitle, String key) {
        return check(id, colors, icon, title, subtitle, org.telegram.messenger.PrimeTweaks.get(key));
    }

    /** A row that opens something. */
    private UItem button(int id, IconBackgroundColors colors, int icon, CharSequence title, CharSequence value) {
        return button(id, colors, icon, title, null, value);
    }

    private UItem button(int id, IconBackgroundColors colors, int icon, CharSequence title,
                         CharSequence subtitle, CharSequence value) {
        return org.telegram.ui.Cells.PrimeCheckCell.Factory.button(
                id, 0, colors.top, colors.bottom, icon, title, subtitle, value);
    }

    private CharSequence sectionTitle() {

        switch (section) {

            case SECTION_INTERFACE: return "Интерфейс";

            case SECTION_CONNECTION: return "Соединение";

            case SECTION_PRIVACY: return "Приватность";

            case SECTION_TOOLS: return "Инструменты";

            case SECTION_MEDIA: return "Медиа и музыка";

            case SECTION_ADVANCED: return "Дополнительно";

            case SECTION_PREMIUM: return "Локальный Premium";

            case SECTION_ABOUT: return "Разрешения и поддержка";

            case SECTION_UI_DIALOGS: return "Список чатов";

            case SECTION_UI_CHAT: return "В чатах";

            case SECTION_UI_APPEARANCE: return "Оформление";

            case SECTION_UI_FEED: return "Лента";

            case SECTION_UI_MUSIC: return "Музыка";

            case SECTION_UI_REACTIONS: return "Реакции";

            case SECTION_UI_FORMAT: return "Даты и числа";

            case SECTION_UI_PROFILE: return "Профиль";

            case SECTION_TOOLS_MAIN: return "Инструменты";

            case SECTION_TOOLS_TAGS: return "Теги сообщений";

            case SECTION_TOOLS_STT: return "Расшифровка голосовых";

            case SECTION_TOOLS_BROWSER: return "Встроенный браузер";

            case SECTION_MEDIA_SEND: return "Отправка и сохранение";

            case SECTION_MEDIA_QUALITY: return "Качество и загрузка";

            case SECTION_MEDIA_CAMERA: return "Камера";

            case SECTION_MEDIA_TRANSLATE: return "Перевод";

            case SECTION_MEDIA_MUSIC: return "Музыка";

            case SECTION_ADVANCED_UPDATES: return "Обновления";

            case SECTION_ADVANCED_PERFORMANCE: return "Быстродействие";

            case SECTION_ADVANCED_DIAGNOSTICS: return "Диагностика";

            case SECTION_ADVANCED_EXPERIMENTAL: return "Эксперименты";

            case SECTION_PREMIUM_CHATS: return "Чаты и папки";

            case SECTION_PREMIUM_MEDIA: return "Медиа и стикеры";

            case SECTION_PREMIUM_PROFILE: return "Профиль и текст";

            case SECTION_LOGO: return "PrimeGram";

            default: return "Настройки PrimeGram";

        }

    }

    @Override

    protected CharSequence getTitle() {

        return sectionTitle();

    }

    /**
     * The "Включить VLESS-сервер" switch. Off: disconnect and remember which server it was, so it
     * does not come back by itself at the next start. On: reconnect that one - or send the user to
     * the servers screen when there is nothing to connect to, or when the server needs the system
     * VPN consent (AmneziaWG), which only a screen can ask for.
     */
    private void toggleVlessServer() {
        if (org.telegram.messenger.PrimeVpnServerStore.isConnected()) {
            org.telegram.messenger.PrimeVpnServerStore.disconnectAll();
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
            return;
        }
        final org.telegram.messenger.PrimeVpnServerStore.Server server = org.telegram.messenger.PrimeVpnServerStore.getLastServer();
        if (server == null) {
            android.widget.Toast.makeText(getContext(), "Серверов пока нет: добавьте свой или получите бесплатный ключ", android.widget.Toast.LENGTH_LONG).show();
            presentFragment(new PrimeVpnServersActivity());
            return;
        }
        if (org.telegram.messenger.PrimeVpnServerStore.PROTOCOL_AWG.equals(server.protocol)) {
            presentFragment(new PrimeVpnServersActivity());
            return;
        }
        android.widget.Toast.makeText(getContext(), "Подключаемся...", android.widget.Toast.LENGTH_SHORT).show();
        org.telegram.messenger.PrimeVpnServerStore.connectProxyAsync(server, ok -> {
            if (getContext() != null && !ok) {
                android.widget.Toast.makeText(getContext(), "«" + server.name + "» не отвечает", android.widget.Toast.LENGTH_LONG).show();
            }
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
    }

    private String customServerStatusText() {
        if (VpnSDK.isAwgUp()) {
            return "Подключён AmneziaWG.";
        }
        if (VpnSDK.isProxyRunning()) {
            return "Подключён свой сервер.";
        }
        final String lastError = VpnSDK.getProxyLastError();
        if (org.telegram.messenger.PrimeVpnServerStore.getActiveServerId() != null && lastError != null && !lastError.isEmpty()) {
            return "Сервер не запустился (" + lastError + ").";
        }
        return "Не подключён.";
    }

    @Override

    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {

        if (section == SECTION_ROOT) {
            fillRoot(items);
            return;
        }

        if (section == SECTION_LOGO) {
            items.add(primeLogoOnlyCell());
            return;
        }

        final SharedPreferences preferences = MessagesController.getGlobalMainSettings();
        final MessagesController messagesController = MessagesController.getInstance(currentAccount);

        if (section == SECTION_INTERFACE) {
            row(check(ID_SIDEBAR_ENABLED, IconBackgroundColors.BLUE, R.drawable.msg_list,
                    "Боковая панель", preferences.getBoolean("primegram_sidebar_enabled", true)));
            if (preferences.getBoolean("primegram_sidebar_enabled", true)) {
                row(button(ID_SIDEBAR_ZONE, IconBackgroundColors.BLUE_LIGHT, R.drawable.msg_select,
                        "Зона активации", org.telegram.messenger.PrimeSidebarZone.describe()));
            }
            endCard(items);
            items.add(UItem.asShadow("Вертикальная панель на главном экране: переключение аккаунтов, кошелёк, прокси и настройки в одно движение от края экрана.\n\nЗона активации — часть экрана, где панель отзывается на свайп. По умолчанию это вся левая треть, и она спорит с листанием вкладок; её можно сузить и сдвинуть туда, куда дотягивается палец."));

            items.add(UItem.asHeader("Разделы"));
            hubTile(SECTION_UI_DIALOGS, IconBackgroundColors.BLUE, R.drawable.msg_folders,
                    "Список чатов", "Истории, архив, вкладки");
            hubTile(SECTION_UI_CHAT, IconBackgroundColors.GREEN, R.drawable.msg_msgbubble3,
                    "В чатах", "Сообщения, стикеры");
            hubTile(SECTION_UI_APPEARANCE, IconBackgroundColors.PURPLE, R.drawable.msg_colors,
                    "Оформление", "Пузыри, аватарки");
            hubTile(SECTION_UI_REACTIONS, IconBackgroundColors.ORANGE, R.drawable.msg_reactions,
                    "Реакции", "Где показывать");
            hubTile(SECTION_UI_FORMAT, IconBackgroundColors.CYAN, R.drawable.msg_calendar2,
                    "Даты и числа", "Время, округление");
            hubTile(SECTION_UI_PROFILE, IconBackgroundColors.BLUE_DEEP, R.drawable.msg_info,
                    "Профиль", "ID и дата-центр");
            hubTile(SECTION_UI_FEED, IconBackgroundColors.GRAY, R.drawable.msg_menu_stories,
                    "Лента", "Вкладка каналов");
            hubTile(SECTION_UI_MUSIC, IconBackgroundColors.CYAN, R.drawable.msg_filled_data_music,
                    "Музыка", "Вкладка с плеером");
            flushHubTiles(items);
            items.add(UItem.asShadow(null));
        }

        if (section == SECTION_UI_DIALOGS) {
            primeStartFolderRows(items);
            items.add(UItem.asShadow(null));
            row(tweak(ID_HIDE_STORIES, IconBackgroundColors.PURPLE, R.drawable.msg_stories_myhide,
                    "Скрыть истории", org.telegram.messenger.PrimeTweaks.HIDE_STORIES));
            row(tweak(ID_HIDE_CONTACTS_SUGGEST, IconBackgroundColors.GREEN, R.drawable.msg_contacts,
                    "Скрыть «Ваши контакты в Telegram»",
                    "Список контактов под чатами, когда чатов мало",
                    org.telegram.messenger.PrimeTweaks.HIDE_CONTACTS_SUGGEST));
            row(tweak(ID_HIDE_FAB, IconBackgroundColors.BLUE, R.drawable.msg_message,
                    "Скрыть кнопку «Написать»", org.telegram.messenger.PrimeTweaks.HIDE_FLOATING_BUTTON));
            endCard(items);

            items.add(UItem.asHeader("Кнопка «Написать» и превью"));
            if (fabShapeCards() != null) {
                items.add(UItem.asCustom(ID_FAB_SHAPE_CARDS, fabShapeCards()));
            }
            if (senderAvatarCards() != null) {
                items.add(UItem.asCustom(ID_SENDER_AVATAR_CARDS, senderAvatarCards()));
            }

            items.add(UItem.asHeader("Архив и вкладки"));
            row(check(ID_ARCHIVE_ON_PULL, IconBackgroundColors.ORANGE, R.drawable.msg_archive_hide,
                    "Архив открывается потягиванием", org.telegram.messenger.SharedConfig.archiveHidden));
            row(tweak(ID_DISABLE_UNARCHIVE_SWIPE, IconBackgroundColors.ORANGE_DEEP, R.drawable.msg_unarchive,
                    "Не разархивировать свайпом", org.telegram.messenger.PrimeTweaks.DISABLE_UNARCHIVE_SWIPE));
            row(tweak(ID_HIDE_ARCHIVE_FOLDER, IconBackgroundColors.GRAY, R.drawable.msg_archive,
                    "Убрать строку «Архив»", org.telegram.messenger.PrimeTweaks.HIDE_ARCHIVE_FOLDER));
            row(tweak(ID_HIDE_ALL_CHATS, IconBackgroundColors.CYAN, R.drawable.msg_folders,
                    "Убрать вкладку «Все чаты»", org.telegram.messenger.PrimeTweaks.HIDE_ALL_CHATS));
            endCard(items);
            items.add(info(4, "Список чатов",
                    "Ничего не удаляется — только убирается с глаз.",
                    "Истории убираются там же, где принимается решение о их показе, поэтому пустого места не остаётся.\n\nКнопка «Написать» прячется только в списке чатов — при выборе чата для пересылки она остаётся, иначе подтвердить отправку было бы нечем.\n\nСвайп внутри архива блокируется только для действия «Архивировать»; если у вас на свайп назначено «Прочитать» или «Закрепить», оно продолжит работать.\n\nСтрока «Архив» пропадает только из списка — сам архив и всё, что в нём лежит, остаётся на месте и открывается из бокового меню.\n\nВкладка «Все чаты» убирается, если у вас есть хотя бы одна папка: без папок убирать нечего, иначе не осталось бы ни одной вкладки.\n\nАватарка отправителя показывается перед текстом последнего сообщения и только в группах: в личной переписке она бы повторяла аватарку самого чата, стоящую в паре пикселей левее. Свои сообщения остаются без значка."));
        }

        if (section == SECTION_UI_CHAT) {
            row(check(ID_STICKER_DYNAMIC_ORDER, IconBackgroundColors.ORANGE_DEEP, R.drawable.msg_sticker,
                    "Не поднимать использованный набор стикеров",
                    "Порядок наборов остаётся таким, как вы его расставили",
                    !SharedConfig.updateStickersOrderOnSend));
            row(check(ID_ONLINE_DOTS, IconBackgroundColors.GREEN, R.drawable.msg_online,
                    "Точка «в сети» у аватарок в группах",
                    org.telegram.ui.Cells.PrimeMessageMarks.isOnlineDotsEnabled()));
            row(tweak(ID_HIDE_SHARE_BUTTON, IconBackgroundColors.BLUE, R.drawable.msg_share,
                    "Скрыть кнопку «Поделиться»", org.telegram.messenger.PrimeTweaks.HIDE_SHARE_BUTTON));
            row(tweak(ID_EDITED_AS_ICON, IconBackgroundColors.ORANGE, R.drawable.msg_edit,
                    "«Изменено» значком", org.telegram.messenger.PrimeTweaks.EDITED_AS_ICON));
            row(tweak(ID_HIDE_SEND_AS_PEER, IconBackgroundColors.GRAY, R.drawable.msg_channel,
                    "Скрыть выбор «отправить от имени»", org.telegram.messenger.PrimeTweaks.HIDE_SEND_AS_PEER));
            row(tweak(ID_COMMA_AFTER_MENTION, IconBackgroundColors.CYAN, R.drawable.msg_mention,
                    "Запятая после упоминания", org.telegram.messenger.PrimeTweaks.COMMA_AFTER_MENTION));
            row(tweak(ID_HIDE_KEYBOARD_ON_SCROLL, IconBackgroundColors.BLUE_DEEP, R.drawable.msg_go_down,
                    "Прятать клавиатуру при прокрутке", org.telegram.messenger.PrimeTweaks.HIDE_KEYBOARD_ON_SCROLL));
            endCard(items);

            items.add(UItem.asHeader("Время на стикерах и кружочках"));
            if (stickerTimeCards() != null) {
                items.add(UItem.asCustom(ID_STICKER_TIME_CARDS, stickerTimeCards()));
            }

            items.add(UItem.asHeader("Размер стикеров"));
            // The preview sits between the header and the controls, so the sticker being resized
            // is on screen at the same time as the thing resizing it. Below the slider it would be
            // pushed off by the keyboard-height of card rows underneath.
            if (stickerPreviewCell() != null) {
                items.add(UItem.asCustom(ID_CHAT_PREVIEW, stickerPreviewCell()));
            }
            if (stickerSizeCards() != null) {
                items.add(UItem.asCustom(ID_STICKER_SIZE_CARDS, stickerSizeCards()));
            }
            if (stickerSizeSlider() != null) {
                items.add(UItem.asCustom(ID_STICKER_SIZE_SLIDER, stickerSizeSlider()));
            }

            items.add(UItem.asHeader("Двойное нажатие по сообщению"));
            if (doubleTapCards() != null) {
                items.add(UItem.asCustom(ID_DOUBLE_TAP_CARDS, doubleTapCards()));
            }
            // Only meaningful when a double tap actually sets a reaction. Straight to Telegram's own
            // picker rather than our own: it already handles the whole emoji set, custom emoji and
            // the Premium rules around them, and a second picker would be a second set of rules to
            // keep in step with the first.
            if (org.telegram.messenger.PrimeTweaks.doubleTapAction() == org.telegram.messenger.PrimeTweaks.DOUBLE_TAP_REACTION) {
                row(button(ID_DOUBLE_TAP_REACTION, IconBackgroundColors.ORANGE, R.drawable.msg_reactions,
                        "Какая реакция", doubleTapReactionName()));
                endCard(items);
            }

            items.add(UItem.asHeader("Меню сообщения"));
            row(tweak(ID_MENU_SAVE, IconBackgroundColors.ORANGE, R.drawable.msg_saved,
                    "Пункт «В избранное»", org.telegram.messenger.PrimeTweaks.MENU_SAVE_TO_SAVED));
            row(tweak(ID_MENU_DETAILS, IconBackgroundColors.BLUE, R.drawable.msg_info,
                    "Пункт «Подробности»", org.telegram.messenger.PrimeTweaks.MENU_DETAILS));
            row(tweak(ID_ADMIN_SHORTCUTS, IconBackgroundColors.RED, R.drawable.msg_admins,
                    "Админ-действия", org.telegram.messenger.PrimeTweaks.ADMIN_SHORTCUTS));
            endCard(items);
            items.add(info(2, "В чатах",
                    "Новые пункты появляются внизу меню долгого нажатия.",
                    "Клавиатура закрывается только при прокрутке пальцем — переход к ответу или новое сообщение её не тронут.\n\n«В избранное» пересылает сообщение в «Избранное» без выбора чата, альбом целиком.\n\n«Подробности» показывает ID сообщения, отправителя и время отправки и правки — всё копируется одной кнопкой.\n\nАдмин-действия — «Забанить» и «Удалить все сообщения» — появляются только в группах, где у вас есть право блокировать участников, и только на чужих сообщениях. Оба спрашивают подтверждение. Автора-канал они не трогают: это другой запрос, и он остаётся в профиле."));
        }

        if (section == SECTION_UI_APPEARANCE) {
            // Stage 2 pilot: only changes the corner radius of this settings screen's own cards
            // so far (see PrimeOptionCardsCell) - chat bubbles and everything else still render
            // through the same code they always have, on purpose, until this proves out.
            items.add(UItem.asHeader("Дизайн-система (пилот)"));
            if (designSystemCards() != null) {
                items.add(UItem.asCustom(ID_DESIGN_SYSTEM_CARDS, designSystemCards()));
            }
            items.add(UItem.asShadow("Меняет форму и тени элементов во всех настройках PrimeGram: карточек, плиток, переключателей, чипов. «Material» — крупнее скругления и тени у плиток. Чаты и остальной интерфейс Telegram пока не затронуты."));

            // The preview is not a row here - attachPinnedPreview() holds it above the list, so it
            // stays visible for every switch in the section rather than only the first few.
            row(tweak(ID_MAIN_TITLE_USERNAME, IconBackgroundColors.BLUE_DEEP, R.drawable.msg_contacts_name,
                    "Вместо логотипа — своё имя", org.telegram.messenger.PrimeTweaks.MAIN_TITLE_USERNAME));
            row(tweak(ID_HIDE_EMOJI_STATUS, IconBackgroundColors.ORANGE, R.drawable.msg_smile_status,
                    "Скрыть свой эмодзи-статус", org.telegram.messenger.PrimeTweaks.HIDE_EMOJI_STATUS));
            row(tweak(ID_HIDE_SETTINGS_HEADER, IconBackgroundColors.GRAY, R.drawable.msg_settings,
                    "Убрать шапку профиля в настройках", org.telegram.messenger.PrimeTweaks.HIDE_SETTINGS_HEADER));
            row(tweak(ID_FORCE_SNOW, IconBackgroundColors.CYAN, R.drawable.msg_colors,
                    "Снег круглый год", org.telegram.messenger.PrimeTweaks.FORCE_SNOW));
            row(button(ID_ICON_PACKS, IconBackgroundColors.RED, R.drawable.msg_photos,
                    "Наборы иконок", iconPackSummary()));
            row(check(ID_NON_ISLAND_UI, IconBackgroundColors.GRAY, R.drawable.msg_colors,
                    "Классический плоский вид", org.telegram.messenger.NonIslandHelper.isEnabled()));
            row(check(ID_NAVIGATION_DRAWER, IconBackgroundColors.GRAY, R.drawable.menu_sidebar_left,
                    "Боковое меню вместо вкладок снизу", org.telegram.messenger.DrawerHelper.isEnabled()));
            if (!org.telegram.messenger.DrawerHelper.isEnabled()) {
                row(check(ID_MAIN_TABS_COMPACT, IconBackgroundColors.GRAY, R.drawable.msg_list,
                        "Компактные вкладки снизу", org.telegram.messenger.MainTabsHelper.isCompact()));
                row(check(ID_MAIN_TABS_HIDE, IconBackgroundColors.GRAY, R.drawable.msg_archive_hide,
                        "Скрыть вкладки снизу", org.telegram.messenger.MainTabsHelper.isHidden()));
            }
            endCard(items);
            if (avatarCornersCell() != null) {
                items.add(UItem.asCustom(ID_AVATAR_CORNERS, avatarCornersCell()));
            }

            items.add(UItem.asHeader("Заголовок чата"));
            if (headerAlignCards() != null) {
                items.add(UItem.asCustom(ID_HEADER_ALIGN_CARDS, headerAlignCards()));
            }

            items.add(UItem.asHeader("Форма пузырей"));
            if (bubbleTailCards() != null) {
                items.add(UItem.asCustom(ID_BUBBLE_TAIL_CARDS, bubbleTailCards()));
            }
            if (bubbleRadiusEditor() != null) {
                items.add(UItem.asCustom(ID_BUBBLE_RADIUS_EDITOR, bubbleRadiusEditor()));
            }

            items.add(info(1, "Оформление",
                    "Форма аватарок меняется сразу и везде.",
                    "Снегопад и новогодняя шапка у заголовка — те же, что Telegram показывает 31 декабря, только без привязки к дате.\n\nЗаголовок центрируется лишь когда для этого есть место: если название длинное и наехало бы на кнопки, оно остаётся слева.\n\nФорма аватарок меняется прямо во время перетаскивания и сразу везде — в списке чатов, в шапке чата, в профиле. Круги, которые рисует не аватарка, а что-то другое — кружочки-видео, значки — остаются кругами.\n\nСкругление задаётся долей, а не числом точек: поэтому на маленькой аватарке оно выглядит так же, как на большой, и в примере показаны сразу четыре размера.\n\n«Классический плоский вид» откатывает недавний «island»-редизайн (скруглённые плавающие панели, стеклянные эффекты) обратно к плоскому виду прежних версий Telegram — панель ввода, вкладки, шапки чатов и списка чатов. Открытые экраны обновляются при следующем открытии."));
        }

        if (section == SECTION_UI_REACTIONS) {
            row(tweak(ID_HIDE_REACTIONS_CHANNELS, IconBackgroundColors.BLUE, R.drawable.msg_channel,
                    "Скрыть в каналах", org.telegram.messenger.PrimeTweaks.HIDE_REACTIONS_CHANNELS));
            row(tweak(ID_HIDE_REACTIONS_GROUPS, IconBackgroundColors.GREEN, R.drawable.msg_groups,
                    "Скрыть в группах", org.telegram.messenger.PrimeTweaks.HIDE_REACTIONS_GROUPS));
            row(tweak(ID_HIDE_REACTIONS_PRIVATE, IconBackgroundColors.ORANGE, R.drawable.msg_contacts,
                    "Скрыть в личных чатах", org.telegram.messenger.PrimeTweaks.HIDE_REACTIONS_PRIVATE));
            endCard(items);
            items.add(UItem.asShadow("Реакции перестают рисоваться под сообщениями выбранного типа чатов. Ставить свои реакции через меню сообщения по-прежнему можно."));
        }

        if (section == SECTION_UI_FORMAT) {
            row(check(ID_RELATIVE_LAST_SEEN, IconBackgroundColors.BLUE, R.drawable.msg_contacts_time,
                    "«5 минут назад» вместо времени",
                    org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.RELATIVE_LAST_SEEN)));
            row(check(ID_NO_NUMBER_ROUNDING, IconBackgroundColors.GREEN, R.drawable.msg_stats,
                    "Не округлять числа",
                    org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.DISABLE_NUMBER_ROUNDING)));
            row(check(ID_TIME_WITH_SECONDS, IconBackgroundColors.CYAN, R.drawable.msg_calendar2,
                    "Показывать секунды во времени",
                    org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.TIME_WITH_SECONDS)));
            endCard(items);
            items.add(UItem.asShadow("«Был(а) 5 минут назад» вместо метки времени — только для последних суток, дальше точная дата понятнее. Числа подписчиков и просмотров показываются полностью: 1 234 567 вместо 1M. Секунды добавляются везде, где показывается время, с сохранением 12- или 24-часового формата вашей локали."));
        }

        if (section == SECTION_UI_PROFILE) {
            row(tweak(ID_SHOW_ID_AND_DC, IconBackgroundColors.BLUE, R.drawable.msg_info,
                    "Показывать ID и дата-центр", org.telegram.messenger.PrimeTweaks.SHOW_ID_AND_DC));
            endCard(items);
            items.add(UItem.asShadow("Строка с числовым ID собеседника, канала или группы — по нажатию копируется. Дата-центр показывается только когда у собеседника есть аватар: узнать его больше неоткуда."));
        }

        if (section == SECTION_UI_FEED) {
            row(check(ID_FEED_HIDDEN, IconBackgroundColors.GRAY, R.drawable.msg_menu_stories,
                    "Скрыть вкладку «Лента»", preferences.getBoolean("primegram_feed_hidden", false)));
            endCard(items);
            items.add(UItem.asShadow("Убирает вкладку из нижней панели целиком. Остальные настройки ниже действуют, только пока лента показана."));

            row(check(ID_FEED_EXCLUDE_MUTED, IconBackgroundColors.ORANGE, R.drawable.msg_mute,
                    "Скрывать чаты без уведомлений",
                    preferences.getBoolean("primegram_feed_exclude_muted", false)));
            row(check(ID_FEED_EXCLUDE_ARCHIVED, IconBackgroundColors.GRAY, R.drawable.msg_archive,
                    "Скрывать чаты из архива",
                    preferences.getBoolean("primegram_feed_exclude_archived", false)));
            endCard(items);
            items.add(UItem.asShadow("Настройки отображения каналов и групп во вкладке Лента."));
        }

        if (section == SECTION_UI_MUSIC) {
            row(check(ID_MUSIC_TAB_SHOWN, IconBackgroundColors.CYAN, R.drawable.msg_filled_data_music,
                    "Показать вкладку «Музыка»",
                    preferences.getBoolean("primegram_music_tab_shown", false)));
            endCard(items);
            items.add(UItem.asShadow("Отдельная вкладка в нижней панели: собственный плеер с рекомендациями, плейлистами, текстами песен и локальной библиотекой. Скрыта по умолчанию."));

            if (preferences.getBoolean("primegram_music_tab_shown", false)) {
                row(button(ID_MUSIC_PLAYER_SETTINGS, IconBackgroundColors.CYAN, R.drawable.msg_filled_data_music,
                        "Эквалайзер и звук", org.telegram.messenger.music.PrimeEqualizer.isEnabled() ? "Включён" : "Выключен"));
                endCard(items);
                items.add(UItem.asShadow("Настройки эквалайзера для встроенного плеера."));
            }
        }

        if (section == SECTION_CONNECTION) {
            row(check(ID_VLESS_TOGGLE, IconBackgroundColors.PURPLE, R.drawable.msg_secret,
                    "Включить VLESS-сервер", org.telegram.messenger.PrimeVpnServerStore.isConnected()));
            row(button(ID_FREE_KEY, IconBackgroundColors.GREEN, R.drawable.msg_gift_premium,
                    "Получить бесплатный ключ", "сторонний сервис, только по вашему подтверждению"));
            row(button(ID_VLESS_CUSTOM_KEY, IconBackgroundColors.PURPLE, R.drawable.msg_link2,
                    "Свои серверы", org.telegram.messenger.PrimeVpnServerStore.getServers().size() + " добавлено"));
            endCard(items);
            items.add(UItem.asShadow(customServerStatusText() + " VLESS, VMess, Trojan, Shadowsocks, SOCKS и AmneziaWG с вашими собственными ключами — на случай, если основной туннель заблокирован."));

            row(check(ID_TGWS_PROXY, IconBackgroundColors.GREEN, R.drawable.msg_satellite,
                    "Включить TgWs-сервер", preferences.getBoolean("primegram_tgws_enabled", true)));
            row(button(ID_TGWS_SETTINGS, IconBackgroundColors.CYAN, R.drawable.msg_settings,
                    "Настройки сервера", tgWsSummary()));
            endCard(items);
            items.add(UItem.asShadow("Локальный SOCKS5-сервер, через который приложение ходит в сеть в обход блокировок. Домен подключения, порт и журнал — на отдельном экране."));

            row(check(ID_TGWS_BACKGROUND, IconBackgroundColors.GREEN, R.drawable.msg2_battery,
                    "Не работать в фоне", org.telegram.messenger.PrimeBackgroundProxy.isBackgroundWorkDisabled()));
            endCard(items);
            items.add(UItem.asShadow("Останавливает локальный сервер вскоре после сворачивания приложения и запускает заново при открытии — экономит батарею на слабых устройствах. Push-уведомления продолжают приходить как обычно: они идут через Google (FCM), а не через этот сервер."));

            row(check(ID_TGWS_NOTIFICATION, IconBackgroundColors.GREEN, R.drawable.msg_notifications,
                    "Показывать уведомление", org.telegram.messenger.TgWsProxyService.isNotificationEnabled()));
            endCard(items);
            items.add(UItem.asShadow("Постоянное уведомление нужно Android, чтобы держать прокси в фоне. Если выключить, оно убирается, но сервис перестаёт быть foreground — система может останавливать его в фоне. Для стабильной работы в фоне оставьте уведомление включённым."));

            boolean batteryOptOk = AndroidUtilities.isIgnoringBatteryOptimizations();
            row(button(ID_BATTERY_OPTIMIZATION, IconBackgroundColors.ORANGE, R.drawable.msg_speed,
                    "Отключить оптимизацию батареи",
                    batteryOptOk ? "Разрешено" : "Не разрешено"));
            endCard(items);
            items.add(UItem.asShadow("На некоторых прошивках (MIUI, OneUI и т.п.) система агрессивно закрывает фоновые процессы, из-за чего прокси отключается и уведомления приходят с задержкой. Разрешение \"Без ограничений\" для батареи устраняет эту проблему."));

            final boolean vpnGuardOn = org.telegram.messenger.PrimeVpnGuard.isEnabled();
            row(check(ID_VPN_GUARD, IconBackgroundColors.CYAN, R.drawable.msg_secret,
                    "Отключать прокси при включённом VPN", vpnGuardOn));
            if (vpnGuardOn) {
                final int count = org.telegram.messenger.PrimeVpnGuard.getWhitelist().size();
                row(button(ID_VPN_GUARD_WHITELIST, IconBackgroundColors.CYAN, R.drawable.msg_contacts,
                        "Не трогать для...", count == 0 ? "не выбрано" : count + " прилож."));
            }
            endCard(items);
            items.add(UItem.asShadow("Прокси выключается сам, пока активен системный VPN, и включается обратно, когда VPN пропадает — держать оба сразу обычно бессмысленно. В списке исключений можно отметить VPN-приложения, при которых прокси трогать не нужно; Android по соображениям приватности не всегда сообщает, какое именно VPN-приложение сейчас активно — если он не сказал, решает общий переключатель выше."));

            row(check(ID_NARROW_NETWORK, IconBackgroundColors.BLUE, R.drawable.msg_speed,
                    "Работа в узких сетях", org.telegram.messenger.PrimeTweaks.narrowNetworkMode()));
            endCard(items);
            items.add(UItem.asShadow("Режим для сетей до 256 КБ/с: снижает размер чанков и количество параллельных загрузок, отключает фоновую предзагрузку и автовоспроизведение, а также выставляет приоритет загрузки: 1. Текст -> 2. Медиа -> 3. Гифки и стикеры."));
        }

        if (section == SECTION_PRIVACY) {
            boolean pinEnrolled = org.telegram.messenger.PrimePinSession.isEnabled();
            row(check(ID_PIN_ENABLE, IconBackgroundColors.BLUE, R.drawable.msg_pin_code,
                    "PIN-код при запуске", pinEnrolled));
            if (pinEnrolled) {
                boolean hasEmergency = org.telegram.messenger.PrimePinSession.hasEmergencyPin();
                row(primePinPolicyChips());
                row(button(ID_PIN_EMERGENCY, IconBackgroundColors.RED, R.drawable.msg_delete,
                        "Аварийный PIN-код", hasEmergency ? "Изменить" : "Настроить"));
                if (hasEmergency) {
                    row(button(ID_PIN_EMERGENCY_DISABLE, IconBackgroundColors.GRAY, R.drawable.msg_block,
                            "Отключить аварийный PIN-код", null));
                }
                row(button(ID_PIN_DISABLE, IconBackgroundColors.GRAY, R.drawable.msg_block,
                        "Отключить PIN-код", null));
            }
            endCard(items);
            items.add(UItem.asShadow("PIN защищает вход в приложение — никто не увидит, сколько цифр вы ввели. Отдельно от системного код-пароля Telegram. Не шифрует базу данных на устройстве, только закрывает интерфейс."));

            String fake = org.telegram.messenger.PrimeGramPrivacy.getFakePhone();
            row(check(ID_HIDE_PHONE, IconBackgroundColors.RED, R.drawable.msg_secret,
                    "Скрывать свой номер в профиле",
                    org.telegram.messenger.PrimeGramPrivacy.isHidePhoneEnabled()));
            row(button(ID_FAKE_PHONE, IconBackgroundColors.ORANGE, R.drawable.msg_newphone,
                    "Свой номер для показа", fake.isEmpty() ? "не задан" : fake));
            endCard(items);
            items.add(UItem.asShadow("Меняет только то, что показано на вашем экране — удобно для скриншотов. Номер на сервере и у собеседников не меняется."));

            if (org.telegram.messenger.GreyZone.isDebugVisible()) {
                row(button(ID_GREY_ZONE, IconBackgroundColors.GRAY, R.drawable.msg_warning, "Серая зона",
                        org.telegram.messenger.GreyZone.isAccepted() ? "Включена" : "Требует подтверждения"));
                endCard(items);
                items.add(UItem.asShadow("Функции, снимающие ограничения собеседника, и режим призрака. Разработчик их не одобряет — используются на ваш страх и риск."));
            }

            boolean autoDeleteEnabled = org.telegram.messenger.PrimeAutoDelete.isGloballyEnabled();
            row(check(ID_AUTO_DELETE_ENABLE, IconBackgroundColors.GRAY, R.drawable.msg_delete,
                    "Автоудаление своих сообщений", autoDeleteEnabled));
            if (autoDeleteEnabled) {
                row(primeAutoDeletePeriodChips());
            }
            endCard(items);
            items.add(UItem.asShadow("Собственные сообщения (не пересланные, без медиа-само­уничтожения) в обычных чатах удаляются сами через заданное время после отправки. На секретные чаты не влияет — там уже есть свой таймер. Можно включить/выключить отдельно для конкретного чата в его меню."));

            row(check(ID_HIDE_NOTIFICATION_TEXT, IconBackgroundColors.GRAY, R.drawable.msg_secret,
                    "Скрывать текст в уведомлениях", org.telegram.messenger.PrimeGramPrivacy.isHideNotificationTextEnabled()));
            endCard(items);
            items.add(UItem.asShadow("В пуш-уведомлениях будет видно только имя отправителя/чата — без текста сообщения, медиа и подписей кнопок. Открыв само уведомление или приложение, вы всё равно увидите сообщение целиком; в самом приложении текст скрывается только на экране блокировки/шторке."));

            row(check(ID_ANON_FILENAMES, IconBackgroundColors.GRAY, R.drawable.msg_secret,
                    "Обезличивать имена скачанных файлов", org.telegram.messenger.PrimeFileNames.isEnabled()));
            row(check(ID_STRIP_METADATA, IconBackgroundColors.GRAY, R.drawable.msg_secret,
                    "Удалять EXIF/GPS из отправляемых файлов", org.telegram.messenger.PrimeOutgoingMetadata.isEnabled()));
            endCard(items);
            items.add(UItem.asShadow("Первое — файлы, скачанные внутри приложения, сохраняются на диск под случайным именем вместо исходного (не влияет на явное «Сохранить как»/в галерею). Второе — из фото и файлов, отправляемых как документ (не как «Фото» — там Telegram и так пересобирает картинку), вырезаются метаданные съёмки и координаты GPS перед загрузкой на сервер, без потери качества."));
        }

        if (section == SECTION_TOOLS) {
            hubTile(SECTION_TOOLS_MAIN, IconBackgroundColors.BLUE, R.drawable.msg_customize,
                    "Инструменты", "Ссылки, поиск, боты");
            hubTile(SECTION_TOOLS_TAGS, IconBackgroundColors.ORANGE, R.drawable.msg_pin,
                    "Теги сообщений", "Видны только вам");
            hubTile(SECTION_TOOLS_STT, IconBackgroundColors.GREEN, R.drawable.msg_tabs_mic1,
                    "Расшифровка голосовых", "Без Premium");
            hubTile(SECTION_TOOLS_BROWSER, IconBackgroundColors.CYAN, R.drawable.msg_instant,
                    "Встроенный браузер", "Реклама, DNS");
            flushHubTiles(items);
            items.add(UItem.asShadow(null));
        }

        if (section == SECTION_TOOLS_TAGS) {
            row(button(ID_MESSAGE_TAGS, IconBackgroundColors.ORANGE, R.drawable.msg_pin,
                    "Помеченные сообщения", String.valueOf(org.telegram.messenger.MessageTagsStore.count())));
            endCard(items);
            items.add(UItem.asShadow("Задержите сообщение в чате и выберите «Пометить тегом». Тег виден прямо на сообщении в чате и хранится только на этом устройстве — собеседник его не видит."));
        }

        if (section == SECTION_TOOLS_MAIN) {
            row(check(ID_TEXT_TOOLBAR, IconBackgroundColors.BLUE, R.drawable.msg_photo_text2,
                    "Панель форматирования", org.telegram.messenger.PrimeToolbarSettings.isEnabled()));
            if (org.telegram.messenger.PrimeToolbarSettings.isEnabled()) {
                row(button(ID_TOOLBAR_BUTTONS, IconBackgroundColors.BLUE_LIGHT, R.drawable.msg_select,
                        "Кнопки панели", toolbarSummary()));
            }
            endCard(items);
            items.add(UItem.asShadow("Ряд кнопок над полем ввода: жирный, курсив, моноширинный, зачёркнутый, подчёркнутый, спойлер, ссылка, цитата, сброс форматирования и копирование. Появляется, когда в поле ввода что-то выделено, и заменяет собой системное меню выделения — иначе два ряда кнопок спорили бы за одно и то же место."));

            row(check(ID_LINK_PREVIEW, IconBackgroundColors.CYAN, R.drawable.msg_link,
                    "Предпросмотр ссылок", org.telegram.messenger.PrimeLinkPreviewSettings.isEnabled()));
            endCard(items);
            items.add(UItem.asShadow("Задержите ссылку в чате — страница откроется в маленьком окне. Тап по окну открывает её во встроенном браузере. Учтите: страница загружается по-настоящему, то есть тратит трафик и сайт узнаёт о посещении."));

            row(button(ID_SEARCH_PLUS, IconBackgroundColors.GREEN, R.drawable.msg_usersearch,
                    "Поиск+", "ID, телефон, ссылка"));
            row(button(ID_TEMP_SUBS, IconBackgroundColors.ORANGE, R.drawable.msg_autodelete,
                    "Временные подписки",
                    String.valueOf(org.telegram.messenger.TempSubStore.getAll().size())));
            endCard(items);
            items.add(UItem.asShadow("Поиск+ находит профиль по числовому ID, номеру телефона, @username или ссылке t.me — там, где обычный поиск отказывается искать.\n\nВременная подписка отписывает от канала сама, через выбранный срок от часа до месяца. Включается в меню самого канала."));

            row(button(ID_BOT_LOGIN, IconBackgroundColors.PURPLE, R.drawable.msg_bot,
                    "Вход в бота", "по токену"));
            endCard(items);
            items.add(UItem.asShadow("Вход в аккаунт бота по токену BotFather. Бот занимает отдельный слот аккаунта — сессия бота отдельна от вашей, это устройство протокола Telegram."));
        }

        if (section == SECTION_TOOLS_STT) {
            boolean hasPremium = org.telegram.messenger.UserConfig.getInstance(currentAccount).hasRealPremium();
            {
                row(check(ID_WHISPER_ENABLED, IconBackgroundColors.GREEN, R.drawable.msg_tabs_mic1,
                        "Расшифровывать на устройстве", org.telegram.messenger.PrimeWhisper.isEnabled()));
                // Offered to Premium accounts too. The assumption used to be that Telegram's own
                // transcription makes this pointless for them; in practice the local model reads
                // some voices better, and someone who has noticed that should be able to choose
                // without giving up their subscription.
                if (hasPremium && org.telegram.messenger.PrimeWhisper.isEnabled()) {
                    row(check(ID_WHISPER_PREFER, IconBackgroundColors.PURPLE, R.drawable.msg_tabs_mic1,
                            "Вместо расшифровки Telegram",
                            org.telegram.messenger.PrimeWhisper.preferOverPremium()));
                }
                if (org.telegram.messenger.PrimeWhisper.isEnabled()) {
                    final int model = org.telegram.messenger.PrimeWhisper.getModel();
                    row(button(ID_WHISPER_MODEL, IconBackgroundColors.BLUE, R.drawable.msg_download_settings,
                            "Модель", org.telegram.messenger.PrimeWhisper.MODEL_NAMES[model]));
                    row(button(ID_WHISPER_DOWNLOAD, IconBackgroundColors.CYAN, R.drawable.msg_download,
                            org.telegram.messenger.PrimeWhisper.isModelDownloaded(model) ? "Удалить модель" : "Загрузить модель",
                            org.telegram.messenger.PrimeWhisper.MODEL_DESCRIPTIONS[model], null));
                    row(primeWhisperLanguageChips());
                }
                endCard(items);
                items.add(UItem.asShadow("Распознавание идёт прямо на телефоне: запись никуда не отправляется и работает без сети. Взамен нужно один раз скачать модель и подождать — на слабом телефоне минута речи разбирается заметно дольше, чем на сервере.\n\nЭтот переключатель и внешний сервис исключают друг друга: включение одного выключает другой."
                        + (hasPremium ? "\n\nУ вас есть Telegram Premium, поэтому расшифровка и так работает родными средствами — мгновенно и без скачивания модели. Переключатель выше нужен, если качество на устройстве вас устраивает больше: на некоторых голосах локальная модель разбирает речь точнее." : "")));

                row(check(ID_STT_ENABLED, IconBackgroundColors.PURPLE, R.drawable.msg_satellite,
                        "Расшифровывать через внешний сервис", org.telegram.messenger.PrimeTranscription.isEnabled()));
                if (org.telegram.messenger.PrimeTranscription.isEnabled()) {
                    String token = org.telegram.messenger.PrimeTranscription.getToken();
                    row(button(ID_STT_TOKEN, IconBackgroundColors.RED, R.drawable.msg_secret,
                            "Ключ сервиса", android.text.TextUtils.isEmpty(token) ? "не задан" : "задан"));
                    row(button(ID_STT_ENDPOINT, IconBackgroundColors.BLUE, R.drawable.msg_link,
                            "Адрес сервиса", org.telegram.messenger.PrimeTranscription.getEndpoint()));
                    row(button(ID_STT_MODEL, IconBackgroundColors.GRAY, R.drawable.msg_download_settings,
                            "Модель", org.telegram.messenger.PrimeTranscription.getModel()));
                    row(check(ID_STT_SMART_DNS, IconBackgroundColors.GREEN, R.drawable.msg_language,
                            "Обход блокировки по стране",
                            org.telegram.messenger.PrimeTranscription.isSmartDnsEnabled()));
                }
                endCard(items);
                items.add(UItem.asShadow("Telegram отдаёт расшифровку только по Premium. Эта настройка отправляет голосовое во внешний сервис и подставляет ответ на место родной расшифровки.\n\nПо умолчанию — Groq: бесплатный тариф без карты, около 2000 расшифровок в сутки, ключ берётся на console.groq.com. Подойдёт любой сервис с совместимым API (OpenAI, Cloudflare, свой сервер) — впишите его адрес и модель.\n\nПонимайте, на что соглашаетесь: голосовое уходит на сервер, который не принадлежит ни Telegram, ни нам. Поэтому выключено по умолчанию и включается руками.\n\n«Обход блокировки по стране» нужен, если сервис отвечает отказом всем адресам вашей страны. Тогда адрес сервиса ищется через сторонний резолвер (xbox-dns.ru), который отвечает адресом своего шлюза, и запрос идёт через него. Соединение остаётся зашифрованным от начала до конца — шлюз видит только поток байтов, — но в пути появляется ещё один посредник, и знать об этом стоит. Затрагивается ровно этот запрос: весь остальной трафик клиента идёт как шёл."));
            }
        }

        if (section == SECTION_TOOLS_BROWSER) {
            row(check(ID_ADBLOCK, IconBackgroundColors.RED, R.drawable.msg_block2,
                    "Блокировать рекламу и трекеры", org.telegram.messenger.browser.PrimeAdBlock.isEnabled()));
            endCard(items);
            items.add(UItem.asShadow("Режет запросы к рекламным и следящим доменам во встроенном браузере. Главная страница сайта не блокируется никогда — только её содержимое, поэтому ошибка в списке может стоить картинки, но не самого сайта. Заблокировано за сеанс: "
                    + org.telegram.messenger.browser.PrimeAdBlock.getBlockedCount() + "."));

            if (org.telegram.messenger.browser.PrimeAdBlock.isEnabled()) {
                items.add(UItem.asHeader("Списки блокировки"));
                for (int i = 0; i < org.telegram.messenger.browser.PrimeAdBlockLists.LIST_IDS.length; i++) {
                    row(check(ID_ADBLOCK_LIST_BASE + i, IconBackgroundColors.GRAY, R.drawable.msg_list,
                            org.telegram.messenger.browser.PrimeAdBlockLists.LIST_NAMES[i],
                            org.telegram.messenger.browser.PrimeAdBlockLists.LIST_DESCRIPTIONS[i],
                            org.telegram.messenger.browser.PrimeAdBlockLists.isListEnabled(i)));
                }
                row(button(ID_ADBLOCK_UPDATE, IconBackgroundColors.BLUE, R.drawable.msg_download,
                        "Обновить списки", adBlockListsStatus()));
                endCard(items);
                items.add(UItem.asShadow("Те же списки, на которые подписаны AdGuard и uBlock Origin. Из них берутся только правила вида «весь домен целиком» — наш блокировщик видит имя хоста и ничего больше, поэтому правила по адресу страницы и правила, прячущие пустые блоки, пропускаются, а не применяются наполовину.\n\nСписки скачиваются напрямую, мимо нашего туннеля: туннель возит протокол Telegram и только его. Если до серверов списков не достучаться — так и будет написано."));
            }

            items.add(UItem.asHeader("DNS"));
            row(check(ID_DNS_ENABLED, IconBackgroundColors.CYAN, R.drawable.msg_satellite,
                    "Свой DNS (DNS-over-HTTPS)", org.telegram.messenger.browser.PrimeDns.isEnabled()));
            if (org.telegram.messenger.browser.PrimeDns.isEnabled()) {
                row(primeDnsChips());
                row(check(ID_ADBLOCK_DNS, IconBackgroundColors.GREEN, R.drawable.msg_policy,
                        "Доверять вердикту DNS-сервера",
                        org.telegram.messenger.browser.PrimeAdBlock.isDnsBlockingEnabled()));
            }
            endCard(items);
            items.add(UItem.asShadow("Запросы имён идут в зашифрованном виде мимо DNS провайдера — это самый дешёвый способ блокировки, и он так обходится. По умолчанию стоит AdGuard DNS: он сам отвечает «никуда» на рекламные домены, поэтому служит ещё и списком блокировки, который не надо обновлять вручную. Можно указать свой адрес — только https."));
        }

        if (section == SECTION_MEDIA) {
            hubTile(SECTION_MEDIA_SEND, IconBackgroundColors.BLUE, R.drawable.msg_send,
                    "Отправка и сохранение", "Без сжатия");
            hubTile(SECTION_MEDIA_QUALITY, IconBackgroundColors.GREEN, R.drawable.msg_video,
                    "Качество и загрузка", "Видео, кэш");
            hubTile(SECTION_MEDIA_CAMERA, IconBackgroundColors.ORANGE, R.drawable.msg_camera,
                    "Камера", "Кружочки, Camera2");
            hubTile(SECTION_MEDIA_TRANSLATE, IconBackgroundColors.PURPLE, R.drawable.msg_translate,
                    "Перевод", "Чем переводить");
            hubTile(SECTION_MEDIA_MUSIC, IconBackgroundColors.CYAN, R.drawable.msg_filled_data_music,
                    "Музыка", "Текущий трек");
            flushHubTiles(items);
            items.add(UItem.asShadow(null));
        }

        if (section == SECTION_MEDIA_SEND) {
            row(tweak(ID_SEND_UNCOMPRESSED, IconBackgroundColors.BLUE, R.drawable.msg_filehq,
                    "Отправлять без сжатия", org.telegram.messenger.PrimeTweaks.SEND_UNCOMPRESSED));
            row(tweak(ID_SAVE_ROUND_VOICE, IconBackgroundColors.GREEN, R.drawable.msg_saved,
                    "Сохранять кружочки и голосовые", org.telegram.messenger.PrimeTweaks.SAVE_ROUND_AND_VOICE));
            endCard(items);
            items.add(UItem.asShadow("Отправка без сжатия переключает главную кнопку в режим «файлом» — тот же, что в меню вложений. На контакты, музыку и геопозицию это не влияет: для них «файлом» ничего не значит.\n\nСохранение кружочков и голосовых добавляет пункт в меню долгого нажатия: кружочек уходит в галерею, голосовое — в загрузки. Одноразовые сообщения не сохраняются: отправитель выбрал исчезающее сообщение, и обходить это мы не будем."));

            row(check(ID_BIGFILE, IconBackgroundColors.ORANGE, R.drawable.msg_sendfile,
                    "Отправка больших файлов",
                    org.telegram.messenger.PrimeBigFile.isSendingEnabled()));
            if (org.telegram.messenger.PrimeBigFile.isSendingEnabled()) {
                row(check(ID_BIGFILE_EXPERIMENTAL, IconBackgroundColors.RED, R.drawable.msg_limit_links,
                        "До 50 ГБ (эксперимент)",
                        org.telegram.messenger.PrimeBigFile.isExperimentalEnabled()));
            }
            endCard(items);
            items.add(UItem.asShadow("Файл больше лимита Telegram отправляется частями, а PrimeGram на другой стороне собирает его обратно — получатель видит один файл с обычным именем и прогрессом.\n\nПолучать такие файлы могут все и всегда, разрешение нужно только чтобы отправлять. Части уходят с паузами, поэтому восемь гигабайт — это надолго, и на мобильной сети лучше не начинать.\n\nУ кого нет PrimeGram, увидит несколько файлов с пометкой в имени: «часть 3 из 17». Собрать их можно вручную любым архиватором."));
            if (org.telegram.messenger.PrimeBigFile.isSendingEnabled()
                    && org.telegram.messenger.PrimeBigFile.isExperimentalEnabled()) {
                items.add(UItem.asShadow("Пятьдесят гигабайт — это больше сотни частей и часы отправки. Telegram может ограничить аккаунт за объём, а файловая система телефона может не принять такой файл на приёме. Включайте, если понимаете, зачем."));
            }
        }

        if (section == SECTION_MEDIA_QUALITY) {
            items.add(UItem.asHeader("Качество видео"));
            if (videoQualityCards() != null) {
                items.add(UItem.asCustom(ID_VIDEO_QUALITY_CARDS, videoQualityCards()));
            }
            row(check(ID_PRELOAD_VIDEO_MOBILE, IconBackgroundColors.ORANGE, R.drawable.msg_download,
                    "Догружать видео на мобильной сети",
                    org.telegram.messenger.DownloadController.getInstance(currentAccount).primeMobilePreloadVideo()));
            row(button(ID_AUTODOWNLOAD, IconBackgroundColors.BLUE, R.drawable.msg_download_settings,
                    "Автозагрузка медиа", null));
            row(button(ID_CACHE, IconBackgroundColors.GRAY, R.drawable.msg_clearcache,
                    "Кэш медиа", cacheSizeText()));
            endCard(items);
            items.add(info(5, "Качество и загрузка",
                    "Ограничение качества экономит трафик, а не только пиксели.",
                    "Качество видео ограничивает то, что скачивается, а не только то, что играет: скачивается ровно та дорожка, которую выбирает плеер. Если ни одна не помещается в лимит, берётся обычная — лимит не должен оставить видео непроигрываемым. Уже скачанное не перекачивается заново, даже если оно крупнее лимита. Настройка применяется к сообщениям, открытым после её изменения.\n\nВыключенная догрузка на мобильной сети переводит автозагрузку в режим «Свой» — иначе правка задела бы заодно Wi-Fi и роуминг, у которых с готовыми пресетами общий объект. Остальные значения при этом переносятся как были.\n\nКэш — только скачанное для просмотра. Файлы, которые вы сами сохранили в загрузки или галерею, кнопка не трогает."));

            items.add(UItem.asHeader("Ускорение загрузки"));
            items.add(UItem.asCustom(ID_DOWNLOAD_BOOST, downloadBoostSlider()));
            endCard(items);
        }

        if (section == SECTION_MEDIA_CAMERA) {
            row(tweak(ID_ROUND_VIDEO_REAR, IconBackgroundColors.ORANGE, R.drawable.msg_camera,
                    "Кружочки с основной камеры", org.telegram.messenger.PrimeTweaks.ROUND_VIDEO_REAR));
            endCard(items);
            items.add(UItem.asShadow("Обычно кружочки всегда начинаются с фронтальной камеры, и переключение стоит нажатия и заметного перезапуска картинки."));
        }

        if (section == SECTION_MEDIA_TRANSLATE) {
            if (translatorCards() != null) {
                items.add(UItem.asCustom(ID_TRANSLATOR_CARDS, translatorCards()));
            }
            items.add(info(3, "Перевод",
                    "Google и Yandex не требуют Premium, но теряют форматирование.",
                    "Перевод через Telegram идёт по тому же соединению, что и всё остальное, и подчиняется ограничениям аккаунта.\n\nGoogle и Yandex работают по обычной сети — это выручает, когда туннель тормозит, и не требует Premium. Сети у них разные, так что если один недоступен, стоит попробовать другой.\n\nВзамен они теряют форматирование: жирный шрифт, ссылки и упоминания в переведённом тексте пропадут. Поэтому по умолчанию стоит Telegram.\n\nСтатьи Instant View переводятся через Telegram в любом случае — там перевод возвращает не текст, а свёрстанную страницу."));
        }

        if (section == SECTION_MEDIA_MUSIC) {
            row(button(ID_MUSIC_SETTINGS, IconBackgroundColors.CYAN, R.drawable.msg_filled_data_music,
                    "Настройки вкладки «Музыка»",
                    org.telegram.messenger.music.MusicSettingsStore.isTabEnabled() ? "Включена" : "Выключена"));
            endCard(items);
            items.add(UItem.asShadow("Отправка текущего трека (Spotify, Яндекс Музыка, SoundCloud, VK, Last.fm, Telegram) карточкой, аудиофайлом или текстом. Вкладка появляется в панели эмодзи."));
        }

        if (section == SECTION_ADVANCED) {
            hubTile(SECTION_ADVANCED_UPDATES, IconBackgroundColors.GREEN, R.drawable.msg_download,
                    "Обновления", "Автообновление");
            hubTile(SECTION_ADVANCED_PERFORMANCE, IconBackgroundColors.ORANGE, R.drawable.msg_speed,
                    "Быстродействие", "Оптимизации");
            hubTile(SECTION_ADVANCED_DIAGNOSTICS, IconBackgroundColors.BLUE_DEEP, R.drawable.msg_stats,
                    "Диагностика", "Логи, трасса");
            // Hardware decoding needs AImageReader, which is only reliable from Android 8.
            if (org.telegram.ui.Components.AnimatedFileNative.isHardwareDecodingAvailable()) {
                hubTile(SECTION_ADVANCED_EXPERIMENTAL, IconBackgroundColors.RED, R.drawable.msg_maxvideo,
                        "Эксперименты", "Ускорение видео");
            }
            flushHubTiles(items);
            items.add(UItem.asShadow(null));
        }

        if (section == SECTION_ADVANCED_UPDATES) {
            row(check(ID_AUTO_UPDATES, IconBackgroundColors.GREEN, R.drawable.msg_download,
                    "Автоматически скачивать обновления",
                    preferences.getBoolean("primegram_auto_updates", true)));
            row(check(ID_UPDATE_NOTIFY, IconBackgroundColors.ORANGE, R.drawable.msg_notifications,
                    "Сообщать о новых версиях",
                    preferences.getBoolean(org.telegram.ui.Components.GithubUpdater.KEY_NOTIFY, true)));
            row(check(ID_BETA_CHANNEL, IconBackgroundColors.PURPLE, R.drawable.msg_premium_speed,
                    "Бета-канал",
                    preferences.getBoolean(org.telegram.ui.Components.GithubUpdater.KEY_BETA_CHANNEL, false)));
            row(button(ID_CHECK_UPDATES, IconBackgroundColors.BLUE, R.drawable.msg_retry,
                    "Проверить обновления", null));
            endCard(items);
            items.add(UItem.asShadow("PrimeGram может автоматически проверять релизы на GitHub и скачивать новые версии.\n\n"
                    + "Бета-канал — новые версии раньше остальных, но они могут быть менее стабильными. Без него приходят только обычные релизы."));
        }

        if (section == SECTION_ADVANCED_PERFORMANCE) {
            row(tweak(ID_OPTIMIZATIONS, IconBackgroundColors.ORANGE, R.drawable.msg_speed,
                    "Оптимизации PrimeGram", org.telegram.messenger.PrimeTweaks.OPTIMIZATIONS));
            endCard(items);
            items.add(info(7, "Оптимизации PrimeGram",
                    "Ускоряют работу ценой памяти и фоновых действий.",
                    "Сюда входят: подготовка вкладок «Профиль» и «Настройки» заранее, чтобы переход к ним был мгновенным; прогрев соединений туннеля при возврате в приложение, чтобы не ждать рукопожатие; увеличенный запас соединений для медиа, чтобы лента историй не открывалась по одной картинке.\n\nКаждая из них меняет память или фоновую работу на скорость. На большинстве устройств это выгодный обмен, но если приложение стало нестабильным или телефон греется — выключите и посмотрите, станет ли лучше. Это честнее, чем откатываться на старую сборку.\n\nК оптимизации батареи Android эта настройка отношения не имеет: та живёт в системных разрешениях и включается кнопкой в разделе «Соединение»."));
        }

        if (section == SECTION_ADVANCED_DIAGNOSTICS) {
            row(check(ID_LOGS_ENABLED, IconBackgroundColors.GRAY, R.drawable.msg_log,
                    "Подробные логи", org.telegram.messenger.BuildVars.LOGS_ENABLED));
            row(button(ID_STARTUP_TRACE, IconBackgroundColors.BLUE_DEEP, R.drawable.msg_stats,
                    "Трасса запуска", "диагностика"));
            row(button(ID_BATTERY_DIAG, IconBackgroundColors.GREEN, R.drawable.msg2_battery,
                    "Энергопотребление", "экспорт и отправка"));
            row(button(ID_PUSH_STATUS, IconBackgroundColors.ORANGE, R.drawable.msg_notifications,
                    "Состояние уведомлений", primePushSummary()));
            row(check(ID_UI_INSPECTOR, IconBackgroundColors.RED, R.drawable.msg_pin_code,
                    "Инспектор элементов UI", org.telegram.messenger.PrimeUiInspector.isEnabled()));
            row(check(ID_LOG_OVERLAY, IconBackgroundColors.GREEN, R.drawable.msg_log,
                    "Оверлей логов на экране", org.telegram.messenger.PrimeLogOverlayState.isEnabled()));
            row(check(ID_PERF_MONITOR, IconBackgroundColors.PURPLE, R.drawable.msg_speed,
                    "Мониторинг нагрузки", org.telegram.messenger.PrimePerfMonitor.isEnabled()));
            row(button(ID_PERF_MONITOR_LOG, IconBackgroundColors.PURPLE, R.drawable.msg_log,
                    "Лог нагрузки", "просмотр и копирование"));
            row(check(ID_PERF_SKIP_COUNT_REBIND, IconBackgroundColors.PURPLE, R.drawable.msg_speed,
                    "Эксперимент: без пересборки на реакции", org.telegram.messenger.PrimePerfMonitor.skipCountRebind));
            row(check(ID_LAYOUT_ISOLATION, IconBackgroundColors.PURPLE, R.drawable.msg_speed,
                    "Изоляция раскладки списков", org.telegram.ui.Components.PrimeLayoutIsolation.isEnabled()));
            row(check(ID_CRASH_LOG_ENABLED, IconBackgroundColors.RED, R.drawable.msg_warning,
                    "Запись крашей", org.telegram.messenger.PrimeCrashLog.isEnabled()));
            row(button(ID_CRASH_LOG, IconBackgroundColors.RED, R.drawable.msg_log,
                    "Лог крашей", "просмотр и копирование"));
            endCard(items);
            items.add(info(6, "Подробные логи",
                    "Нужны только когда мы просим трассировку запуска.",
                    "Telegram пишет в лог очень много, и каждая строка форматируется в том потоке, который её отправил, — включая главный. Постоянно включённые логи заметно замедляют работу и занимают место.\n\nВключайте, когда нужно снять трассировку запуска или разобраться с ошибкой, и выключайте после. Трассировка PrimeGram пишется в тот же лог, поэтому без этой настройки её не будет.\n\nСама трасса показывает, сколько миллисекунд занял каждый этап последнего холодного старта: загрузка нативных библиотек, открытие базы, появление списка чатов."));
            items.add(info(24, "Инспектор элементов UI",
                    "Обводит каждый View на экране зелёной рамкой с его именем.",
                    "Поверх всего интерфейса рисуется зелёная рамка вокруг каждого элемента (View), который сейчас реально лежит на экране, а рядом с рамкой — имя его класса и id, если он есть.\n\nНужно, когда на экране виден лишний фон/обводка/призрачный элемент, но непонятно, какой именно View его рисует — рамки и подписи позволяют ткнуть в нужное место и прочитать точное имя, вместо того чтобы гадать по скриншоту.\n\nРамок много и они мешают пользоваться приложением, поэтому включайте только на время диагностики конкретной проблемы и выключайте сразу после."));
            items.add(info(28, "Оверлей логов на экране",
                    "Живой logcat поверх интерфейса — без компьютера и ADB.",
                    "Пока включено, поверх всего интерфейса (на любом экране) висит зелёная плашка «Логи (N)» — это то же самое, что видно через «adb logcat» с компьютера, только прямо на телефоне.\n\nНажмите на плашку, чтобы развернуть панель с последними строками лога, кнопками «Очистить» и «Копировать» — скопированное можно сразу вставить в чат для разбора бага.\n\nПолезно, когда баг нужно разобрать, а компьютера под рукой нет. Как и «Инспектор элементов UI», включайте только на время диагностики — постоянно работающий сбор лога занимает фоновый поток и память."));
            items.add(info(26, "Скопировать элементы экрана",
                    "Синяя кнопка поверх интерфейса, пока инспектор включён.",
                    "Когда «Инспектор элементов UI» включён, поверх всего интерфейса (на любом экране, не только здесь, в настройках) появляется синяя кнопка «Скопировать элементы». Нажмите её прямо на том экране, где виден баг.\n\nОна копирует в буфер обмена ПОЛНЫЙ список: каждый View дерева (с отступом по вложенности) и каждую canvas-отрисовку вроде containerDrawable, у каждого — точные координаты на экране.\n\nВместо того чтобы описывать словами или присылать скриншот и гадать вместе, какой блок лишний, — вставьте этот список в чат целиком. По координатам и порядку в дереве видно ровно, какой элемент где рисуется и что перекрывает что."));
            items.add(info(25, "Мониторинг нагрузки",
                    "Раз в две секунды пишет в лог, что именно тормозит, а не просто что тормозит.",
                    "Пока включено, каждые две секунды в лог дописывается строка: экран, на котором это было, fps, доля джанк-кадров, средняя и худшая длительность кадра, и разбивка по фазам — сколько времени ушло на layout/measure, draw, анимацию, GPU и так далее, с пометкой какая фаза съедает больше всего.\n\nДля самого тяжёлого кадра в каждом окне отдельной строкой пишется стек главного потока в момент этого кадра — не догадка по цифрам, а реальная цепочка вызовов, которая тормозила.\n\nВключите, повторите то действие, которое дёргается, затем откройте «Лог нагрузки» и скопируйте — там будет видно и где это произошло, и какая фаза кадра виновата, и что конкретно выполнялось.\n\nРаботает через системный FrameMetrics API (Android 7+). На старых версиях включение ничего не делает."));
            items.add(info(27, "Запись крашей",
                    "Пишет реальный краш приложения, а не факт выхода из аккаунта или закрытия сессии.",
                    "Ловит только необработанные исключения, из-за которых процесс приложения падает - никак не связано с подробными логами и не пишется при обычном выходе из аккаунта или закрытии приложения.\n\nПри краше в лог попадает время, экран на котором это произошло, и полный стек исключения. Хранятся последние 10 крашей, старые вытесняются новыми.\n\nНа новых установках включено по умолчанию - чтобы баг у реального пользователя не потерялся молча. У всех, кто уже пользуется приложением на момент выхода этого обновления, настройка сохраняется выключенной, пока не включите сами."));
        }

        if (section == SECTION_ADVANCED_EXPERIMENTAL) {
            row(check(ID_HW_ACCEL, IconBackgroundColors.RED, R.drawable.msg_maxvideo,
                    "Аппаратное ускорение видео (MediaCodec)",
                    org.telegram.messenger.CrashSafeToggle.isEnabled("primegram_hw_accel")));
            row(button(ID_HW_BENCHMARK, IconBackgroundColors.PURPLE, R.drawable.msg_stats,
                    "Стресс-тест аппаратного ускорения", null));
            endCard(items);
            if (org.telegram.messenger.CrashSafeToggle.wasAutoDisabled("primegram_hw_accel")) {
                // A banner, not a footnote: it stays until read and dismissed. The footnote used to
                // be acknowledged as it was built - and the list is rebuilt on every switch, so it
                // vanished the moment anything on the screen changed.
                items.add(org.telegram.ui.Components.primeui.PrimeBannerRow.Factory.of(ID_HW_ACCEL_BANNER,
                        org.telegram.ui.Components.primeui.PrimeBannerRow.KIND_WARNING, R.drawable.msg_warning,
                        "Отключено автоматически: при последнем запуске с этой опцией приложение аварийно завершилось. Можно включить снова — если сбой повторится, на этом устройстве лучше оставить выключенным.",
                        "Понятно", v -> {
                            org.telegram.messenger.CrashSafeToggle.acknowledgeAutoDisabled("primegram_hw_accel");
                            listView.adapter.update(true);
                        }));
            } else {
                items.add(UItem.asShadow("Включает аппаратное декодирование видео/GIF/кружочков вместо программного. Может немного сэкономить батарею, но на некоторых устройствах декодер бывает нестабилен — приложение автоматически откатит настройку, если из-за неё случится сбой. Изменения применяются после перезапуска приложения.\n\nСтресс-тест декодирует одно и то же видео из кэша двумя путями подряд и показывает, сколько времени и процессора ушло на каждый. Работает независимо от настройки выше."));
            }
        }

        if (section == SECTION_PREMIUM) {
            items.add(UItem.asShadow((org.telegram.messenger.GreyZone.localPremiumEnabled()
                    ? "Сейчас включено: расширение функционала на этом устройстве — бесконечные реакции, эмодзи-статусы, значок в профиле и увеличенные лимиты ниже. "
                    : "Сейчас выключено — сервер по-прежнему не считает вас Premium-пользователем. ")
                    + "Включается в «Серой зоне»."));
            hubTile(SECTION_PREMIUM_CHATS, IconBackgroundColors.BLUE, R.drawable.msg_limit_folder,
                    "Чаты и папки", "Папки, закрепы");
            hubTile(SECTION_PREMIUM_MEDIA, IconBackgroundColors.ORANGE, R.drawable.msg_fave,
                    "Медиа и стикеры", "GIF, стикеры");
            hubTile(SECTION_PREMIUM_PROFILE, IconBackgroundColors.GREEN, R.drawable.msg_limit_links,
                    "Профиль и текст", "Ссылки, био");
            flushHubTiles(items);
            items.add(UItem.asShadow(null));
        }

        if (section == SECTION_PREMIUM_CHATS) {
            row(button(ID_LIMIT_FOLDERS, IconBackgroundColors.BLUE, R.drawable.msg_limit_folder,
                    "Максимальное количество папок", String.valueOf(messagesController.config.dialogFiltersLimitPremium.get())));
            row(button(ID_LIMIT_PINNED_FOLDER, IconBackgroundColors.CYAN, R.drawable.msg_limit_pin,
                    "Закрепленные чаты в папке", String.valueOf(messagesController.config.dialogFiltersPinnedLimitPremium.get())));
            row(button(ID_LIMIT_PINNED_SAVED, IconBackgroundColors.ORANGE, R.drawable.msg_saved,
                    "Закрепленные чаты в Избранном", String.valueOf(messagesController.config.savedDialogsPinnedLimitPremium.get())));
            row(button(ID_LIMIT_CHATS_IN_FOLDER, IconBackgroundColors.GREEN, R.drawable.msg_limit_chats,
                    "Максимально чатов в папке", String.valueOf(messagesController.config.dialogFiltersChatsLimitPremium.get())));
            row(button(ID_LIMIT_CHANNELS, IconBackgroundColors.PURPLE, R.drawable.msg_limit_groups,
                    "Лимит каналов и супергрупп", String.valueOf(messagesController.config.channelsLimitPremium.get())));
            endCard(items);
            items.add(UItem.asShadow("Увеличенные лимиты для структуры ваших переписок и папок."));
        }

        if (section == SECTION_PREMIUM_MEDIA) {
            row(button(ID_LIMIT_GIFS, IconBackgroundColors.BLUE, R.drawable.msg_gif,
                    "Лимит сохраненных GIF", String.valueOf(messagesController.config.savedGifsLimitPremium.get())));
            row(button(ID_LIMIT_STICKERS, IconBackgroundColors.ORANGE, R.drawable.msg_fave,
                    "Лимит избранных стикеров", String.valueOf(messagesController.config.stickersFavedLimitPremium.get())));
            row(button(ID_LIMIT_RECENT_STICKERS, IconBackgroundColors.CYAN, R.drawable.msg_recent,
                    "Лимит недавних стикеров", String.valueOf(messagesController.maxRecentStickersCount)));
            endCard(items);
            items.add(UItem.asShadow("Лимиты на количество гифок в панели отправки, избранных и недавних стикеров. Недавние стикеры обрезает сам клиент, поэтому это ограничение снимается полностью и без участия сервера."));
        }

        if (section == SECTION_PREMIUM_PROFILE) {
            row(button(ID_LIMIT_PUBLIC_LINKS, IconBackgroundColors.GREEN, R.drawable.msg_limit_links,
                    "Лимит публичных ссылок", String.valueOf(messagesController.config.publicLinksLimitPremium.get())));
            row(button(ID_LIMIT_CAPTION, IconBackgroundColors.BLUE_DEEP, R.drawable.msg_photo_text2,
                    "Лимит символов в описании медиа", String.valueOf(messagesController.config.captionLengthLimitPremium.get())));
            row(button(ID_LIMIT_ABOUT, IconBackgroundColors.GRAY, R.drawable.msg_addbio,
                    "Лимит символов в разделе «О себе»", String.valueOf(messagesController.config.aboutLengthLimitPremium.get())));
            endCard(items);
            items.add(UItem.asShadow("Символьные ограничения для описания медиафайлов и био вашего аккаунта."));
        }

        if (section == SECTION_ABOUT) {
            // What is actually missing, up front and with the way to fix it - not as a grey value at
            // the end of a row that reads like any other.
            if (!androidx.core.app.NotificationManagerCompat.from(ApplicationLoader.applicationContext).areNotificationsEnabled()) {
                items.add(org.telegram.ui.Components.primeui.PrimeBannerRow.Factory.of(ID_NOTIFICATIONS_BANNER,
                        org.telegram.ui.Components.primeui.PrimeBannerRow.KIND_WARNING, R.drawable.msg_notifications,
                        "Уведомления выключены — новые сообщения не будут показываться, пока приложение закрыто.",
                        "Выдать разрешения", v -> primeClickById(ID_GRANT_PERMISSIONS)));
            }
            if ("Не разрешено".equals(primeLockScreenCallsStatus())) {
                items.add(org.telegram.ui.Components.primeui.PrimeBannerRow.Factory.of(ID_CALLS_BANNER,
                        org.telegram.ui.Components.primeui.PrimeBannerRow.KIND_WARNING, R.drawable.msg_calls,
                        "На заблокированном телефоне входящий звонок придёт только уведомлением, без экрана вызова.",
                        "Разрешить", v -> primeClickById(ID_LOCKSCREEN_CALLS)));
            }
            row(button(ID_GRANT_PERMISSIONS, IconBackgroundColors.BLUE, R.drawable.msg_permissions,
                    "Выдать системные разрешения", "Контакты, звонки, память, уведомления", null));
            row(button(ID_LOCKSCREEN_CALLS, IconBackgroundColors.GREEN, R.drawable.msg_calls,
                    "Звонки на заблокированном экране", primeLockScreenCallsStatus()));
            endCard(items);
            items.add(UItem.asShadow("PrimeGram не спрашивает разрешения сам: у оригинала они вываливаются на список чатов друг поверх друга и поверх системных окон, и их закрывают не читая. Здесь их выдаёте вы, когда сами этого захотели.\n\nБез второго пункта входящий звонок не покажет экран вызова, пока телефон заблокирован — придёт только уведомление."));

            row(button(ID_SUPPORT_PROJECT, IconBackgroundColors.PURPLE, R.drawable.msg_gift_premium,
                    "Поддержать проект", "USDT TON через @wallet", null));
            endCard(items);
            items.add(org.telegram.ui.Components.primeui.PrimeChannelRow.Factory.of(ID_AUTHOR_CHANNEL,
                    "Канал PrimeGram", "Новости, свежие сборки и ответы",
                    v -> primeClickById(ID_AUTHOR_CHANNEL)));
            items.add(UItem.asShadow("Спасибо за вашу поддержку! Это помогает развивать PrimeGram."));
        }
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (view instanceof org.telegram.ui.Components.primeui.PrimeCardRow) {
            // Tiles, segments, chips, banners: the row knows which of its parts was tapped.
            ((org.telegram.ui.Components.primeui.PrimeCardRow) view).clickAt(x, y, false);
            return;
        }
        if (item.id >= ID_SECTION_BASE) {
            presentFragment(new PrimeGramSettingsActivity(item.id - ID_SECTION_BASE));
            return;
        }
        if (item.id >= ID_ADBLOCK_LIST_BASE
                && item.id < ID_ADBLOCK_LIST_BASE + org.telegram.messenger.browser.PrimeAdBlockLists.LIST_IDS.length) {
            int index = item.id - ID_ADBLOCK_LIST_BASE;
            boolean nowEnabled = !org.telegram.messenger.browser.PrimeAdBlockLists.isListEnabled(index);
            org.telegram.messenger.browser.PrimeAdBlockLists.setListEnabled(index, nowEnabled);
            listView.adapter.update(true);
            if (nowEnabled) {
                // a list nobody downloaded blocks nothing, and that reads as a broken switch
                updateAdBlockLists();
            }
            return;
        }
        MessagesController messagesController = MessagesController.getInstance(currentAccount);
        String tweakKey = primeTweakKeyFor(item.id);
        if (tweakKey != null) {
            org.telegram.messenger.PrimeTweaks.set(tweakKey, !org.telegram.messenger.PrimeTweaks.get(tweakKey));
            // Every tweak, not a chosen few: the preview is a picture of the app, and a switch
            // that changes nothing in it simply redraws the same picture.
            updateLivePreview();
            if (item.id == ID_FORCE_SNOW) {
                // The holiday check only re-runs once a minute; without this the toggle looks
                // like it did nothing until the user waits it out.
                org.telegram.ui.ActionBar.Theme.primeInvalidateHoliday();
            }
            if (item.id == ID_SENDER_MINI_AVATARS) {
                // Previews are built once per bind and cached, so nothing changes until the
                // list is told to rebuild them.
                org.telegram.messenger.NotificationCenter.getGlobalInstance()
                        .postNotificationName(org.telegram.messenger.NotificationCenter.dialogsNeedReload, true);
            }
            if (item.id == ID_HIDE_ARCHIVE_FOLDER) {
                // Mutually exclusive with "archive opens by pull": that feature relies on the
                // archive folder staying the first row so it has something to pull, which this
                // one removes outright - together they left an empty placeholder row, or hid a
                // real chat, standing in for whichever the archive row wasn't found where expected.
                if (org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.HIDE_ARCHIVE_FOLDER)
                        && org.telegram.messenger.SharedConfig.archiveHidden) {
                    org.telegram.messenger.SharedConfig.toggleArchiveHidden();
                }
                org.telegram.messenger.NotificationCenter.getGlobalInstance()
                        .postNotificationName(org.telegram.messenger.NotificationCenter.dialogsNeedReload, true);
            }
            if (item.id == ID_HIDE_CONTACTS_SUGGEST) {
                org.telegram.messenger.NotificationCenter.getGlobalInstance()
                        .postNotificationName(org.telegram.messenger.NotificationCenter.dialogsNeedReload, true);
            }
            if (item.id == ID_HIDE_ALL_CHATS) {
                // the tab strip is only rebuilt when the folder set changes, so say it did
                for (int a = 0; a < org.telegram.messenger.UserConfig.MAX_ACCOUNT_COUNT; a++) {
                    if (org.telegram.messenger.UserConfig.getInstance(a).isClientActivated()) {
                        org.telegram.messenger.NotificationCenter.getInstance(a)
                                .postNotificationName(org.telegram.messenger.NotificationCenter.dialogFiltersUpdated);
                    }
                }
            }
            listView.adapter.update(true);
        } else if (item.id == ID_STICKER_DYNAMIC_ORDER) {
            // Telegram's own "dynamic pack order" (Settings > Stickers), surfaced here: people
            // asking for this look for it among the chat settings, not three screens deep.
            SharedConfig.toggleUpdateStickersOrderOnSend();
            listView.adapter.update(true);
        } else if (item.id == ID_STICKER_SIZE) {
            showStickerSizePicker();
        } else if (item.id == ID_CACHE) {
            showCacheDialog();
        } else if (item.id == ID_PRELOAD_VIDEO_MOBILE) {
            togglePreloadVideoOnMobile();
        } else if (item.id == ID_AUTODOWNLOAD) {
            // Straight to the stock screen rather than a copy of it here: the presets are one
            // stored value, and two screens writing it would eventually disagree.
            presentFragment(new org.telegram.ui.DataSettingsActivity());
        } else if (item.id == ID_WHISPER_PREFER) {
            org.telegram.messenger.PrimeWhisper.setPreferOverPremium(
                    !org.telegram.messenger.PrimeWhisper.preferOverPremium());
            listView.adapter.update(true);
        } else if (item.id == ID_WHISPER_ENABLED) {
            final boolean enabled = !org.telegram.messenger.PrimeWhisper.isEnabled();
            org.telegram.messenger.PrimeWhisper.setEnabled(enabled);
            if (!enabled) {
                // The loaded model is tens of megabytes of resident memory; switching the feature
                // off has to actually give it back.
                org.telegram.messenger.PrimeWhisper.release();
            } else if (org.telegram.messenger.PrimeTranscription.isEnabled()) {
                // Two transcribers at once is a state with no useful meaning: only one of them
                // can answer, so the other is a switch that is on and does nothing.
                org.telegram.messenger.PrimeTranscription.setEnabled(false);
                org.telegram.ui.Components.BulletinFactory.of(this)
                        .createSimpleBulletin(R.raw.info, "Внешний сервис выключен",
                                "Расшифровка работает в одном месте: на устройстве или на сервере").show();
            }
            listView.adapter.update(true);
        } else if (item.id == ID_WHISPER_MODEL) {
            showWhisperModelPicker();
        } else if (item.id == ID_WHISPER_DOWNLOAD) {
            toggleWhisperModel();
        } else if (item.id == ID_DOUBLE_TAP_REACTION) {
            presentFragment(new org.telegram.ui.ReactionsDoubleTapManageActivity());
        } else if (item.id == ID_UI_INSPECTOR) {
            org.telegram.messenger.PrimeUiInspector.setEnabled(!org.telegram.messenger.PrimeUiInspector.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_LOG_OVERLAY) {
            org.telegram.messenger.PrimeLogOverlayState.setEnabled(!org.telegram.messenger.PrimeLogOverlayState.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_PERF_MONITOR) {
            org.telegram.messenger.PrimePerfMonitor.setEnabled(!org.telegram.messenger.PrimePerfMonitor.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_PERF_MONITOR_LOG) {
            showPerfMonitorLog();
        } else if (item.id == ID_LAYOUT_ISOLATION) {
            org.telegram.ui.Components.PrimeLayoutIsolation.setEnabled(!org.telegram.ui.Components.PrimeLayoutIsolation.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_PERF_SKIP_COUNT_REBIND) {
            org.telegram.messenger.PrimePerfMonitor.setSkipCountRebind(!org.telegram.messenger.PrimePerfMonitor.skipCountRebind);
            listView.adapter.update(true);
        } else if (item.id == ID_CRASH_LOG_ENABLED) {
            org.telegram.messenger.PrimeCrashLog.setEnabled(!org.telegram.messenger.PrimeCrashLog.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_CRASH_LOG) {
            showCrashLog();
        } else if (item.id == ID_LOGS_ENABLED) {
            // The same preference the debug menu writes, so the two can never disagree.
            org.telegram.messenger.ApplicationLoader.applicationContext
                    .getSharedPreferences("systemConfig", android.content.Context.MODE_PRIVATE)
                    .edit()
                    .putBoolean("logsEnabled", org.telegram.messenger.BuildVars.LOGS_ENABLED = !org.telegram.messenger.BuildVars.LOGS_ENABLED)
                    .commit();
            listView.adapter.update(true);
        } else if (item.id == ID_ADBLOCK_UPDATE) {
            updateAdBlockLists();
        } else if (item.id == ID_HW_BENCHMARK) {
            runHwBenchmark();
        } else if (item.id == ID_ARCHIVE_ON_PULL) {
            // Upstream already has this state - it is what the "swipe the archive row up"
            // gesture toggles. We only surface it as a setting.
            org.telegram.messenger.SharedConfig.toggleArchiveHidden();
            // Mutually exclusive with "Убрать строку «Архив»" - see the note over there.
            if (org.telegram.messenger.SharedConfig.archiveHidden
                    && org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.HIDE_ARCHIVE_FOLDER)) {
                org.telegram.messenger.PrimeTweaks.set(org.telegram.messenger.PrimeTweaks.HIDE_ARCHIVE_FOLDER, false);
            }
            org.telegram.messenger.NotificationCenter.getGlobalInstance()
                    .postNotificationName(org.telegram.messenger.NotificationCenter.dialogsNeedReload, true);
            listView.adapter.update(true);
        } else if (item.id == ID_RELATIVE_LAST_SEEN || item.id == ID_NO_NUMBER_ROUNDING || item.id == ID_TIME_WITH_SECONDS) {
            String key = item.id == ID_RELATIVE_LAST_SEEN ? org.telegram.messenger.PrimeTweaks.RELATIVE_LAST_SEEN
                    : item.id == ID_NO_NUMBER_ROUNDING ? org.telegram.messenger.PrimeTweaks.DISABLE_NUMBER_ROUNDING
                    : org.telegram.messenger.PrimeTweaks.TIME_WITH_SECONDS;
            org.telegram.messenger.PrimeTweaks.set(key, !org.telegram.messenger.PrimeTweaks.get(key));
            if (item.id == ID_TIME_WITH_SECONDS) {
                // The time formatters are built once and cached; they have to be thrown away
                // or the new pattern only appears after a restart.
                LocaleController.getInstance().recreateFormatters();
            }
            listView.adapter.update(true);
        } else if (item.id == ID_STT_ENABLED) {
            final boolean enabled = !org.telegram.messenger.PrimeTranscription.isEnabled();
            org.telegram.messenger.PrimeTranscription.setEnabled(enabled);
            if (enabled && org.telegram.messenger.PrimeWhisper.isEnabled()) {
                org.telegram.messenger.PrimeWhisper.setEnabled(false);
                org.telegram.messenger.PrimeWhisper.release();
                org.telegram.ui.Components.BulletinFactory.of(this)
                        .createSimpleBulletin(R.raw.info, "Расшифровка на устройстве выключена",
                                "Расшифровка работает в одном месте: на устройстве или на сервере").show();
            }
            listView.adapter.update(true);
        } else if (item.id == ID_STT_SMART_DNS) {
            org.telegram.messenger.PrimeTranscription.setSmartDnsEnabled(
                    !org.telegram.messenger.PrimeTranscription.isSmartDnsEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_STT_TOKEN) {
            showTextInputDialog("Ключ сервиса",
                    "Ключ доступа к сервису расшифровки. Для Groq — бесплатно и без карты на console.groq.com.",
                    org.telegram.messenger.PrimeTranscription.getToken(), "gsk_…",
                    value -> org.telegram.messenger.PrimeTranscription.setToken(value));
        } else if (item.id == ID_STT_ENDPOINT) {
            showTextInputDialog("Адрес сервиса",
                    "Полный URL метода расшифровки, совместимого с OpenAI. Пустое поле вернёт адрес Groq.",
                    org.telegram.messenger.PrimeTranscription.getEndpoint(),
                    org.telegram.messenger.PrimeTranscription.DEFAULT_ENDPOINT,
                    value -> org.telegram.messenger.PrimeTranscription.setEndpoint(value));
        } else if (item.id == ID_STT_MODEL) {
            showTextInputDialog("Модель",
                    "Имя модели распознавания у выбранного сервиса. Пустое поле вернёт модель по умолчанию.",
                    org.telegram.messenger.PrimeTranscription.getModel(),
                    org.telegram.messenger.PrimeTranscription.DEFAULT_MODEL,
                    value -> org.telegram.messenger.PrimeTranscription.setModel(value));
        } else if (item.id == ID_ONLINE_DOTS) {
            SharedPreferences prefs = MessagesController.getGlobalMainSettings();
            boolean on = prefs.getBoolean(org.telegram.ui.Cells.PrimeMessageMarks.ONLINE_DOTS_KEY, true);
            prefs.edit().putBoolean(org.telegram.ui.Cells.PrimeMessageMarks.ONLINE_DOTS_KEY, !on).apply();
            org.telegram.ui.Cells.PrimeMessageMarks.invalidateOnlineDots();
            listView.adapter.update(true);
        } else if (item.id == ID_ADBLOCK) {
            org.telegram.messenger.browser.PrimeAdBlock.setEnabled(!org.telegram.messenger.browser.PrimeAdBlock.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_ADBLOCK_DNS) {
            org.telegram.messenger.browser.PrimeAdBlock.setDnsBlockingEnabled(!org.telegram.messenger.browser.PrimeAdBlock.isDnsBlockingEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_DNS_ENABLED) {
            org.telegram.messenger.browser.PrimeDns.setEnabled(!org.telegram.messenger.browser.PrimeDns.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_WHATS_NEW) {
            org.telegram.ui.Components.PrimeWhatsNewSheet.show(this);
        } else if (item.id == ID_PLUGINS) {
            presentFragment(new PrimePluginsActivity());
        } else if (item.id == ID_BLOCKS) {
            org.telegram.ui.Components.BulletinFactory.of(this).createEmojiBulletin("😢", "Функция ещё в разработке").show();
        } else if (item.id == ID_TGWS_SETTINGS) {
            presentFragment(new PrimeTgWsActivity());
        } else if (item.id == ID_ICON_PACKS) {
            presentFragment(new PrimeIconPacksActivity());
        } else if (item.id == ID_TOOLBAR_BUTTONS) {
            showToolbarButtonsSheet();
        } else if (item.id == ID_GUIDE) {
            primeStartGuide();
        } else if (item.id == ID_BIGFILE) {
            final boolean enabled = !org.telegram.messenger.PrimeBigFile.isSendingEnabled();
            org.telegram.messenger.PrimeBigFile.setSendingEnabled(enabled);
            if (!enabled) {
                // Turning the feature off takes the experiment with it; leaving a 50 GB switch
                // set behind a disabled feature is a trap for the next time it is turned on.
                org.telegram.messenger.PrimeBigFile.setExperimentalEnabled(false);
            }
            listView.adapter.update(true);
        } else if (item.id == ID_BIGFILE_EXPERIMENTAL) {
            org.telegram.messenger.PrimeBigFile.setExperimentalEnabled(
                    !org.telegram.messenger.PrimeBigFile.isExperimentalEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_LIMIT_RECENT_STICKERS) {
            showRecentStickersPicker(messagesController);
        } else if (item.id == ID_SIDEBAR_ENABLED) {
            SharedPreferences preferences = MessagesController.getGlobalMainSettings();
            boolean enabled = preferences.getBoolean("primegram_sidebar_enabled", false);
            preferences.edit().putBoolean("primegram_sidebar_enabled", !enabled).apply();
            
            if (LaunchActivity.instance != null) {
                LaunchActivity.instance.updateSidebarVisibility();
            }
            listView.adapter.update(true);
        } else if (item.id == ID_NON_ISLAND_UI) {
            org.telegram.messenger.NonIslandHelper.setEnabled(!org.telegram.messenger.NonIslandHelper.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_NAVIGATION_DRAWER) {
            boolean enablingDrawer = !org.telegram.messenger.DrawerHelper.isEnabled();
            org.telegram.messenger.DrawerHelper.setEnabled(enablingDrawer);
            if (!enablingDrawer) {
                // Turning the drawer off is the user asking for the standard bottom-tabs view
                // back. "Скрыть вкладки снизу" is a separate flag that doesn't get cleared just
                // because the drawer (which OR's into the same isHidden() check) is gone - left
                // alone, it would keep the tab bar hidden with no drawer to reach it through
                // either, which is exactly the stuck state this is meant to prevent.
                org.telegram.messenger.MainTabsHelper.setHidden(false);
            }
            // Whichever way this switches, the PrimeGram side panel is the only way back to
            // settings/profile from the chat list (the classic drawer's own hamburger covers it
            // too, but the panel is what people are used to reaching for) - so every navigation
            // mode switch turns it back on rather than risk leaving someone stranded with it off.
            MessagesController.getGlobalMainSettings().edit().putBoolean("primegram_sidebar_enabled", true).apply();
            if (LaunchActivity.instance != null) {
                LaunchActivity.instance.updateSidebarVisibility();
            }
            listView.adapter.update(true);
            if (getParentActivity() != null) {
                // Half-switched navigation mode (hamburger drawn but no drawer wired, or vice
                // versa) leaves the user with no way back into settings until the process
                // actually restarts - "later" is not a safe default here.
                new AlertDialog.Builder(getParentActivity())
                    .setTitle("Требуется перезапуск")
                    .setMessage("Смена типа навигации применится после перезапуска приложения.")
                    .setPositiveButton("Перезапустить сейчас", (dialog, which) -> restartApp())
                    .setNegativeButton("Позже", null)
                    .show();
            }
        } else if (item.id == ID_MAIN_TABS_COMPACT) {
            org.telegram.messenger.MainTabsHelper.setCompact(!org.telegram.messenger.MainTabsHelper.isCompact());
            listView.adapter.update(true);
            if (getParentActivity() != null) {
                new AlertDialog.Builder(getParentActivity())
                    .setTitle("Требуется перезапуск")
                    .setMessage("Компактные вкладки применятся после перезапуска приложения.")
                    .setPositiveButton("Перезапустить сейчас", (dialog, which) -> restartApp())
                    .setNegativeButton("Позже", null)
                    .show();
            }
        } else if (item.id == ID_MAIN_TABS_HIDE) {
            org.telegram.messenger.MainTabsHelper.setHidden(!org.telegram.messenger.MainTabsHelper.isHidden());
            MessagesController.getGlobalMainSettings().edit().putBoolean("primegram_sidebar_enabled", true).apply();
            if (LaunchActivity.instance != null) {
                LaunchActivity.instance.updateSidebarVisibility();
            }
            listView.adapter.update(true);
            if (getParentActivity() != null) {
                new AlertDialog.Builder(getParentActivity())
                    .setTitle("Требуется перезапуск")
                    .setMessage("Скрытие вкладок применится после перезапуска приложения.")
                    .setPositiveButton("Перезапустить сейчас", (dialog, which) -> restartApp())
                    .setNegativeButton("Позже", null)
                    .show();
            }
        } else if (item.id == ID_SIDEBAR_ZONE) {
            showSidebarZoneSheet();
        } else if (item.id == ID_VLESS_CUSTOM_KEY) {
            presentFragment(new PrimeVpnServersActivity());
        } else if (item.id == ID_FREE_KEY) {
            presentFragment(new PrimeVpnServersActivity(true));
        } else if (item.id == ID_VLESS_TOGGLE) {
            toggleVlessServer();
        } else if (item.id == ID_TGWS_PROXY) {
            SharedPreferences preferences = MessagesController.getGlobalMainSettings();
            // Follows the switch, not the service's current state: those disagree whenever the
            // service has been restarted from elsewhere, and then this did the opposite of what
            // the user had just asked for.
            boolean enabled = !preferences.getBoolean("primegram_tgws_enabled", true);
            preferences.edit().putBoolean("primegram_tgws_enabled", enabled).apply();

            if (enabled) {
                org.telegram.messenger.TgWsProxyService.startService(getParentActivity());
            } else {
                org.telegram.messenger.TgWsProxyService.stopService(getParentActivity());
            }
            listView.adapter.update(true);
        } else if (item.id == ID_TGWS_BACKGROUND) {
            org.telegram.messenger.PrimeBackgroundProxy.setBackgroundWorkDisabled(
                    !org.telegram.messenger.PrimeBackgroundProxy.isBackgroundWorkDisabled());
            listView.adapter.update(true);
        } else if (item.id == ID_TGWS_NOTIFICATION) {
            org.telegram.messenger.TgWsProxyService.setNotificationEnabled(
                    !org.telegram.messenger.TgWsProxyService.isNotificationEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_VPN_GUARD) {
            final boolean enabled = !org.telegram.messenger.PrimeVpnGuard.isEnabled();
            org.telegram.messenger.PrimeVpnGuard.setEnabled(enabled);
            listView.adapter.update(true);
        } else if (item.id == ID_VPN_GUARD_WHITELIST) {
            showVpnWhitelistPicker();
        } else if (item.id == ID_NARROW_NETWORK) {
            org.telegram.messenger.PrimeTweaks.set(
                    org.telegram.messenger.PrimeTweaks.NARROW_NETWORK_MODE,
                    !org.telegram.messenger.PrimeTweaks.narrowNetworkMode());
            listView.adapter.update(true);
        } else if (item.id == ID_AUTO_UPDATES) {
            SharedPreferences preferences = MessagesController.getGlobalMainSettings();
            boolean enabled = preferences.getBoolean("primegram_auto_updates", true);
            preferences.edit().putBoolean("primegram_auto_updates", !enabled).apply();
            listView.adapter.update(true);
        } else if (item.id == ID_HW_ACCEL) {
            boolean newValue = !org.telegram.messenger.CrashSafeToggle.isEnabled("primegram_hw_accel");
            org.telegram.messenger.CrashSafeToggle.setEnabled("primegram_hw_accel", newValue);
            listView.adapter.update(true);
            if (getParentActivity() != null) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
                builder.setTitle("Требуется перезапуск");
                builder.setMessage("Изменение вступит в силу после перезапуска PrimeGram.");
                builder.setPositiveButton("Перезапустить сейчас", (dialog, which) -> restartApp());
                builder.setNegativeButton("Позже", null);
                showDialog(builder.create());
            }
        } else if (item.id == ID_FEED_EXCLUDE_MUTED) {
            SharedPreferences preferences = MessagesController.getGlobalMainSettings();
            boolean enabled = preferences.getBoolean("primegram_feed_exclude_muted", false);
            preferences.edit().putBoolean("primegram_feed_exclude_muted", !enabled).apply();
            listView.adapter.update(true);
        } else if (item.id == ID_FEED_EXCLUDE_ARCHIVED) {
            SharedPreferences preferences = MessagesController.getGlobalMainSettings();
            boolean enabled = preferences.getBoolean("primegram_feed_exclude_archived", false);
            preferences.edit().putBoolean("primegram_feed_exclude_archived", !enabled).apply();
            listView.adapter.update(true);
        } else if (item.id == ID_UPDATE_NOTIFY || item.id == ID_BETA_CHANNEL) {
            final String key = item.id == ID_UPDATE_NOTIFY
                    ? org.telegram.ui.Components.GithubUpdater.KEY_NOTIFY
                    : org.telegram.ui.Components.GithubUpdater.KEY_BETA_CHANNEL;
            SharedPreferences preferences = MessagesController.getGlobalMainSettings();
            final boolean enabled = preferences.getBoolean(key, item.id == ID_UPDATE_NOTIFY);
            preferences.edit().putBoolean(key, !enabled).apply();
            listView.adapter.update(true);
        } else if (item.id == ID_CHECK_UPDATES) {
            org.telegram.messenger.PrimeUpdater.checkUpdate(getContext(), true);
        } else if (item.id == ID_LIMIT_FOLDERS) {
            showNumberInputDialog(item.id, "Количество папок", "Укажите максимальное число папок с чатами:", messagesController.config.dialogFiltersLimitPremium.get(), 20, 1, 100);
        } else if (item.id == ID_LIMIT_PINNED_FOLDER) {
            showNumberInputDialog(item.id, "Закрепы в папке", "Укажите максимальное количество закрепленных чатов внутри одной папки:", messagesController.config.dialogFiltersPinnedLimitPremium.get(), 10, 1, 100);
        } else if (item.id == ID_LIMIT_PINNED_SAVED) {
            showNumberInputDialog(item.id, "Закрепы в Избранном", "Укажите максимальное количество закрепов внутри Избранного:", messagesController.config.savedDialogsPinnedLimitPremium.get(), 6, 1, 100);
        } else if (item.id == ID_LIMIT_CHATS_IN_FOLDER) {
            showNumberInputDialog(item.id, "Чатов в папке", "Укажите максимальное число чатов в одной папке:", messagesController.config.dialogFiltersChatsLimitPremium.get(), 200, 1, 1000);
        } else if (item.id == ID_LIMIT_CHANNELS) {
            showNumberInputDialog(item.id, "Лимит каналов", "Укажите максимальное число каналов и супергрупп, в которых вы можете состоять:", messagesController.config.channelsLimitPremium.get(), 1000, 10, 10000);
        } else if (item.id == ID_LIMIT_GIFS) {
            showNumberInputDialog(item.id, "Сохраненные GIF", "Укажите максимальный лимит сохраненных гифок:", messagesController.config.savedGifsLimitPremium.get(), 400, 10, 5000);
        } else if (item.id == ID_LIMIT_STICKERS) {
            showNumberInputDialog(item.id, "Избранные стикеры", "Укажите максимальный лимит избранных стикеров:", messagesController.config.stickersFavedLimitPremium.get(), 200, 5, 2000);
        } else if (item.id == ID_LIMIT_PUBLIC_LINKS) {
            showNumberInputDialog(item.id, "Публичные ссылки", "Укажите максимальный лимит публичных ссылок / юзернеймов:", messagesController.config.publicLinksLimitPremium.get(), 20, 1, 200);
        } else if (item.id == ID_LIMIT_CAPTION) {
            showNumberInputDialog(item.id, "Символов в описании", "Укажите лимит символов в описании к медиа:", messagesController.config.captionLengthLimitPremium.get(), 4096, 100, 50000);
        } else if (item.id == ID_LIMIT_ABOUT) {
            showNumberInputDialog(item.id, "Символов в «О себе»", "Укажите лимит символов в описании профиля «О себе»:", messagesController.config.aboutLengthLimitPremium.get(), 140, 20, 2000);
        } else if (item.id == ID_SUPPORT_PROJECT) {
            try {
                org.telegram.messenger.browser.Browser.openUrl(getContext(), "http://t.me/send?start=IVqCWWqPk6AA");
            } catch (Exception e) {
                org.telegram.messenger.FileLog.e(e);
            }
        } else if (item.id == ID_AUTHOR_CHANNEL) {
            try {
                org.telegram.messenger.browser.Browser.openUrl(getContext(), "https://t.me/o00000000i");
            } catch (Exception e) {
                org.telegram.messenger.FileLog.e(e);
            }
        } else if (item.id == ID_GRANT_PERMISSIONS) {
            if (getParentActivity() != null && android.os.Build.VERSION.SDK_INT >= 23) {
                ArrayList<String> perms = new ArrayList<>();
                perms.add(android.Manifest.permission.READ_CONTACTS);
                perms.add(android.Manifest.permission.WRITE_CONTACTS);
                if (android.os.Build.VERSION.SDK_INT >= 33) {
                    perms.add(android.Manifest.permission.READ_MEDIA_IMAGES);
                    perms.add(android.Manifest.permission.READ_MEDIA_VIDEO);
                    // asked here rather than at the chat list, where it landed on top of everything
                    perms.add(android.Manifest.permission.POST_NOTIFICATIONS);
                } else {
                    perms.add(android.Manifest.permission.READ_EXTERNAL_STORAGE);
                    perms.add(android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
                }
                perms.add(android.Manifest.permission.READ_PHONE_STATE);
                perms.add(android.Manifest.permission.CALL_PHONE);
                getParentActivity().requestPermissions(perms.toArray(new String[0]), 100);
            }
        } else if (item.id == ID_LOCKSCREEN_CALLS) {
            openLockScreenCallSettings();
        } else if (item.id == ID_BATTERY_OPTIMIZATION) {
            AndroidUtilities.requestIgnoreBatteryOptimizations(getParentActivity());
        } else if (item.id == ID_MUSIC_SETTINGS) {
            presentFragment(new MusicSettingsActivity());
        } else if (item.id == ID_PIN_ENABLE) {
            if (org.telegram.messenger.PrimePinSession.isEnabled()) {
                launchPinGate(org.telegram.ui.PrimePinGateActivity.EXTRA_DISABLE_PIN);
            } else {
                launchPinGate(null);
            }
        } else if (item.id == ID_PIN_DISABLE) {
            launchPinGate(org.telegram.ui.PrimePinGateActivity.EXTRA_DISABLE_PIN);
        } else if (item.id == ID_PIN_EMERGENCY) {
            showEmergencyPinWarning();
        } else if (item.id == ID_PIN_EMERGENCY_DISABLE) {
            launchPinGate(org.telegram.ui.PrimePinGateActivity.EXTRA_DISABLE_EMERGENCY);
        } else if (item.id == ID_HIDE_NOTIFICATION_TEXT) {
            org.telegram.messenger.PrimeGramPrivacy.setHideNotificationTextEnabled(!org.telegram.messenger.PrimeGramPrivacy.isHideNotificationTextEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_HIDE_PHONE) {
            org.telegram.messenger.PrimeGramPrivacy.setHidePhoneEnabled(!org.telegram.messenger.PrimeGramPrivacy.isHidePhoneEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_FAKE_PHONE) {
            showPhoneInputDialog();
        } else if (item.id == ID_GREY_ZONE) {
            presentFragment(new GreyZoneActivity());
        } else if (item.id == ID_AUTO_DELETE_ENABLE) {
            org.telegram.messenger.PrimeAutoDelete.setGloballyEnabled(!org.telegram.messenger.PrimeAutoDelete.isGloballyEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_ANON_FILENAMES) {
            org.telegram.messenger.PrimeFileNames.setEnabled(!org.telegram.messenger.PrimeFileNames.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_STRIP_METADATA) {
            org.telegram.messenger.PrimeOutgoingMetadata.setEnabled(!org.telegram.messenger.PrimeOutgoingMetadata.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_MESSAGE_TAGS) {
            presentFragment(new MessageTagsActivity());
        } else if (item.id == ID_TEXT_TOOLBAR) {
            org.telegram.messenger.PrimeToolbarSettings.setEnabled(!org.telegram.messenger.PrimeToolbarSettings.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_LINK_PREVIEW) {
            org.telegram.messenger.PrimeLinkPreviewSettings.setEnabled(!org.telegram.messenger.PrimeLinkPreviewSettings.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_SEARCH_PLUS) {
            presentFragment(new SearchPlusActivity());
        } else if (item.id == ID_TEMP_SUBS) {
            presentFragment(new TempSubActivity());
        } else if (item.id == ID_FEED_HIDDEN) {
            SharedPreferences prefs = MessagesController.getGlobalMainSettings();
            boolean hidden = prefs.getBoolean("primegram_feed_hidden", false);
            prefs.edit().putBoolean("primegram_feed_hidden", !hidden).apply();
            listView.adapter.update(true);
            MainTabsActivity.refreshFeedTabVisibility();
        } else if (item.id == ID_MUSIC_TAB_SHOWN) {
            SharedPreferences musicPrefs = MessagesController.getGlobalMainSettings();
            boolean shown = musicPrefs.getBoolean("primegram_music_tab_shown", false);
            musicPrefs.edit().putBoolean("primegram_music_tab_shown", !shown).apply();
            listView.adapter.update(true);
            MainTabsActivity.refreshMusicTabVisibility();
        } else if (item.id == ID_MUSIC_PLAYER_SETTINGS) {
            presentFragment(new PrimeMusicPlayerSettingsActivity());
        } else if (item.id == ID_STARTUP_TRACE) {
            showStartupTrace();
        } else if (item.id == ID_BATTERY_DIAG) {
            showBatteryDiagnostics();
        } else if (item.id == ID_PUSH_STATUS) {
            showPushStatus();
        } else if (item.id == ID_BOT_LOGIN) {
            presentFragment(new BotLoginActivity());
        }
    }

    /**
     * PrimeGram: whether push actually works, in one line.
     *
     * <p>Written because "уведомления не приходят" has four completely different causes - no token
     * from Firebase, a token never sent to Telegram, the background connection off, or the system
     * withholding notifications - and none of them are visible from the outside.
     */
    private String primePushSummary() {
        if (org.telegram.messenger.SharedConfig.pushString == null
                || org.telegram.messenger.SharedConfig.pushString.isEmpty()) {
            return "нет токена";
        }
        return org.telegram.messenger.UserConfig.getInstance(currentAccount).registeredForPush
                ? "работают" : "токен не отправлен";
    }

    private void showPushStatus() {
        if (getParentActivity() == null) {
            return;
        }
        final String token = org.telegram.messenger.SharedConfig.pushString;
        final boolean hasToken = token != null && !token.isEmpty();
        final StringBuilder text = new StringBuilder();

        text.append("Токен Firebase: ").append(hasToken ? "получен" : "нет");
        if (hasToken) {
            // Enough to tell one token from another when re-registering; never the whole thing.
            text.append(" (").append(token.substring(0, Math.min(12, token.length()))).append("…, ")
                .append(token.length()).append(" симв.)");
        } else if (org.telegram.messenger.SharedConfig.pushStringStatus != null
                && !org.telegram.messenger.SharedConfig.pushStringStatus.isEmpty()) {
            text.append("\nСостояние: ").append(org.telegram.messenger.SharedConfig.pushStringStatus);
        }
        text.append("\nТип: ").append(org.telegram.messenger.SharedConfig.pushType
                == org.telegram.messenger.PushListenerController.PUSH_TYPE_FIREBASE ? "FCM" : "Huawei");
        text.append("\nОтправлен в Telegram: ")
            .append(org.telegram.messenger.UserConfig.getInstance(currentAccount).registeredForPush ? "да" : "нет");
        text.append("\nФоновое соединение: ")
            .append(org.telegram.tgnet.ConnectionsManager.getInstance(currentAccount)
                    .isPushConnectionEnabled() ? "включено" : "выключено");
        text.append("\nСистема разрешила уведомления: ")
            .append(androidx.core.app.NotificationManagerCompat.from(getParentActivity()).areNotificationsEnabled()
                    ? "да" : "нет");

        text.append("\n\nЕсли токена нет — приложение не смогло получить его у Firebase: проверьте, что установлена сборка с вашим google-services.json и что на устройстве есть сервисы Google.\n\nЕсли токен есть, но не отправлен — Telegram его не принял; помогает переустановка и повторный вход.");

        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Состояние уведомлений");
        builder.setMessage(text.toString());
        builder.setPositiveButton("Скопировать", (dialog, which) -> {
            AndroidUtilities.addToClipboard(text.toString());
            org.telegram.ui.Components.BulletinFactory.of(this)
                    .createSimpleBulletin(R.raw.copy, "Скопировано").show();
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showPerfMonitorLog() {
        if (getParentActivity() == null) {
            return;
        }
        final String log = org.telegram.messenger.PrimePerfMonitor.dump();
        final AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Лог нагрузки");
        builder.setMessage(log);
        builder.setPositiveButton("Скопировать", (dialog, which) -> {
            AndroidUtilities.addToClipboard(log);
            org.telegram.ui.Components.BulletinFactory.of(PrimeGramSettingsActivity.this).createCopyBulletin("Скопировано").show();
        });
        builder.setNeutralButton("Очистить", (dialog, which) -> org.telegram.messenger.PrimePerfMonitor.clear());
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showCrashLog() {
        if (getParentActivity() == null) {
            return;
        }
        final String log = org.telegram.messenger.PrimeCrashLog.dump();
        final AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Лог крашей");
        builder.setMessage(log);
        builder.setPositiveButton("Скопировать", (dialog, which) -> {
            AndroidUtilities.addToClipboard(log);
            org.telegram.ui.Components.BulletinFactory.of(PrimeGramSettingsActivity.this).createCopyBulletin("Скопировано").show();
        });
        builder.setNeutralButton("Очистить", (dialog, which) -> org.telegram.messenger.PrimeCrashLog.clear());
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showStartupTrace() {
        if (getParentActivity() == null) {
            return;
        }
        final String trace = org.telegram.messenger.PrimeStartupTrace.dump();
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Трасса запуска");
        builder.setMessage(trace);
        builder.setPositiveButton("Скопировать", (dialog, which) -> {
            AndroidUtilities.addToClipboard(trace);
            org.telegram.ui.Components.BulletinFactory.of(PrimeGramSettingsActivity.this).createCopyBulletin("Скопировано").show();
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showBatteryDiagnostics() {
        if (getParentActivity() == null) {
            return;
        }
        final boolean hasUsageAccess = org.telegram.messenger.PrimeBatteryDiagnostics.hasUsageAccess(getParentActivity());
        final String report = org.telegram.messenger.PrimeBatteryDiagnostics.dump(getParentActivity());

        final AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Энергопотребление");
        builder.setMessage(report);
        builder.setPositiveButton("Отправить файлом", (dialog, which) -> exportAndShareBatteryDiagnostics(report));
        builder.setNeutralButton("Скопировать", (dialog, which) -> {
            AndroidUtilities.addToClipboard(report);
            org.telegram.ui.Components.BulletinFactory.of(PrimeGramSettingsActivity.this).createCopyBulletin("Скопировано").show();
        });
        if (!hasUsageAccess) {
            builder.setNegativeButton("Выдать доступ к использованию", (dialog, which) -> {
                try {
                    startActivityForResult(new android.content.Intent(android.provider.Settings.ACTION_USAGE_ACCESS_SETTINGS), 0);
                } catch (Throwable t) {
                    org.telegram.ui.Components.BulletinFactory.of(PrimeGramSettingsActivity.this).createErrorBulletin("Экран настроек недоступен на этом устройстве").show();
                }
            });
        }
        showDialog(builder.create());
    }

    /** Writes the report to a cache file and hands it to the system share sheet - PrimeGram is
     *  itself a valid target there the same way it is for any other file shared into it from
     *  outside, so "send to a chat" is just picking this app from that same sheet, not a separate
     *  chat-picker screen to build and maintain. */
    private void exportAndShareBatteryDiagnostics(String report) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            final java.io.File dir = new java.io.File(getParentActivity().getCacheDir(), "battery_diag");
            if (!dir.exists()) {
                //noinspection ResultOfMethodCallIgnored
                dir.mkdirs();
            }
            final String fileName = "primegram_battery_"
                    + new java.text.SimpleDateFormat("yyyy-MM-dd_HHmmss", java.util.Locale.US).format(new java.util.Date())
                    + ".txt";
            final java.io.File file = new java.io.File(dir, fileName);
            try (java.io.FileOutputStream out = new java.io.FileOutputStream(file)) {
                out.write(report.getBytes("UTF-8"));
            }
            final android.net.Uri uri = androidx.core.content.FileProvider.getUriForFile(
                    getParentActivity(), org.telegram.messenger.ApplicationLoader.getApplicationId() + ".provider", file);
            final android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(android.content.Intent.EXTRA_STREAM, uri);
            intent.addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION);
            getParentActivity().startActivity(android.content.Intent.createChooser(intent, "Поделиться диагностикой"));
        } catch (Throwable t) {
            org.telegram.ui.Components.BulletinFactory.of(this).createErrorBulletin("Не удалось создать файл: " + t.getMessage()).show();
        }
    }

    private interface TextInputCallback {
        void onValue(String value);
    }

    /** Shared one-line text prompt, so every string setting looks and behaves the same. */
    private void showTextInputDialog(String title, String message, String current, String hint, TextInputCallback callback) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle(title);
        builder.setMessage(message);

        final EditTextBoldCursor editText = new EditTextBoldCursor(getParentActivity());
        editText.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
        editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack));
        editText.setHintTextColor(Theme.getColor(Theme.key_dialogTextHint));
        editText.setHint(hint);
        editText.setCursorColor(Theme.getColor(Theme.key_dialogTextBlack));
        editText.setCursorSize(AndroidUtilities.dp(20));
        editText.setCursorWidth(1.5f);
        editText.setSingleLine(true);
        editText.setBackgroundDrawable(Theme.createEditTextDrawable(getParentActivity(), true));
        editText.setPadding(0, AndroidUtilities.dp(4), 0, AndroidUtilities.dp(4));
        editText.setText(current == null ? "" : current);
        editText.setSelection(editText.getText().length());

        LinearLayout container = new LinearLayout(getParentActivity());
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(AndroidUtilities.dp(24), AndroidUtilities.dp(4), AndroidUtilities.dp(24), 0);
        container.addView(editText, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        builder.setView(container);
        builder.setPositiveButton(LocaleController.getString(R.string.OK), (dialog, which) -> {
            callback.onValue(editText.getText().toString());
            listView.adapter.update(true);
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showRecentStickersPicker(MessagesController messagesController) {
        showNumberInputDialog(ID_LIMIT_RECENT_STICKERS, "Лимит недавних стикеров",
                "Сколько недавно использованных стикеров помнить. Список обрезает сам клиент, так что значение работает без оглядки на сервер — но чем оно больше, тем больше стикеров хранится в базе.",
                messagesController.maxRecentStickersCount, 30, 30, 500);
    }

    /**
     * The sheet where the sidebar's activation zone is placed.
     *
     * <p>Built here rather than as its own screen because it is one control: a settings page around
     * a single phone-shaped diagram would be mostly empty. The values are written when the sheet
     * goes away, however it goes away - dismissing a sheet you have been dragging things around in
     * reads as "done", not as "cancel".
     */
    private void showSidebarZoneSheet() {
        if (getParentActivity() == null) {
            return;
        }
        final Context context = getParentActivity();
        final LinearLayout content = new LinearLayout(context);
        content.setOrientation(LinearLayout.VERTICAL);

        final org.telegram.ui.Components.PrimeSidebarZoneEditor editor =
                new org.telegram.ui.Components.PrimeSidebarZoneEditor(context, getResourceProvider());
        content.addView(editor, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 300, 0, 12, 0, 4));

        final TextView valueView = new TextView(context);
        valueView.setGravity(Gravity.CENTER);
        valueView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
        valueView.setTypeface(AndroidUtilities.bold());
        valueView.setTextColor(getThemedColor(Theme.key_windowBackgroundWhiteBlackText));
        content.addView(valueView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 21, 0, 21, 0));

        final TextView hintView = new TextView(context);
        hintView.setGravity(Gravity.CENTER);
        hintView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13);
        hintView.setTextColor(getThemedColor(Theme.key_windowBackgroundWhiteGrayText2));
        hintView.setText("Потяните область, чтобы передвинуть её, и кружки на краях — чтобы изменить размер. Свайп внутри неё открывает боковую панель.");
        content.addView(hintView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 21, 8, 21, 4));

        // Saved on every movement rather than on dismiss. The dismiss listener was the obvious
        // place and it is the one place that cannot work: showDialog() replaces it with its own,
        // so the zone the user dragged out was thrown away the moment the sheet closed. Saving as
        // they drag also means "Сбросить" takes effect immediately, with nothing to confirm.
        final Runnable updateValue = () -> {
            valueView.setText("Ширина " + Math.round(editor.getZoneWidth() * 100) + "%"
                    + " · по вертикали " + Math.round(editor.getZoneTop() * 100)
                    + "–" + Math.round(editor.getZoneBottom() * 100) + "%");
            org.telegram.messenger.PrimeSidebarZone.set(
                    editor.getZoneWidth(), editor.getZoneTop(), editor.getZoneBottom());
        };
        editor.setOnChange(updateValue);
        updateValue.run();

        final LinearLayout buttons = new LinearLayout(context);
        buttons.setOrientation(LinearLayout.HORIZONTAL);
        content.addView(buttons, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 16, 12, 16, 8));

        final TextView resetView = new TextView(context);
        resetView.setGravity(Gravity.CENTER);
        resetView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
        resetView.setTypeface(AndroidUtilities.bold());
        resetView.setText("Сбросить");
        resetView.setTextColor(getThemedColor(Theme.key_windowBackgroundWhiteBlueText));
        resetView.setBackground(Theme.createRadSelectorDrawable(
                getThemedColor(Theme.key_listSelector), 8, 8));
        resetView.setOnClickListener(v -> editor.resetToDefaults());
        buttons.addView(resetView, LayoutHelper.createLinear(0, 44, 1f));

        final TextView doneView = new TextView(context);
        doneView.setGravity(Gravity.CENTER);
        doneView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
        doneView.setTypeface(AndroidUtilities.bold());
        doneView.setText(LocaleController.getString(R.string.Done));
        doneView.setTextColor(getThemedColor(Theme.key_featuredStickers_buttonText));
        doneView.setBackground(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(8),
                getThemedColor(Theme.key_featuredStickers_addButton),
                getThemedColor(Theme.key_featuredStickers_addButtonPressed)));
        buttons.addView(doneView, LayoutHelper.createLinear(0, 44, 1f, 8, 0, 0, 0));

        final BottomSheet sheet = new BottomSheet.Builder(context, false, getResourceProvider())
                .setTitle("Зона активации", true)
                .setCustomView(content)
                .create();
        doneView.setOnClickListener(v -> sheet.dismiss());
        showDialog(sheet, dialog -> {
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
    }

    private void runHwBenchmark() {
        if (getParentActivity() == null) {
            return;
        }
        final AlertDialog progress = new AlertDialog(getParentActivity(), AlertDialog.ALERT_TYPE_SPINNER);
        progress.setCanCancel(false);
        progress.show();
        org.telegram.messenger.PrimeHwBenchmark.run(result -> {
            try {
                progress.dismiss();
            } catch (Throwable ignore) {
            }
            if (getParentActivity() == null) {
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
            builder.setTitle("Стресс-тест ускорения");
            builder.setMessage(org.telegram.messenger.PrimeHwBenchmark.format(result));
            builder.setPositiveButton("Закрыть", null);
            if (result.ok) {
                builder.setNeutralButton("Скопировать", (di, w) ->
                        AndroidUtilities.addToClipboard(org.telegram.messenger.PrimeHwBenchmark.format(result)));
            }
            showDialog(builder.create());
        });
    }

    private void showStickerSizePicker() {
        if (getParentActivity() == null) {
            return;
        }
        final int min = 6, max = 20;
        final CharSequence[] options = new CharSequence[max - min + 1];
        for (int i = 0; i < options.length; i++) {
            int value = min + i;
            options[i] = value == org.telegram.messenger.PrimeTweaks.STICKER_SIZE_DEFAULT
                    ? value + " — как в оригинале"
                    : String.valueOf(value);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Размер стикеров");
        builder.setItems(options, (dialog, which) -> {
            org.telegram.messenger.PrimeTweaks.setInt(org.telegram.messenger.PrimeTweaks.STICKER_SIZE, min + which);
            listView.adapter.update(true);
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    /**
     * Whether the system will let an incoming call take over a locked screen. Two different
     * permissions answer that question depending on the phone: Android 14 introduced its own
     * full-screen-intent switch, and MIUI has had a separate one of its own for years.
     */
    private static String primeLockScreenCallsStatus() {
        try {
            if (org.telegram.messenger.XiaomiUtilities.isMIUI()
                    && !org.telegram.messenger.XiaomiUtilities.isCustomPermissionGranted(org.telegram.messenger.XiaomiUtilities.OP_SHOW_WHEN_LOCKED)) {
                return "Не разрешено";
            }
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                android.app.NotificationManager nm = (android.app.NotificationManager)
                        ApplicationLoader.applicationContext.getSystemService(android.content.Context.NOTIFICATION_SERVICE);
                if (nm != null && !nm.canUseFullScreenIntent()) {
                    return "Не разрешено";
                }
            }
        } catch (Throwable ignore) {
            return "";
        }
        return "Разрешено";
    }

    private void openLockScreenCallSettings() {
        if (getParentActivity() == null) {
            return;
        }
        try {
            if (org.telegram.messenger.XiaomiUtilities.isMIUI()) {
                android.content.Intent intent = org.telegram.messenger.XiaomiUtilities.getPermissionManagerIntent();
                if (intent != null) {
                    getParentActivity().startActivity(intent);
                    return;
                }
            }
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                android.content.Intent intent = new android.content.Intent(android.provider.Settings.ACTION_MANAGE_APP_USE_FULL_SCREEN_INTENT);
                intent.setData(android.net.Uri.parse("package:" + ApplicationLoader.applicationContext.getPackageName()));
                getParentActivity().startActivity(intent);
                return;
            }
            // older Android has no separate switch - the app settings page is the closest thing
            android.content.Intent intent = new android.content.Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            intent.setData(android.net.Uri.parse("package:" + ApplicationLoader.applicationContext.getPackageName()));
            getParentActivity().startActivity(intent);
        } catch (Throwable t) {
            org.telegram.messenger.FileLog.e(t);
        }
    }

    /** What the "Обновить списки" row says on its right-hand side. */
    private static String adBlockListsStatus() {
        if (!org.telegram.messenger.browser.PrimeAdBlockLists.hasAnyListEnabled()) {
            return "Список не выбран";
        }
        long updated = org.telegram.messenger.browser.PrimeAdBlockLists.lastUpdateTime();
        if (updated <= 0) {
            return "Ещё не загружено";
        }
        int rules = org.telegram.messenger.browser.PrimeAdBlockLists.ruleCount();
        long ageMs = System.currentTimeMillis() - updated;
        String age;
        if (ageMs < 60 * 60 * 1000L) {
            age = "только что";
        } else if (ageMs < 24 * 60 * 60 * 1000L) {
            age = (ageMs / (60 * 60 * 1000L)) + " ч назад";
        } else {
            age = (ageMs / (24 * 60 * 60 * 1000L)) + " дн назад";
        }
        return rules + " доменов, " + age;
    }

    /**
     * Cache sizes by kind, or null until the first measurement lands.
     *
     * <p>Measuring walks every cache directory, so it runs on a background thread and the row
     * shows a placeholder until it finishes rather than blocking the screen from opening.
     */
    private long[] cacheSizes;
    private boolean measuringCache;

    private CharSequence cacheSizeText() {
        if (cacheSizes == null) {
            measureCache();
            return "…";
        }
        long total = 0;
        for (long size : cacheSizes) {
            total += size;
        }
        return AndroidUtilities.formatFileSize(total);
    }

    private void measureCache() {
        if (measuringCache) {
            return;
        }
        measuringCache = true;
        org.telegram.messenger.Utilities.globalQueue.postRunnable(() -> {
            final long[] measured = org.telegram.messenger.PrimeCache.measure();
            AndroidUtilities.runOnUIThread(() -> {
                measuringCache = false;
                cacheSizes = measured;
                if (listView != null && listView.adapter != null) {
                    listView.adapter.update(true);
                }
            });
        });
    }

    private void showCacheDialog() {
        if (getParentActivity() == null) {
            return;
        }
        if (cacheSizes == null) {
            measureCache();
            org.telegram.ui.Components.BulletinFactory.of(this)
                    .createErrorBulletin("Считаю размер, секунду…").show();
            return;
        }
        final long[] sizes = cacheSizes;
        long total = 0;
        for (long size : sizes) {
            total += size;
        }
        if (total <= 0) {
            org.telegram.ui.Components.BulletinFactory.of(this)
                    .createSimpleBulletin(R.raw.done, "Кэш уже пуст").show();
            return;
        }
        // One entry per kind plus a clear-everything row, rather than checkboxes: this dialog
        // has no multi-choice variant, and picking one kind at a time is what people actually do.
        final CharSequence[] options = new CharSequence[org.telegram.messenger.PrimeCache.KIND_COUNT + 1];
        for (int i = 0; i < org.telegram.messenger.PrimeCache.KIND_COUNT; i++) {
            options[i] = org.telegram.messenger.PrimeCache.KIND_NAMES[i] + " — " + AndroidUtilities.formatFileSize(sizes[i]);
        }
        options[org.telegram.messenger.PrimeCache.KIND_COUNT] = "Очистить всё — " + AndroidUtilities.formatFileSize(total);

        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Кэш медиа");
        builder.setItems(options, (dialog, which) -> {
            final boolean[] kinds = new boolean[org.telegram.messenger.PrimeCache.KIND_COUNT];
            if (which >= org.telegram.messenger.PrimeCache.KIND_COUNT) {
                java.util.Arrays.fill(kinds, true);
            } else {
                if (sizes[which] <= 0) {
                    return;
                }
                kinds[which] = true;
            }
            clearCache(kinds);
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void clearCache(boolean[] kinds) {
        if (getParentActivity() == null) {
            return;
        }
        final AlertDialog progress = new AlertDialog(getParentActivity(), AlertDialog.ALERT_TYPE_SPINNER);
        progress.setCanCancel(false);
        progress.show();
        org.telegram.messenger.Utilities.globalQueue.postRunnable(() -> {
            org.telegram.messenger.PrimeCache.clear(kinds);
            final long[] measured = org.telegram.messenger.PrimeCache.measure();
            AndroidUtilities.runOnUIThread(() -> {
                progress.dismiss();
                cacheSizes = measured;
                if (listView != null && listView.adapter != null) {
                    listView.adapter.update(true);
                }
                if (getParentActivity() != null) {
                    org.telegram.ui.Components.BulletinFactory.of(this)
                            .createSimpleBulletin(R.raw.done, "Кэш очищен").show();
                }
            });
        });
    }

    private AlertDialog adBlockProgressDialog;

    private void updateAdBlockLists() {
        if (getParentActivity() == null) {
            return;
        }
        if (!org.telegram.messenger.browser.PrimeAdBlockLists.hasAnyListEnabled()) {
            org.telegram.ui.Components.BulletinFactory.of(this)
                    .createErrorBulletin("Сначала выберите хотя бы один список.").show();
            return;
        }
        if (adBlockProgressDialog != null) {
            return;
        }
        adBlockProgressDialog = new AlertDialog(getParentActivity(), AlertDialog.ALERT_TYPE_SPINNER);
        adBlockProgressDialog.setCanCancel(false);
        adBlockProgressDialog.show();
        org.telegram.messenger.browser.PrimeAdBlockLists.update(new org.telegram.messenger.browser.PrimeAdBlockLists.UpdateCallback() {
            @Override
            public void onProgress(String message) {
                if (adBlockProgressDialog != null) {
                    adBlockProgressDialog.setMessage(message);
                }
            }

            @Override
            public void onFinished(boolean ok, String message) {
                if (adBlockProgressDialog != null) {
                    adBlockProgressDialog.dismiss();
                    adBlockProgressDialog = null;
                }
                if (getParentActivity() == null) {
                    return;
                }
                listView.adapter.update(true);
                AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
                builder.setTitle(ok ? "Списки обновлены" : "Не получилось");
                builder.setMessage(message);
                builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
                showDialog(builder.create());
            }
        });
    }

    /** Built once and reused: it carries the slider's position, so rebuilding it would reset it. */
    private org.telegram.ui.Cells.PrimeAvatarCornersCell avatarCornersCell;

    private org.telegram.ui.Cells.PrimeAvatarCornersCell avatarCornersCell() {
        if (avatarCornersCell == null && getContext() != null) {
            avatarCornersCell = new org.telegram.ui.Cells.PrimeAvatarCornersCell(getContext(), "Форма аватарок", null);
        }
        return avatarCornersCell;
    }

    /** Codes whisper understands, plus an empty one meaning auto-detect. */
    private static final String[] WHISPER_LANGUAGE_CODES = {"", "ru", "en", "uk", "de", "fr", "es"};
    private static final String[] WHISPER_LANGUAGE_NAMES = {
        "Определять сам", "Русский", "English", "Українська", "Deutsch", "Français", "Español"
    };

    private void showWhisperModelPicker() {
        if (getParentActivity() == null) {
            return;
        }
        final String[] names = org.telegram.messenger.PrimeWhisper.MODEL_NAMES;
        final CharSequence[] options = new CharSequence[names.length];
        for (int i = 0; i < names.length; i++) {
            options[i] = names[i] + " — " + org.telegram.messenger.PrimeWhisper.MODEL_DESCRIPTIONS[i]
                    + (org.telegram.messenger.PrimeWhisper.isModelDownloaded(i) ? " · загружена" : "");
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Модель распознавания");
        builder.setItems(options, (dialog, which) -> {
            final String warning = org.telegram.messenger.PrimeWhisper.capabilityWarning(which);
            if (warning != null) {
                confirmHeavyWhisperModel(which, warning);
                return;
            }
            org.telegram.messenger.PrimeWhisper.setModel(which);
            listView.adapter.update(true);
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    /**
     * The heavy models are half a gigabyte each and can be too much for the phone holding them.
     * Asked before the choice is made rather than after the download, which is the point at which
     * finding out is expensive.
     */
    private void confirmHeavyWhisperModel(int model, String warning) {
        if (getParentActivity() == null) {
            return;
        }
        final boolean risky = !org.telegram.messenger.PrimeWhisper.deviceCanHandle(model);
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle(org.telegram.messenger.PrimeWhisper.MODEL_NAMES[model]);
        builder.setMessage(warning);
        builder.setPositiveButton(risky ? "Всё равно выбрать" : "Выбрать", (dialog, which) -> {
            org.telegram.messenger.PrimeWhisper.setModel(model);
            listView.adapter.update(true);
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        final AlertDialog alert = builder.create();
        showDialog(alert);
        if (risky) {
            final android.view.View button = alert.getButton(android.content.DialogInterface.BUTTON_POSITIVE);
            if (button instanceof android.widget.TextView) {
                ((android.widget.TextView) button).setTextColor(Theme.getColor(Theme.key_text_RedBold));
            }
        }
    }

    private AlertDialog whisperProgressDialog;

    private void toggleWhisperModel() {
        if (getParentActivity() == null) {
            return;
        }
        final int model = org.telegram.messenger.PrimeWhisper.getModel();
        if (org.telegram.messenger.PrimeWhisper.isModelDownloaded(model)) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
            builder.setTitle("Удалить модель");
            builder.setMessage("Файл модели будет удалён. Распознавание на устройстве перестанет работать, пока вы не скачаете её снова.");
            builder.setPositiveButton(LocaleController.getString(R.string.Delete), (dialog, which) -> {
                org.telegram.messenger.PrimeWhisper.deleteModel(model);
                listView.adapter.update(true);
            });
            builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
            showDialog(builder.create());
            return;
        }
        if (whisperProgressDialog != null) {
            return;
        }
        whisperProgressDialog = new AlertDialog(getParentActivity(), AlertDialog.ALERT_TYPE_SPINNER);
        whisperProgressDialog.setCanCancel(false);
        whisperProgressDialog.setMessage("Загрузка модели…");
        whisperProgressDialog.show();
        org.telegram.messenger.PrimeWhisper.download(model, new org.telegram.messenger.PrimeWhisper.DownloadCallback() {
            @Override
            public void onProgress(int percent) {
                if (whisperProgressDialog != null) {
                    whisperProgressDialog.setMessage("Загрузка модели… " + percent + "%");
                }
            }

            @Override
            public void onFinished(boolean ok, String message) {
                if (whisperProgressDialog != null) {
                    whisperProgressDialog.dismiss();
                    whisperProgressDialog = null;
                }
                if (getParentActivity() == null) {
                    return;
                }
                if (ok) {
                    org.telegram.ui.Components.BulletinFactory.of(PrimeGramSettingsActivity.this)
                            .createSimpleBulletin(R.raw.done, "Модель загружена").show();
                } else {
                    org.telegram.ui.Components.BulletinFactory.of(PrimeGramSettingsActivity.this)
                            .createErrorBulletin(message == null ? "Ошибка загрузки" : message).show();
                }
                listView.adapter.update(true);
            }
        });
    }

    private static final String[] TRANSLATE_PROVIDER_NAMES = {"Telegram", "Google", "Yandex", "Multiplay"};

    /** 0 means no ceiling; the rest are the shorter side in pixels. */
    private static final int[] VIDEO_QUALITY_VALUES = {0, 1080, 720, 480, 360};
    private static final String[] VIDEO_QUALITY_NAMES = {"Максимальное", "До 1080p", "До 720p", "До 480p", "До 360p"};

    private int videoQualityIndex() {
        final int current = org.telegram.messenger.PrimeTweaks.maxVideoHeight();
        for (int i = 0; i < VIDEO_QUALITY_VALUES.length; i++) {
            if (VIDEO_QUALITY_VALUES[i] == current) {
                return i;
            }
        }
        return 0;
    }

    private void togglePreloadVideoOnMobile() {
        final org.telegram.messenger.DownloadController controller =
                org.telegram.messenger.DownloadController.getInstance(currentAccount);
        controller.primeSetMobilePreloadVideo(!controller.primeMobilePreloadVideo());
        listView.adapter.update(true);
    }

    private static final String[] DOUBLE_TAP_NAMES = {"Реакция", "Ответить", "Ничего"};

    /**
     * The three sticker sizes offered as cards.
     *
     * <p>A slider would give more values and be worse: the number is stored as a text height that
     * means nothing to anyone, and the only question people actually have is small, normal or big.
     */
    private static final int[] STICKER_SIZE_VALUES = {10, org.telegram.messenger.PrimeTweaks.STICKER_SIZE_DEFAULT, 20};
    private static final String[] STICKER_SIZE_NAMES = {"Компактно", "Как в оригинале", "Крупно"};

    // PrimeGram: two-option card selectors for settings that used to be plain switches. The
    // value itself is still a single boolean in PrimeTweaks - only the row asking for it changed,
    // from a label with a toggle to two labelled mockups, index 0 always the "off"/default state.
    private static final String[] FAB_SHAPE_NAMES = {"Круглая", "Квадратная"};
    private static final String[] BUBBLE_TAIL_NAMES = {"С хвостиком", "Без хвостика"};
    private static final String[] SENDER_AVATAR_NAMES = {"Без аватарки", "С аватаркой"};
    private static final String[] HEADER_ALIGN_NAMES = {"Слева, с логотипом", "По центру"};
    private static final String[] STICKER_TIME_NAMES = {"Время видно", "Время скрыто"};
    private static final String[] DESIGN_SYSTEM_NAMES = {"Плоский", "Material"};

    private org.telegram.ui.Cells.PrimeShapeOptionsCell fabShapeCards;
    private org.telegram.ui.Cells.PrimeShapeOptionsCell bubbleTailCards;
    private org.telegram.ui.Cells.PrimeShapeOptionsCell senderAvatarCards;
    private org.telegram.ui.Cells.PrimeShapeOptionsCell headerAlignCards;
    private org.telegram.ui.Cells.PrimeShapeOptionsCell stickerTimeCards;
    private org.telegram.ui.Cells.PrimeShapeOptionsCell designSystemCards;

    private org.telegram.ui.Cells.PrimeShapeOptionsCell designSystemCards() {
        if (designSystemCards == null && getContext() != null) {
            designSystemCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_DESIGN_SYSTEM,
                    DESIGN_SYSTEM_NAMES, null, org.telegram.messenger.PrimeTweaks.designMode(), null);
            designSystemCards.setOnSelected(index -> {
                final android.view.View root = fragmentView;
                final Runnable apply = () -> {
                    org.telegram.messenger.PrimeTweaks.setInt(org.telegram.messenger.PrimeTweaks.DESIGN_MODE, index);
                    // Cached card cells are rebound, not recreated, so listView.adapter.update()
                    // alone never touches a CardDrawable's own baked-in radius/shadow - refresh
                    // every option-card cell already built this session directly. This is what
                    // was missing the first time this shipped: switching modes silently did
                    // nothing visible until the whole screen was rebuilt from scratch.
                    for (org.telegram.ui.Cells.PrimeShapeOptionsCell cell : new org.telegram.ui.Cells.PrimeShapeOptionsCell[]{
                            designSystemCards, fabShapeCards, bubbleTailCards, senderAvatarCards,
                            headerAlignCards, stickerTimeCards, stickerSizeCards, doubleTapCards,
                            translatorCards, videoQualityCards}) {
                        if (cell != null) {
                            cell.refreshDesignSystem();
                        }
                    }
                    if (listView != null && listView.adapter != null) {
                        listView.adapter.update(true);
                        // Rows that did not change content are not rebound; they re-read the
                        // design tokens on their next draw, which this asks for.
                        for (int i = 0; i < listView.getChildCount(); i++) {
                            listView.getChildAt(i).invalidate();
                        }
                    }
                };
                if (root instanceof android.view.ViewGroup) {
                    final android.view.ViewGroup group = (android.view.ViewGroup) root;
                    org.telegram.ui.Components.design.DesignSwitchAnimator.run(
                            group, group.getWidth() / 2, group.getHeight() / 2, apply);
                } else {
                    apply.run();
                }
            });
        }
        return designSystemCards;
    }

    private org.telegram.ui.Cells.PrimeShapeOptionsCell fabShapeCards() {
        if (fabShapeCards == null && getContext() != null) {
            final int current = org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.SQUARE_FAB) ? 1 : 0;
            fabShapeCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_FAB_SHAPE,
                    FAB_SHAPE_NAMES, null, current, null);
            fabShapeCards.setOnSelected(index ->
                    org.telegram.messenger.PrimeTweaks.set(org.telegram.messenger.PrimeTweaks.SQUARE_FAB, index == 1));
        }
        return fabShapeCards;
    }

    private org.telegram.ui.Cells.PrimeShapeOptionsCell bubbleTailCards() {
        if (bubbleTailCards == null && getContext() != null) {
            final int current = org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.REMOVE_MESSAGE_TAIL) ? 1 : 0;
            bubbleTailCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_BUBBLE_TAIL,
                    BUBBLE_TAIL_NAMES, null, current, null);
            bubbleTailCards.setOnSelected(index -> {
                org.telegram.messenger.PrimeTweaks.set(org.telegram.messenger.PrimeTweaks.REMOVE_MESSAGE_TAIL, index == 1);
                updateLivePreview();
            });
        }
        return bubbleTailCards;
    }

    private org.telegram.ui.Cells.PrimeShapeOptionsCell senderAvatarCards() {
        if (senderAvatarCards == null && getContext() != null) {
            final int current = org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.SENDER_MINI_AVATARS) ? 1 : 0;
            senderAvatarCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_SENDER_AVATAR,
                    SENDER_AVATAR_NAMES, null, current, null);
            senderAvatarCards.setOnSelected(index -> {
                org.telegram.messenger.PrimeTweaks.set(org.telegram.messenger.PrimeTweaks.SENDER_MINI_AVATARS, index == 1);
                // Previews are built once per bind and cached, so nothing changes until the
                // dialogs list is told to rebuild them.
                org.telegram.messenger.NotificationCenter.getGlobalInstance()
                        .postNotificationName(org.telegram.messenger.NotificationCenter.dialogsNeedReload, true);
            });
        }
        return senderAvatarCards;
    }

    private org.telegram.ui.Cells.PrimeShapeOptionsCell headerAlignCards() {
        if (headerAlignCards == null && getContext() != null) {
            final int current = org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.CENTER_TITLE) ? 1 : 0;
            headerAlignCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_HEADER_ALIGN,
                    HEADER_ALIGN_NAMES, null, current, null);
            headerAlignCards.setOnSelected(index -> {
                org.telegram.messenger.PrimeTweaks.set(org.telegram.messenger.PrimeTweaks.CENTER_TITLE, index == 1);
                updateLivePreview();
            });
        }
        return headerAlignCards;
    }

    private org.telegram.ui.Cells.PrimeShapeOptionsCell stickerTimeCards() {
        if (stickerTimeCards == null && getContext() != null) {
            final int current = org.telegram.messenger.PrimeTweaks.get(org.telegram.messenger.PrimeTweaks.HIDE_STICKER_TIME) ? 1 : 0;
            stickerTimeCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_STICKER_TIME,
                    STICKER_TIME_NAMES, null, current, null);
            stickerTimeCards.setOnSelected(index ->
                    org.telegram.messenger.PrimeTweaks.set(org.telegram.messenger.PrimeTweaks.HIDE_STICKER_TIME, index == 1));
        }
        return stickerTimeCards;
    }

    private org.telegram.ui.Components.PrimeBubbleRadiusEditor bubbleRadiusEditor;

    private org.telegram.ui.Components.PrimeBubbleRadiusEditor bubbleRadiusEditor() {
        if (bubbleRadiusEditor == null && getContext() != null) {
            bubbleRadiusEditor = new org.telegram.ui.Components.PrimeBubbleRadiusEditor(getContext(), null);
            bubbleRadiusEditor.setOnChange(() -> {
                if (org.telegram.messenger.SharedConfig.bubbleRadius == bubbleRadiusEditor.getRadius()) {
                    return;
                }
                org.telegram.messenger.SharedConfig.bubbleRadius = bubbleRadiusEditor.getRadius();
                MessagesController.getGlobalMainSettings().edit()
                        .putInt("bubbleRadius", bubbleRadiusEditor.getRadius())
                        .apply();
                updateLivePreview();
            });
        }
        return bubbleRadiusEditor;
    }

    private org.telegram.ui.Cells.PrimeShapeOptionsCell stickerSizeCards;
    private org.telegram.ui.Cells.PrimeShapeOptionsCell doubleTapCards;

    private org.telegram.ui.Cells.PrimeShapeOptionsCell translatorCards;
    private org.telegram.ui.Cells.PrimeShapeOptionsCell videoQualityCards;

    private org.telegram.ui.Cells.PrimeShapeOptionsCell translatorCards() {
        if (translatorCards == null && getContext() != null) {
            final int current = Math.max(0, Math.min(TRANSLATE_PROVIDER_NAMES.length - 1,
                    org.telegram.messenger.PrimeTweaks.translateProvider()));
            translatorCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_TRANSLATOR,
                    TRANSLATE_PROVIDER_NAMES, null, current, null);
            translatorCards.setOnSelected(index ->
                    org.telegram.messenger.PrimeTweaks.setInt(
                            org.telegram.messenger.PrimeTweaks.TRANSLATE_PROVIDER, index));
        }
        return translatorCards;
    }

    private org.telegram.ui.Cells.PrimeShapeOptionsCell videoQualityCards() {
        if (videoQualityCards == null && getContext() != null) {
            videoQualityCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_VIDEO_QUALITY,
                    VIDEO_QUALITY_NAMES, VIDEO_QUALITY_VALUES, videoQualityIndex(), null);
            videoQualityCards.setOnSelected(index ->
                    org.telegram.messenger.PrimeTweaks.setInt(
                            org.telegram.messenger.PrimeTweaks.MAX_VIDEO_HEIGHT, VIDEO_QUALITY_VALUES[index]));
        }
        return videoQualityCards;
    }

    private org.telegram.ui.Cells.PrimeSliderCell stickerSizeSlider;

    private org.telegram.ui.Cells.PrimeSliderCell stickerSizeSlider() {
        if (stickerSizeSlider == null && getContext() != null) {
            stickerSizeSlider = new org.telegram.ui.Cells.PrimeSliderCell(getContext(),
                    "Точный размер", 8, 24, org.telegram.messenger.PrimeTweaks.stickerSize(), null);
            stickerSizeSlider.setFormatter(value ->
                    value == org.telegram.messenger.PrimeTweaks.STICKER_SIZE_DEFAULT
                            ? "как в оригинале" : String.valueOf(value));
            stickerSizeSlider.setListener((value, stop) -> {
                org.telegram.messenger.PrimeTweaks.setInt(
                        org.telegram.messenger.PrimeTweaks.STICKER_SIZE, value);
                updateLivePreview();
                if (stop && stickerSizeCards != null) {
                    // Keep the cards honest: dragging to a value that is not one of the three
                    // should leave none of them looking chosen.
                    int match = -1;
                    for (int i = 0; i < STICKER_SIZE_VALUES.length; i++) {
                        if (STICKER_SIZE_VALUES[i] == value) {
                            match = i;
                            break;
                        }
                    }
                    if (match >= 0) {
                        stickerSizeCards.select(match, true);
                    }
                }
            });
        }
        return stickerSizeSlider;
    }

    /** The emoji currently set as the double-tap reaction, or a hint when it is a custom one. */
    private CharSequence doubleTapReactionName() {
        try {
            final String reaction = org.telegram.messenger.MediaDataController.getInstance(currentAccount)
                    .getDoubleTapReaction();
            if (android.text.TextUtils.isEmpty(reaction)) {
                return "не выбрана";
            }
            // A custom emoji is stored as its document id, which is a number nobody can read.
            return reaction.startsWith("animated_") ? "своя эмодзи" : reaction;
        } catch (Throwable t) {
            return "";
        }
    }

    private org.telegram.ui.Cells.PrimeShapeOptionsCell stickerSizeCards() {
        if (stickerSizeCards == null && getContext() != null) {
            int selected = 1;
            final int current = org.telegram.messenger.PrimeTweaks.stickerSize();
            for (int i = 0; i < STICKER_SIZE_VALUES.length; i++) {
                if (STICKER_SIZE_VALUES[i] == current) {
                    selected = i;
                    break;
                }
            }
            stickerSizeCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_STICKER_SIZE,
                    STICKER_SIZE_NAMES, STICKER_SIZE_VALUES, selected, null);
            stickerSizeCards.setOnSelected(index -> {
                org.telegram.messenger.PrimeTweaks.setInt(
                        org.telegram.messenger.PrimeTweaks.STICKER_SIZE, STICKER_SIZE_VALUES[index]);
                // The slider is the same setting seen another way, so it has to follow.
                if (stickerSizeSlider != null) {
                    stickerSizeSlider.setValue(STICKER_SIZE_VALUES[index]);
                }
                updateLivePreview();
            });
        }
        return stickerSizeCards;
    }

    private org.telegram.ui.Cells.PrimeShapeOptionsCell doubleTapCards() {
        if (doubleTapCards == null && getContext() != null) {
            final int current = Math.max(0, Math.min(DOUBLE_TAP_NAMES.length - 1,
                    org.telegram.messenger.PrimeTweaks.doubleTapAction()));
            doubleTapCards = new org.telegram.ui.Cells.PrimeShapeOptionsCell(getContext(),
                    org.telegram.ui.Cells.PrimeShapeOptionsCell.MODE_DOUBLE_TAP,
                    DOUBLE_TAP_NAMES, null, current, null);
            doubleTapCards.setOnSelected(index ->
                    org.telegram.messenger.PrimeTweaks.setInt(
                            org.telegram.messenger.PrimeTweaks.DOUBLE_TAP_ACTION, index));
        }
        return doubleTapCards;
    }

    private void showVpnWhitelistPicker() {
        if (getParentActivity() == null) {
            return;
        }
        // listInstalledVpnApps only finds an app that exports a real android.net.VpnService
        // component with that action declared - plenty of proprietary VPN clients don't, and the
        // picker used to come up "no VPN apps found" for someone who genuinely had one running.
        // Falling back to every launchable app, searchable, means picking the right one no longer
        // depends on that app's own manifest cooperating.
        java.util.List<android.content.pm.ApplicationInfo> apps =
                org.telegram.messenger.PrimeVpnGuard.listInstalledVpnApps(getParentActivity());
        if (apps.isEmpty()) {
            apps = org.telegram.messenger.PrimeVpnGuard.listAllInstalledApps(getParentActivity());
        }
        if (apps.isEmpty()) {
            android.widget.Toast.makeText(getContext(), "Не удалось получить список приложений", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }
        final android.content.pm.PackageManager pm = getParentActivity().getPackageManager();

        final LinearLayout root = new LinearLayout(getParentActivity());
        root.setOrientation(LinearLayout.VERTICAL);

        final org.telegram.ui.Components.EditTextBoldCursor search = new org.telegram.ui.Components.EditTextBoldCursor(getParentActivity());
        search.setHint("Поиск приложения");
        search.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 16);
        search.setTextColor(getThemedColor(Theme.key_dialogTextBlack));
        search.setHintTextColor(getThemedColor(Theme.key_dialogTextHint));
        search.setBackground(null);
        search.setSingleLine(true);
        search.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(8), AndroidUtilities.dp(16), AndroidUtilities.dp(8));
        root.addView(search, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        final LinearLayout list = new LinearLayout(getParentActivity());
        list.setOrientation(LinearLayout.VERTICAL);
        final android.widget.ScrollView scroll = new android.widget.ScrollView(getParentActivity());
        scroll.addView(list, LayoutHelper.createScroll(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP));
        // Hundreds of apps on a stock ROM would otherwise make this dialog taller than the
        // screen with no way to reach the buttons below it.
        root.addView(scroll, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, AndroidUtilities.dp(360)));

        final java.util.List<String> labels = new java.util.ArrayList<>();
        for (android.content.pm.ApplicationInfo app : apps) {
            final String packageName = app.packageName;
            final String label = String.valueOf(app.loadLabel(pm));
            labels.add(label.toLowerCase(java.util.Locale.ROOT));
            org.telegram.ui.Cells.CheckBoxCell cell = new org.telegram.ui.Cells.CheckBoxCell(getParentActivity(), 1, getResourceProvider());
            cell.setBackgroundDrawable(Theme.getSelectorDrawable(false));
            cell.setText(label, "", org.telegram.messenger.PrimeVpnGuard.isWhitelisted(packageName), false);
            cell.setPadding(LocaleController.isRTL ? AndroidUtilities.dp(16) : AndroidUtilities.dp(8), 0, LocaleController.isRTL ? AndroidUtilities.dp(8) : AndroidUtilities.dp(16), 0);
            cell.setOnClickListener(v -> {
                org.telegram.ui.Cells.CheckBoxCell c = (org.telegram.ui.Cells.CheckBoxCell) v;
                org.telegram.messenger.PrimeVpnGuard.toggleWhitelist(packageName);
                c.setChecked(org.telegram.messenger.PrimeVpnGuard.isWhitelisted(packageName), true);
            });
            list.addView(cell, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 48));
        }

        search.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                final String query = s.toString().toLowerCase(java.util.Locale.ROOT).trim();
                for (int i = 0; i < list.getChildCount(); i++) {
                    list.getChildAt(i).setVisibility(
                            query.isEmpty() || labels.get(i).contains(query) ? View.VISIBLE : View.GONE);
                }
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });

        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Не выключать прокси при этих приложениях");
        builder.setView(root);
        builder.setPositiveButton(LocaleController.getString(R.string.Done), (dialog, which) -> listView.adapter.update(true));
        showDialog(builder.create());
    }

    private void showCustomDnsDialog() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Свой DNS-сервер");
        builder.setMessage("Адрес DNS-over-HTTPS. Можно указать только имя хоста — «/dns-query» подставится само. Обычный DNS без шифрования не принимается: он свёл бы на нет весь смысл настройки.");

        final EditTextBoldCursor editText = new EditTextBoldCursor(getParentActivity());
        editText.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
        editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack));
        editText.setHintTextColor(Theme.getColor(Theme.key_dialogTextHint));
        editText.setHint("dns.example.com");
        editText.setCursorColor(Theme.getColor(Theme.key_dialogTextBlack));
        editText.setCursorSize(AndroidUtilities.dp(20));
        editText.setCursorWidth(1.5f);
        editText.setSingleLine(true);
        editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        editText.setBackgroundDrawable(Theme.createEditTextDrawable(getParentActivity(), true));
        editText.setPadding(0, AndroidUtilities.dp(4), 0, AndroidUtilities.dp(4));
        editText.setText(org.telegram.messenger.browser.PrimeDns.getCustomEndpoint());
        editText.setSelection(editText.getText().length());

        LinearLayout container = new LinearLayout(getParentActivity());
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(AndroidUtilities.dp(24), AndroidUtilities.dp(4), AndroidUtilities.dp(24), 0);
        container.addView(editText, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        builder.setView(container);
        builder.setPositiveButton(LocaleController.getString(R.string.OK), (dialog, which) -> {
            String value = editText.getText().toString();
            if (org.telegram.messenger.browser.PrimeDns.normalizeEndpoint(value) == null) {
                org.telegram.ui.Components.BulletinFactory.of(this)
                        .createErrorBulletin("Нужен адрес https://").show();
                return;
            }
            org.telegram.messenger.browser.PrimeDns.setCustomEndpoint(value);
            org.telegram.messenger.browser.PrimeDns.setPreset(org.telegram.messenger.browser.PrimeDns.PRESET_CUSTOM);
            listView.adapter.update(true);
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showEmergencyPinWarning() {
        if (getParentActivity() == null) {
            return;
        }
        final AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Аварийный PIN-код");
        builder.setMessage("Ввод этого PIN-кода вместо основного необратимо сотрёт данные аккаунта на этом устройстве и покажет вместо них безобидную заглушку. Отменить это будет нельзя. Продолжить настройку?");
        builder.setPositiveButton("Продолжить", (dialog, which) ->
                launchPinGate(org.telegram.ui.PrimePinGateActivity.EXTRA_SETUP_EMERGENCY));
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void launchPinGate(String extra) {
        if (getParentActivity() == null) {
            return;
        }
        android.content.Intent intent = new android.content.Intent(getParentActivity(), org.telegram.ui.PrimePinGateActivity.class);
        if (extra != null) {
            intent.putExtra(extra, true);
        }
        getParentActivity().startActivity(intent);
    }

    private static String primeDownloadBoostModeLabel(int ordinal) {
        switch (org.telegram.messenger.PrimeDownloadBoost.Mode.fromOrdinal(ordinal)) {
            case FASTER:
                return "Быстрее";
            case HYPER:
                return "Гипер";
            case ULTRA:
                return "Ультра";
            case DYNAMIC:
                return "Автоматически";
            case OFF:
            default:
                return "Стандарт";
        }
    }

    private org.telegram.ui.Cells.PrimeSliderCell downloadBoostSlider;

    private org.telegram.ui.Cells.PrimeSliderCell downloadBoostSlider() {
        if (downloadBoostSlider == null && getContext() != null) {
            downloadBoostSlider = new org.telegram.ui.Cells.PrimeSliderCell(getContext(),
                    "Ускорение загрузки", 0, 4, org.telegram.messenger.PrimeDownloadBoost.getMode().ordinal(), null);
            downloadBoostSlider.setFormatter(PrimeGramSettingsActivity::primeDownloadBoostModeLabel);
            downloadBoostSlider.setListener((value, stop) ->
                    org.telegram.messenger.PrimeDownloadBoost.setMode(org.telegram.messenger.PrimeDownloadBoost.Mode.fromOrdinal(value)));
        }
        return downloadBoostSlider;
    }

    // ---- choices shown in place (chips) instead of behind a dialog ---------------------------

    private static final org.telegram.messenger.PrimePinLockPolicy[] PIN_POLICIES = {
            org.telegram.messenger.PrimePinLockPolicy.ON_MINIMIZE,
            org.telegram.messenger.PrimePinLockPolicy.ON_SCREEN_LOCK,
            org.telegram.messenger.PrimePinLockPolicy.INACTIVITY_10M,
            org.telegram.messenger.PrimePinLockPolicy.INACTIVITY_60M,
            org.telegram.messenger.PrimePinLockPolicy.ON_START,
    };
    private static final String[] PIN_POLICY_CHIPS = {
            "При сворачивании", "При блокировке экрана", "Через 10 минут", "Через 60 минут", "Только при запуске"};

    private UItem primePinPolicyChips() {
        final org.telegram.messenger.PrimePinLockPolicy current = org.telegram.messenger.PrimePinSession.getLockPolicy();
        long mask = 0;
        for (int i = 0; i < PIN_POLICIES.length; i++) {
            if (PIN_POLICIES[i] == current) {
                mask = 1L << i;
            }
        }
        return org.telegram.ui.Components.primeui.PrimeChipsRow.Factory.of(ID_PIN_LOCK_POLICY,
                "Когда запрашивать PIN-код", PIN_POLICY_CHIPS, mask, index -> {
                    org.telegram.messenger.PrimePinSession.setLockPolicy(PIN_POLICIES[index]);
                    org.telegram.messenger.PrimePinSession.applyPolicyChange();
                    listView.adapter.update(true);
                });
    }

    private UItem primeAutoDeletePeriodChips() {
        final int[] hours = org.telegram.messenger.PrimeAutoDelete.PERIOD_OPTIONS_HOURS;
        final String[] labels = new String[hours.length];
        final int current = org.telegram.messenger.PrimeAutoDelete.getPeriodHours();
        long mask = 0;
        for (int i = 0; i < hours.length; i++) {
            labels[i] = LocaleController.formatTTLString(hours[i] * 3600);
            if (hours[i] == current) {
                mask = 1L << i;
            }
        }
        return org.telegram.ui.Components.primeui.PrimeChipsRow.Factory.of(ID_AUTO_DELETE_PERIOD,
                "Удалять через", labels, mask, index -> {
                    org.telegram.messenger.PrimeAutoDelete.setPeriodHours(hours[index]);
                    listView.adapter.update(true);
                });
    }

    private UItem primeWhisperLanguageChips() {
        final String current = org.telegram.messenger.PrimeWhisper.getLanguage();
        long mask = 0;
        for (int i = 0; i < WHISPER_LANGUAGE_CODES.length; i++) {
            if (WHISPER_LANGUAGE_CODES[i].equals(current == null ? "" : current)) {
                mask = 1L << i;
            }
        }
        return org.telegram.ui.Components.primeui.PrimeChipsRow.Factory.of(ID_WHISPER_LANGUAGE,
                "Язык записи", WHISPER_LANGUAGE_NAMES, mask, index -> {
                    org.telegram.messenger.PrimeWhisper.setLanguage(WHISPER_LANGUAGE_CODES[index]);
                    listView.adapter.update(true);
                });
    }

    private UItem primeDnsChips() {
        final String[] presets = org.telegram.messenger.browser.PrimeDns.PRESET_NAMES;
        final String[] labels = new String[presets.length + 1];
        for (int i = 0; i < presets.length; i++) {
            // The preset names carry a description after the dash; the chip only needs the name.
            final int dash = presets[i].indexOf(" — ");
            labels[i] = dash > 0 ? presets[i].substring(0, dash) : presets[i];
        }
        labels[presets.length] = "Свой адрес…";
        final int preset = org.telegram.messenger.browser.PrimeDns.getPreset();
        final long mask = preset == org.telegram.messenger.browser.PrimeDns.PRESET_CUSTOM
                ? 1L << presets.length
                : preset >= 0 && preset < presets.length ? 1L << preset : 0;
        return org.telegram.ui.Components.primeui.PrimeChipsRow.Factory.of(ID_DNS_PRESET,
                "DNS-сервер · " + org.telegram.messenger.browser.PrimeDns.currentName(), labels, mask, index -> {
                    if (index == presets.length) {
                        showCustomDnsDialog();
                    } else {
                        org.telegram.messenger.browser.PrimeDns.setPreset(index);
                        listView.adapter.update(true);
                    }
                });
    }

    private void showPhoneInputDialog() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
        builder.setTitle("Свой номер для показа");
        builder.setMessage("Введите текст, который будет показан вместо вашего номера. Оставьте пустым — тогда цифры просто скроются.");

        final EditTextBoldCursor editText = new EditTextBoldCursor(getParentActivity());
        editText.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
        editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack));
        editText.setHintTextColor(Theme.getColor(Theme.key_dialogTextHint));
        editText.setHint("+7 900 000-00-00");
        editText.setCursorColor(Theme.getColor(Theme.key_dialogTextBlack));
        editText.setCursorSize(AndroidUtilities.dp(20));
        editText.setCursorWidth(1.5f);
        editText.setSingleLine(true);
        // A visible underline: without a background the field reads as empty space.
        editText.setBackgroundDrawable(Theme.createEditTextDrawable(getParentActivity(), true));
        editText.setPadding(0, AndroidUtilities.dp(4), 0, AndroidUtilities.dp(4));
        editText.setText(org.telegram.messenger.PrimeGramPrivacy.getFakePhone());
        editText.setSelection(editText.getText().length());

        LinearLayout container = new LinearLayout(getParentActivity());
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(AndroidUtilities.dp(24), AndroidUtilities.dp(4), AndroidUtilities.dp(24), 0);
        container.addView(editText, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        builder.setView(container);
        builder.setPositiveButton(LocaleController.getString(R.string.OK), (dialog, which) -> {
            org.telegram.messenger.PrimeGramPrivacy.setFakePhone(editText.getText().toString());
            listView.adapter.update(true);
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void restartApp() {
        Activity activity = getParentActivity();
        if (activity == null) {
            return;
        }
        android.content.Intent intent = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
        if (intent == null) {
            return;
        }
        intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK | android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK);
        activity.startActivity(intent);
        Runtime.getRuntime().exit(0);
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        if (view instanceof org.telegram.ui.Components.primeui.PrimeCardRow) {
            // A long press on a quick tile opens where its setting lives.
            if (((org.telegram.ui.Components.primeui.PrimeCardRow) view).clickAt(x, y, true)) {
                view.performHapticFeedback(android.view.HapticFeedbackConstants.LONG_PRESS);
                return true;
            }
        }
        return false;
    }

    private void showNumberInputDialog(final int id, String title, String message, final int currentValue, final int defaultValue, final int min, final int max) {
        AlertDialog.Builder b = new AlertDialog.Builder(getContext(), getResourceProvider());
        b.setTitle(title);

        LinearLayout container = new LinearLayout(getContext());
        container.setOrientation(LinearLayout.VERTICAL);

        if (message != null) {
            TextView textView = new TextView(getContext());
            textView.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, getResourceProvider()));
            textView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);
            textView.setText(message);
            container.addView(textView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 24, 8, 24, 12));
        }

        final EditTextBoldCursor editText = new EditTextBoldCursor(getContext()) {
            @Override
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                super.onMeasure(widthMeasureSpec, MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(36), MeasureSpec.EXACTLY));
            }
        };
        editText.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
        editText.setText(String.valueOf(currentValue));
        editText.setSelection(editText.getText().length());
        editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, getResourceProvider()));
        editText.setHintColor(Theme.getColor(Theme.key_groupcreate_hintText, getResourceProvider()));
        editText.setSingleLine(true);
        editText.setFocusable(true);
        editText.setInputType(InputType.TYPE_CLASS_NUMBER);
        editText.setLineColors(Theme.getColor(Theme.key_windowBackgroundWhiteInputField, getResourceProvider()), Theme.getColor(Theme.key_windowBackgroundWhiteInputFieldActivated, getResourceProvider()), Theme.getColor(Theme.key_text_RedRegular, getResourceProvider()));
        editText.setBackgroundDrawable(null);
        editText.setPadding(0, 0, AndroidUtilities.dp(4), 0);

        container.addView(editText, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 24, 0, 24, 16));
        b.setView(container);
        b.setWidth(AndroidUtilities.dp(292));

        b.setPositiveButton("Сохранить", (di, w) -> {
            try {
                int val = Integer.parseInt(editText.getText().toString());
                if (val < min || val > max) {
                    AndroidUtilities.shakeView(editText);
                    return;
                }
                saveLimit(id, val);
            } catch (Exception e) {
                AndroidUtilities.shakeView(editText);
            }
        });

        b.setNegativeButton("Отмена", null);
        b.setNeutralButton("Сбросить", (di, w) -> {
            saveLimit(id, defaultValue);
        });

        AlertDialog dialog = b.create();
        showDialog(dialog);
        editText.requestFocus();
        AndroidUtilities.showKeyboard(editText);
    }

    private void saveLimit(int id, int value) {
        MessagesController messagesController = MessagesController.getInstance(currentAccount);
        SharedPreferences.Editor editor = messagesController.getMainSettings().edit();

        if (id == ID_LIMIT_FOLDERS) {
            editor.putInt("dialogFiltersLimitPremium", value);
        } else if (id == ID_LIMIT_PINNED_FOLDER) {
            editor.putInt("dialogFiltersPinnedLimitPremium", value);
        } else if (id == ID_LIMIT_PINNED_SAVED) {
            editor.putInt("savedDialogsPinnedLimitPremium", value);
        } else if (id == ID_LIMIT_CHANNELS) {
            editor.putInt("channelsLimitPremium", value);
        } else if (id == ID_LIMIT_GIFS) {
            editor.putInt("savedGifsLimitPremium", value);
        } else if (id == ID_LIMIT_STICKERS) {
            editor.putInt("stickersFavedLimitPremium", value);
        } else if (id == ID_LIMIT_RECENT_STICKERS) {
            messagesController.maxRecentStickersCount = value;
            // Kept in the global settings, not the per-account ones: the trimming happens in
            // MediaDataController for every account, and MessagesController re-reads it there.
            MessagesController.getGlobalMainSettings().edit()
                    .putInt(MessagesController.PRIME_RECENT_STICKERS_KEY, value).apply();
        } else if (id == ID_LIMIT_CHATS_IN_FOLDER) {
            editor.putInt("dialogFiltersChatsLimitPremium", value);
        } else if (id == ID_LIMIT_PUBLIC_LINKS) {
            editor.putInt("publicLinksLimitPremium", value);
        } else if (id == ID_LIMIT_CAPTION) {
            editor.putInt("captionLengthLimitPremium", value);
        } else if (id == ID_LIMIT_ABOUT) {
            editor.putInt("aboutLengthLimitPremium", value);
        }

        editor.apply();
        messagesController.config.load(messagesController.getMainSettings());
        if (listView != null && listView.adapter != null) {
            listView.adapter.update(true);
        }
    }
}
