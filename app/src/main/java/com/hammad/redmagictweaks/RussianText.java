package com.hammad.redmagictweaks;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Map;

/** Central Russian translations for text assembled in Java. */
public final class RussianText {
    private RussianText() {}
    private static final Map<String,String> TEXT = new HashMap<>();
    static {
        String[][] pairs = {
            {"Looks","Внешний вид"},{"Settings","Настройки"},{"More","Дополнительно"},
            {"Status bar","Строка состояния"},{"Quick panel","Панель быстрых настроек"},{"Notifications","Уведомления"},
            {"Lock screen & AOD","Экран блокировки и AOD"},{"Fingerprint","Отпечаток пальца"},{"Volume & power","Звук и питание"},
            {"Charging & battery","Зарядка и батарея"},{"Display & performance","Экран и производительность"},
            {"Home, drawer & recents","Главный экран, меню приложений и недавние"},{"Gaming","Игры"},
            {"Fonts, themes & boot","Шрифты, темы и загрузка"},{"System & apps","Система и приложения"},{"Advanced","Дополнительно"},
            {"One UI 8 look, stock look and your saved layouts","Оформление One UI 8, стандартный вид и сохранённые макеты"},
            {"Clock, battery, icons and network speed","Часы, батарея, значки и скорость сети"},
            {"Control Center, tiles and sliders","Центр управления, плитки и ползунки"},
            {"Card look, heads-up and what stays after unlock","Вид карточек, всплывающие уведомления и отображение после разблокировки"},
            {"One UI clock, widgets and always-on display","Часы One UI, виджеты и постоянно включённый экран"},
            {"Unlock animation, icon and collab styles","Анимация разблокировки, значок и тематические стили"},
            {"Volume panel, power menu and volume limits","Панель громкости, меню питания и ограничения громкости"},
            {"Charging animation, readouts and battery options","Анимация зарядки, показатели и параметры батареи"},
            {"Refresh rate, screen timeout and small windows","Частота обновления, тайм-аут экрана и плавающие окна"},
            {"Recent apps styles, paged drawer, folders and grid","Вид недавних приложений, страницы меню, папки и сетка"},
            {"Game Space, key mapping, fan light","Game Space, назначение клавиш и подсветка вентилятора"},
            {"System UI font, boot animation, Theme Store","Шрифт System UI, анимация загрузки и магазин тем"},
            {"Settings, gestures, connections and app extras","Настройки, жесты, подключения и дополнительные функции приложений"},
            {"Use with care","Используйте с осторожностью"},
            {"Clock","Часы"},{"Battery","Батарея"},{"Icons","Значки"},{"Hide icons","Скрыть значки"},
            {"Network speed","Скорость сети"},{"Notification icons","Значки уведомлений"},{"Height and margins","Высота и отступы"},
            {"Control Center","Центр управления"},{"One UI 8 layout","Макет One UI 8"},{"Header","Заголовок"},
            {"Classic panel","Классическая панель"},{"Brightness","Яркость"},{"Tile look","Вид плиток"},
            {"Cards","Карточки"},{"Behaviour","Поведение"},{"One UI clock","Часы One UI"},
            {"Clock and date colours","Цвет часов и даты"},{"Video wallpaper","Видеообои"},{"Lock screen","Экран блокировки"},
            {"Always-on display","Постоянно включённый экран"},{"AOD clock and lines","Часы и линии AOD"},
            {"AOD notifications","Уведомления AOD"},{"Stock clock and date","Стандартные часы и дата"},
            {"Unlock animation","Анимация разблокировки"},{"Fingerprint icon","Значок отпечатка"},
            {"Collaboration styles","Тематические стили"},{"Unlocking","Разблокировка"},
            {"Volume panel","Панель громкости"},{"Volume","Громкость"},{"One UI 8 power menu","Меню питания One UI 8"},
            {"Power","Питание"},{"Charging animation","Анимация зарядки"},{"Lock screen readout","Показатели на экране блокировки"},
            {"Battery app","Приложение батареи"},{"Refresh rate","Частота обновления"},{"Screen","Экран"},{"Windows","Окна"},
            {"Recent apps","Недавние приложения"},{"App drawer","Меню приложений"},{"Drawer folders","Папки меню приложений"},
            {"App icons","Значки приложений"},{"Home screen","Главный экран"},{"Game Space","Game Space"},
            {"Controls and lights","Управление и подсветка"},{"Magic Voice","Magic Voice"},{"Fonts","Шрифты"},
            {"Boot animation","Анимация загрузки"},{"Themes","Темы"},{"Settings app","Настройки"},{"Gestures","Жесты"},
            {"Connections","Подключения"},{"Apps","Приложения"},{"Privacy and system","Конфиденциальность и система"},
            {"Game Assist in every app","Game Assist в любом приложении"},
            {"Shoulder keys, plugins and the in-game panel work in any app, not just whitelisted games. Restart Game Assist after changing.","Боковые клавиши, плагины и игровая панель работают в любом приложении, а не только в играх из белого списка. После изменения перезапустите Game Assist."},
            {"Macros and combos in any game","Макросы и комбинации в любой игре"},
            {"Removes the macro / one-key combo blacklist.","Убирает чёрный список для макросов и комбинаций клавиш."},
            {"All plugins in unsupported games (experimental)","Все плагины в неподдерживаемых играх (экспериментально)"},
            {"Forces Game Space / Game Assist plugin eligibility checks on and adds plugin IDs discovered from the firmware PluginConfig catalogue to the in-game plugin list, including the Equalizer. Plugin availability still depends on the plugin being installed in this ROM. Restart Game Space and Game Assist after changing.","Принудительно разрешает проверку доступности плагинов Game Space / Game Assist и добавляет в игровой список идентификаторы, обнаруженные в каталоге PluginConfig прошивки, включая эквалайзер. Плагин будет доступен, только если он установлен в этой прошивке. После изменения перезапустите Game Space и Game Assist."},
            {"Combo playback speed control","Управление скоростью воспроизведения комбинаций"},
            {"Enables the hidden playback-speed option for recorded combos.","Включает скрытую настройку скорости воспроизведения записанных комбинаций."},
            {"Trigger-key linkage everywhere","Связь с триггерными клавишами во всех играх"},
            {"Shoulder-trigger key mapping is never disabled per game.","Назначение боковых триггеров больше не отключается отдельно для каждой игры."},
            {"Superior picture quality in Balance mode","Повышенное качество изображения в сбалансированном режиме"},
            {"Lets Super Resolution / superior picture quality be enabled while in Balance or Power-saving mode instead of demanding Rise mode.","Позволяет включать Super Resolution и улучшенное качество изображения в сбалансированном режиме или режиме энергосбережения без перехода в Rise."},
            {"Super Resolution with Diablo mode","Super Resolution вместе с режимом Diablo"},
            {"Lets Super Resolution stay on while Diablo (extreme) performance mode is active, and stops auto-disable.","Позволяет Super Resolution оставаться включённым в режиме производительности Diablo и отключает автоматическое выключение."},
            {"Skip Diablo confirmation dialogs","Пропускать подтверждения Diablo"},
            {"Toggling Diablo mode applies immediately without the warning pop-up.","Режим Diablo включается сразу, без предупреждающего окна."},
            {"RedMagic Time in Diablo mode","RedMagic Time в режиме Diablo"},
            {"AI trigger reaction speed","Скорость реакции AI-триггеров"},
            {"Shortens template-scan, click and cooldown delays of Game Lab AI triggers. A typed value is how many times faster (1 = stock).","Сокращает задержки сканирования шаблонов, нажатий и перезарядки AI-триггеров Game Lab. Введённое значение задаёт ускорение (1 = стандартная скорость)."},
            {"Record Red Magic Moments anywhere","Запись Red Magic Moments в любом режиме"},
            {"Removes the abnormal-state abort so recording works in any mode.","Отключает прерывание записи при нестандартном состоянии, чтобы запись работала в любом режиме."},
            {"Full screen for every game","Полноэкранный режим для всех игр"},{"Game view","Режим отображения игры"},
            {"Stretch only the game (experimental)","Растягивать только изображение игры (экспериментально)"},
            {"Game Space ratio fills the screen","Растягивать выбранное соотношение Game Space на весь экран"},
            {"Custom Free display ratio","Своё соотношение сторон свободного экрана"},{"Stretch strength","Сила растяжения"},
            {"Game view per game…","Режим отображения для каждой игры…"},
            {"Extra boost while a game loads (experimental)","Дополнительное ускорение при загрузке игры (экспериментально)"},
            {"Boost only these games…","Ускорять только выбранные игры…"},
            {"Lighter Game Assist at game start (experimental)","Облегчённый запуск Game Assist (экспериментально)"},
            {"Welcome","Добро пожаловать"},{"Turn it on in LSPosed","Включите модуль в LSPosed"},
            {"Copy scope","Копировать список области действия"},{"Scope list copied","Список области действия скопирован"},
            {"Module is active","Модуль активен"},{"Not active yet","Пока не активен"},
            {"Reboot once","Перезагрузите устройство один раз"},{"Reboot now","Перезагрузить сейчас"},
            {"Pick a starting look","Выберите начальное оформление"},{"One UI 8 look","Оформление One UI 8"},
            {"Stock RedMagic","Стандартное оформление RedMagic"},{"About","О приложении"},{"Links","Ссылки"},
            {"Credits","Авторы и благодарности"},{"Source code","Исходный код"},
            {"Report a problem","Сообщить о проблеме"},{"Open-source licences","Лицензии открытого ПО"},
            {"Copied","Скопировано"},{"Logging on","Запись журнала включена"},{"Logging off","Запись журнала выключена"},
            {"Nothing to share","Нет данных для отправки"},{"Nothing to save","Нет данных для сохранения"},
            {"Can't share the log: ","Не удалось отправить журнал: "},{"Can't save the log: ","Не удалось сохранить журнал: "},
            {"Saved Download/","Сохранено в Download/"},{"Advanced: fine-tuning and the Advanced category are shown","Расширенный режим: доступны точные настройки и категория «Дополнительно»"},
            {"Simple: fine-tuning is hidden","Простой режим: точные настройки скрыты"},{"NEW badges","Метки NEW"},
            {"Mark all as seen","Отметить все как просмотренные"},{"Every NEW badge is cleared","Все метки NEW удалены"},
            {"Detailed mode: every setting shows what it does","Подробный режим: описание каждой настройки отображается"},
            {"Compact mode: tap (i) for what a setting does","Компактный режим: нажмите (i), чтобы узнать о настройке"},
            {"Done","Готово"},{"Go","Выполнить"},{"Apply","Применить"},{"Saved layouts","Сохранённые макеты"},
            {"Nothing matches. Try another word, or turn on “Show advanced settings” in the menu.","Ничего не найдено. Попробуйте другое слово или включите «Показывать расширенные настройки» в меню."}
        };
        for (String[] p : pairs) TEXT.put(p[0], p[1]);

        String[][] featureLabels = {
            {"Status bar height","Высота строки состояния"},{"Clock size","Размер часов"},{"Status icon size","Размер значков строки состояния"},
            {"Battery size","Размер значка батареи"},{"Battery shape","Форма значка батареи"},{"Readable number in the stock battery","Читаемое число в стандартном значке батареи"},
            {"Notification icon size","Размер значков уведомлений"},{"Network speed text size","Размер текста скорости сети"},
            {"Status bar side margins","Боковые отступы строки состояния"},{"Seconds in the status bar clock","Секунды в часах строки состояния"},
            {"Status bar clock format","Формат часов строки состояния"},{"Battery icon style","Стиль значка батареи"},
            {"Battery readout in the status bar","Показатели батареи в строке состояния"},{"Battery readout position","Положение показателей батареи"},
            {"Battery readout refresh","Обновление показателей батареи"},{"Always show network speed","Всегда показывать скорость сети"},
            {"Network speed refreshes every second","Обновлять скорость сети каждую секунду"},{"Network speed style","Стиль отображения скорости сети"},
            {"Network speed colour","Цвет скорости сети"},{"Network speed nudge left / right","Смещение скорости сети влево / вправо"},
            {"Network speed nudge up / down","Смещение скорости сети вверх / вниз"},{"Hide VPN icon","Скрыть значок VPN"},
            {"Hide NFC icon","Скрыть значок NFC"},{"Hide alarm icon","Скрыть значок будильника"},
            {"Hide vibrate / Do-not-disturb icons","Скрыть значки вибрации / «Не беспокоить»"},{"Hide headset icon","Скрыть значок гарнитуры"},
            {"Hide HD / VoLTE / VoWiFi icon","Скрыть значок HD / VoLTE / VoWiFi"},{"Hide cellular signal icon","Скрыть значок сотового сигнала"},
            {"Hide Wi-Fi icon","Скрыть значок Wi-Fi"},{"Hide Bluetooth icon","Скрыть значок Bluetooth"},
            {"Hide hotspot icon","Скрыть значок точки доступа"},{"Hide location icon","Скрыть значок геолокации"},
            {"Hide cast / screen-mirroring icon","Скрыть значок трансляции / дублирования экрана"},{"Hide rotation-lock icon","Скрыть значок блокировки поворота"},
            {"Hide data-saver icon","Скрыть значок экономии трафика"},{"Hide Ethernet icon","Скрыть значок Ethernet"},
            {"Hide keyboard / input-method icon","Скрыть значок клавиатуры / метода ввода"},{"Hide work-profile icon","Скрыть значок рабочего профиля"},
            {"Hide camera / microphone / sensors-off icons","Скрыть значки отключения камеры / микрофона / датчиков"},
            {"Original notification icons","Стандартные значки уведомлений"},{"Carrier name in Quick Settings","Название оператора в быстрых настройках"},
            {"Search button in Quick Settings","Кнопка поиска в быстрых настройках"},{"No high-volume warning dialog","Без предупреждения о высокой громкости"},
            {"No vibration on volume-key long press","Без вибрации при долгом нажатии клавиши громкости"},
            {"Show clipboard overlay","Показывать окно буфера обмена"},{"Auto-allow USB debugging","Автоматически разрешать отладку по USB"},
            {"Hide one-handed mode hint","Скрыть подсказку режима одной руки"},
            {"Small tiles per row (portrait)","Маленьких плиток в строке (портретная ориентация)"},
            {"Maximum rows per page (portrait)","Максимум строк на странице (портретная ориентация)"},
            {"Small tiles per row (landscape)","Маленьких плиток в строке (альбомная ориентация)"},
            {"Maximum rows per page (landscape)","Максимум строк на странице (альбомная ориентация)"},
            {"Large tile arrangement","Расположение больших плиток"},{"Small tile labels","Подписи маленьких плиток"},
            {"Label line limit","Ограничение строк подписи"},{"Brightness slider placement","Положение ползунка яркости"},
            {"Hide the sun icons next to the brightness slider","Скрыть значки солнца рядом с ползунком яркости"},
            {"Small tile shape","Форма маленьких плиток"},{"Large tile shape","Форма больших плиток"},
            {"Tile finish","Оформление плиток"},{"Colour of tiles that are on","Цвет включённых плиток"},
            {"Brightness slider style","Стиль ползунка яркости"},{"Brightness & volume bar colour","Цвет полос яркости и громкости"},
            {"Split shade (Control Center)","Раздельная шторка (Центр управления)"},
            {"Control Center tiles per row","Плиток Центра управления в строке"},
            {"Control Center: space between round tiles","Центр управления: расстояние между круглыми плитками"},
            {"Control Center volume slider style","Стиль ползунка громкости в Центре управления"},
            {"Control Center: brightness & volume position","Центр управления: положение яркости и громкости"},
            {"Control Center: horizontal bar thickness","Центр управления: толщина горизонтальных полос"},
            {"Control Center layout","Макет Центра управления"},
            {"One UI 8 layout: keep the big clock and date","Макет One UI 8: оставить большие часы и дату"},
            {"One UI 8 layout: stock header buttons","Макет One UI 8: стандартные кнопки заголовка"},
            {"One UI 8 layout: hide the media card","Макет One UI 8: скрыть карточку мультимедиа"},
            {"One UI 8 layout: hide the shortcut pills","Макет One UI 8: скрыть кнопки быстрого доступа"},
            {"Control Center: hide the search button","Центр управления: скрыть кнопку поиска"},
            {"Control Center: hide the edit button","Центр управления: скрыть кнопку редактирования"},
            {"Control Center: hide the user avatar","Центр управления: скрыть аватар пользователя"},
            {"Control Center: hide the power button","Центр управления: скрыть кнопку питания"},
            {"Control Center: hide the settings button","Центр управления: скрыть кнопку настроек"},
            {"Control Center: hide the date","Центр управления: скрыть дату"},
            {"One UI clock","Часы One UI"},{"One UI clock face","Циферблат часов One UI"},{"One UI clock size","Размер часов One UI"},
            {"One UI widget tiles","Плитки виджетов One UI"},{"One UI shortcut buttons","Кнопки быстрого доступа One UI"},
            {"One UI clock position","Положение часов One UI"},{"Lock screen video…","Видео на экране блокировки…"},
            {"Play the lock screen video","Воспроизводить видео на экране блокировки"},{"When the video plays","Когда воспроизводить видео"},
            {"At the end of the clip","По окончании ролика"},{"Play the video's sound","Воспроизводить звук видео"},
            {"Video fit","Масштабирование видео"},{"Hide status bar on lock screen","Скрыть строку состояния на экране блокировки"},
            {"Keep notifications after unlocking","Оставлять уведомления после разблокировки"},
            {"Double-tap lock screen to sleep","Двойное касание экрана блокировки выключает экран"},
            {"Double-tap status bar to sleep","Двойное касание строки состояния выключает экран"},
            {"Hide the unlock hint text","Скрыть подсказку разблокировки"},{"Charging readout on lock screen","Показатели зарядки на экране блокировки"},
            {"Charging readout refresh","Обновление показателей зарядки"},{"Seconds on the Always-on display","Секунды на постоянно включённом экране"},
            {"Always show date & time on AOD","Всегда показывать дату и время на AOD"},
            {"Lock screen clock colour","Цвет часов экрана блокировки"},{"Lock screen date colour","Цвет даты на экране блокировки"},
            {"Hide the lock screen clock","Скрыть часы экрана блокировки"},{"Lock screen clock size","Размер часов экрана блокировки"},
            {"Lock screen clock opacity","Непрозрачность часов экрана блокировки"},{"Clock horizontal nudge","Горизонтальное смещение часов"},
            {"Clock vertical nudge","Вертикальное смещение часов"},{"Clock rotation","Поворот часов"},
            {"Hide the lock screen date","Скрыть дату на экране блокировки"},{"Lock screen date size","Размер даты на экране блокировки"},
            {"Lock screen date opacity","Непрозрачность даты на экране блокировки"},{"Date horizontal nudge","Горизонтальное смещение даты"},
            {"Date vertical nudge","Вертикальное смещение даты"},{"Date rotation","Поворот даты"},
            {"Hide the weather widget","Скрыть виджет погоды"},{"Hide the alarm widget","Скрыть виджет будильника"},
            {"Hide the battery widget","Скрыть виджет батареи"},
            {"AOD brightness","Яркость AOD"},{"Tap-to-show time","Показывать время касанием"},{"Low-battery cut-off","Отключение при низком заряде"},
            {"Keep the AOD in super power saving","Оставлять AOD в режиме суперэкономии энергии"},
            {"Burn-in shift","Смещение для защиты от выгорания"},{"Fade in and out","Плавное появление и исчезновение"},
            {"Battery on AOD","Батарея на AOD"},{"Notification icons on AOD","Значки уведомлений на AOD"},
            {"Lunar date on AOD","Лунная дата на AOD"},{"How many notification icons","Количество значков уведомлений"},
            {"Notification icon size","Размер значков уведомлений"},{"Colour app icons on AOD","Цветные значки приложений на AOD"},
            {"One UI clock on the AOD","Часы One UI на AOD"},{"One UI AOD clock face","Циферблат часов One UI на AOD"},
            {"One UI AOD clock size","Размер часов One UI на AOD"},{"AOD clock colour","Цвет часов AOD"},
            {"AOD clock size","Размер часов AOD"},{"AOD clock position","Положение часов AOD"},
            {"Small window for every app","Плавающее окно для любого приложения"},{"No 3-window limit","Без ограничения в три окна"},
            {"Ignore apps' fixed orientation","Игнорировать фиксированную ориентацию приложений"},
            {"Phantom-process limit off","Отключить ограничение фоновых процессов"},
            {"Hide 'displaying over other apps' notification","Скрыть уведомление «Поверх других приложений»"},
            {"Screenshots in protected apps","Скриншоты в защищённых приложениях"},
            {"Airplane mode keeps Wi-Fi on","Wi-Fi остаётся включённым в режиме полёта"},
            {"Airplane mode keeps Bluetooth on","Bluetooth остаётся включённым в режиме полёта"},
            {"No 'safe volume' warning","Без предупреждения о безопасной громкости"},
            {"Adjust volume under Do Not Disturb","Регулировать громкость в режиме «Не беспокоить»"},
            {"No 72-hour password re-prompt","Не запрашивать пароль повторно каждые 72 часа"},
            {"Block ZTE telemetry","Блокировать телеметрию ZTE"},
            {"No thermal throttling of refresh rate / effects","Не снижать частоту обновления / эффекты из-за температуры"},
            {"Screen never turns off","Экран не выключается автоматически"},
            {"Long-press power opens assistant","Долгое нажатие кнопки питания открывает ассистента"},
            {"Allow touches through overlays","Разрешить касания сквозь наложения"},
            {"Auto refresh rate goes up to 165 Hz","Автоматическая частота обновления до 165 Гц"},
            {"Force refresh rate in every app","Принудительная частота обновления во всех приложениях"},
            {"…but 60 Hz in video apps","…но 60 Гц в видеоприложениях"},
            {"Volume boost past maximum","Усиление громкости выше максимума"},
            {"Google apps: international mode (Quick Share)","Приложения Google: международный режим (Quick Share)"},
            {"Silent notifications while unlocked","Беззвучные уведомления при разблокированном экране"},
            {"Stock","Стандартно"},{"Off","Выкл."},{"On","Вкл."},{"Auto","Авто"},{"Icon only","Только значок"},
            {"Percent inside the icon","Процент внутри значка"},{"Percent next to the icon","Процент рядом со значком"},
            {"Percent only (no icon)","Только процент (без значка)"},{"Hide battery completely","Полностью скрыть батарею"},
            {"Temperature","Температура"},{"Current","Ток"},{"Power","Мощность"},
            {"Temperature + power","Температура + мощность"},{"Temperature + current + power","Температура + ток + мощность"},
            {"White","Белый"},{"Black","Чёрный"},{"Red","Красный"},{"Orange","Оранжевый"},{"Amber","Янтарный"},
            {"Green","Зелёный"},{"Teal","Бирюзовый"},{"Cyan","Голубой"},{"Blue","Синий"},{"Purple","Фиолетовый"},{"Pink","Розовый"}
        };
        for (String[] p : featureLabels) TEXT.put(p[0], p[1]);

        String[][] moreFeatureLabels = {
            {"Clock font","Шрифт часов"},{"Bold clock","Жирные часы"},{"Italic clock","Курсивные часы"},
            {"Clock colour","Цвет часов"},{"Clock size","Размер часов"},{"Letter spacing","Межбуквенный интервал"},
            {"Date next to the clock","Дата рядом с часами"},{"Date position","Положение даты"},{"Date separator","Разделитель даты"},
            {"Date letter case","Регистр букв даты"},{"Nudge sideways","Смещение по горизонтали"},{"Nudge up / down","Смещение вверх / вниз"},
            {"Hide the status bar clock","Скрыть часы строки состояния"},{"Status bar battery icon","Значок батареи в строке состояния"},
            {"Level inside the custom battery icon","Уровень заряда внутри пользовательского значка батареи"},
            {"Hide the charging symbol","Скрыть символ зарядки"},{"Battery icon size","Размер значка батареи"},
            {"System UI font","Шрифт System UI"},{"Lock screen clock font","Шрифт часов экрана блокировки"},
            {"Import a clock font file…","Импортировать файл шрифта часов…"},
            {"Gestures: double-tap to sleep","Жесты: двойное касание для выключения экрана"},
            {"Gestures: raise to wake","Жесты: поднять для включения экрана"},
            {"Gestures: swipe up for split screen","Жесты: провести вверх для разделения экрана"},
            {"Gestures: off-screen letter gestures","Жесты букв на выключенном экране"},
            {"Gestures: three-finger area screenshot","Жесты: снимок области тремя пальцами"},
            {"Gestures: pocket mode","Жесты: режим в кармане"},{"Gestures: shake for flashlight","Жесты: встряхнуть для включения фонарика"},
            {"Gestures: motion for calls and alarms","Жесты движения для звонков и будильников"},
            {"Battery: ultra power saving mode","Батарея: режим ультраэкономии энергии"},
            {"Battery: refresh-rate options in power saving","Батарея: параметры частоты обновления в режиме энергосбережения"},
            {"Battery: charge separation switch","Батарея: переключатель разделения зарядки"},
            {"Battery: charge separation up to 100 %","Батарея: разделение зарядки до 100 %"},
            {"Battery: long-charging reminder switch","Батарея: напоминание о длительной зарядке"},
            {"Battery: remaining-time estimate","Батарея: оценка оставшегося времени"},
            {"Battery: 5G power saving menu","Батарея: меню энергосбережения 5G"},
            {"Battery: battery health page","Батарея: страница состояния аккумулятора"},
            {"Key mapping: shoulder-trigger continuous click","Назначение клавиш: непрерывное нажатие бокового триггера"},
            {"Key mapping: X-Gravity gamepad options","Назначение клавиш: параметры геймпада X-Gravity"},
            {"Lights: fan light settings","Подсветка: настройки подсветки вентилятора"},
            {"Lights: new light protocol","Подсветка: новый протокол подсветки"},
            {"Phone Manager: no ads","Диспетчер телефона: без рекламы"},
            {"Phone Manager: allow landscape","Диспетчер телефона: разрешить альбомную ориентацию"},
            {"Magic Voice: allow in phone calls","Magic Voice: разрешить во время телефонных звонков"},
            {"Screen cast: high FPS PC mirror","Трансляция экрана: высокая частота кадров при зеркалировании на ПК"},
            {"NFC: no tap sound","NFC: отключить звук касания"},{"NFC: read tags with the screen off / locked","NFC: считывать метки при выключенном / заблокированном экране"},
            {"App cloning: clone any app","Клонирование приложений: клонировать любое приложение"},
            {"App cloning: no clone-count limit","Клонирование приложений: без ограничения количества копий"},
            {"Screen cast: show every projection option","Трансляция экрана: показать все параметры проекции"},
            {"Custom fingerprint animation","Пользовательская анимация отпечатка пальца"},
            {"Animation set","Набор анимации"},{"Animation size","Размер анимации"},
            {"Import custom fingerprint frames…","Импортировать кадры анимации отпечатка…"},
            {"Custom idle fingerprint icon","Пользовательский значок отпечатка в режиме ожидания"},
            {"Icon style","Стиль значка"},{"Icon colour","Цвет значка"},{"Icon size","Размер значка"},
            {"Icon opacity","Непрозрачность значка"},{"Icon nudge left / right","Смещение значка влево / вправо"},
            {"Icon nudge up / down","Смещение значка вверх / вниз"},{"Hide fingerprint icon","Скрыть значок отпечатка пальца"},
            {"Icon pack","Пакет значков"},{"Wi-Fi icon style","Стиль значка Wi-Fi"},{"Mobile signal style","Стиль индикатора мобильной сети"},
            {"Status icon colour","Цвет значков строки состояния"},{"System icon size","Размер системных значков"},
            {"System icon opacity","Непрозрачность системных значков"},{"Nudge system icons sideways","Смещение системных значков по горизонтали"},
            {"Nudge system icons up / down","Смещение системных значков вверх / вниз"},
            {"Hide all system status icons","Скрыть все системные значки строки состояния"},
            {"Notification icon opacity","Непрозрачность значков уведомлений"},{"Hide notification icons","Скрыть значки уведомлений"},
            {"Hide cooling-fan icon","Скрыть значок вентилятора охлаждения"},
            {"Hide liquid-cooling icon","Скрыть значок жидкостного охлаждения"},
            {"Hide refresh-rate icon","Скрыть значок частоты обновления"}
        };
        for (String[] p : moreFeatureLabels) TEXT.put(p[0], p[1]);

        String[][] finalFeatureLabels = {
            {"Boot animation","Анимация загрузки"},{"Import your own boot animation…","Импортировать собственную анимацию загрузки…"},
            {"Status / restore stock","Состояние / восстановить стандартное"},
            {"Recent apps style","Стиль меню недавних приложений"},{"Icon and name above the cards","Значок и название над карточками"},
            {"Close all button","Кнопка «Закрыть все»"},{"Card corners","Скругление углов карточек"},{"Card size","Размер карточек"},
            {"Show hidden developer options","Показывать скрытые параметры разработчика"},
            {"Screen timeout 30 minutes / never","Тайм-аут экрана: 30 минут / никогда"},
            {"Default USB mode","Режим USB по умолчанию"},{"Hide the USB mode pop-up","Скрыть всплывающее окно режима USB"},
            {"Enable ADB install without account check","Разрешить установку через ADB без проверки аккаунта"},
            {"Show preferred network type","Показывать предпочтительный тип сети"},
            {"Allow any launcher as default home","Разрешить любой лаунчер в качестве главного экрана"},
            {"Notification card finish","Оформление карточек уведомлений"},{"Notification card opacity","Непрозрачность карточек уведомлений"},
            {"Notification card corners","Скругление карточек уведомлений"},{"Notification card tint","Оттенок карточек уведомлений"},
            {"Space between notification cards","Расстояние между карточками уведомлений"},
            {"Notification card side margin","Боковые отступы карточек уведомлений"},
            {"No automatic heads-up pop-ups","Не показывать автоматические всплывающие уведомления"},
            {"Show the hidden-notification count","Показывать количество скрытых уведомлений"},
            {"Notification icons in the status bar","Значки уведомлений в строке состояния"},
            {"One UI 8 volume panel","Панель громкости One UI 8"},{"Panel width","Ширина панели"},
            {"Panel height","Высота панели"},{"Panel position","Положение панели"},{"Panel side","Сторона панели"},
            {"Distance from the edge","Расстояние от края"},{"Hide after","Скрывать через"},
            {"Bar shape","Форма полосы"},{"Bar colour","Цвет полосы"},{"Bar background","Фон полосы"},
            {"Speaker icon","Значок динамика"},{"Show the volume level","Показывать уровень громкости"},
            {"One UI 8 power menu","Меню питания One UI 8"},{"Button size","Размер кнопок"},
            {"Button shape","Форма кнопок"},{"Button colours","Цвета кнопок"},{"Button names","Названия кнопок"},
            {"Power menu position","Положение меню питания"},{"Power menu layout","Макет меню питания"},
            {"Power menu background dim","Затемнение фона меню питания"},{"Volume slider style","Стиль ползунка громкости"},
            {"Power menu button finish","Оформление кнопок меню питания"},
            {"Show all collaboration packs","Показывать все тематические наборы"},
            {"Collaboration packs to merge","Тематические наборы для объединения"},
            {"Fetch other models' pack files from the server","Загружать файлы наборов других моделей с сервера"},
            {"Download without ZTE / nubia account","Загружать без аккаунта ZTE / nubia"},
            {"Horizontal paged app drawer","Горизонтальное постраничное меню приложений"},
            {"Rows per drawer page","Строк на странице меню приложений"},
            {"Page dots in the app drawer","Индикатор страниц в меню приложений"},
            {"Custom drawer layout (One UI style)","Настраиваемый макет меню приложений (стиль One UI)"},
            {"Fixed drawer slots (One UI)","Фиксированные ячейки меню приложений (One UI)"},
            {"Gap between drawer pages","Расстояние между страницами меню приложений"},
            {"Drawer search bar position","Положение строки поиска в меню приложений"},
            {"Hide the drawer search bar","Скрыть строку поиска в меню приложений"},
            {"Hide the drawer ⋮ button","Скрыть кнопку ⋮ в меню приложений"},
            {"Drawer label size","Размер подписей в меню приложений"},
            {"Drawer folder shape","Форма папок меню приложений"},{"Drawer folder colour","Цвет папок меню приложений"},
            {"Drawer folder opacity","Непрозрачность папок меню приложений"},
            {"Mini icons inside drawer folders","Мини-значки внутри папок меню приложений"},
            {"Drawer folder name","Название папки меню приложений"},{"Opened folder style","Стиль открытой папки"},
            {"Opened folder background","Фон открытой папки"},{"Opened folder corners","Скругление открытой папки"},
            {"Opened folder columns","Столбцы в открытой папке"},{"Hide app names in opened folders","Скрыть названия приложений в открытых папках"},
            {"Hide A–Z fast scroller","Скрыть алфавитный ползунок A–Z"},
            {"Allow home screen rotation","Разрешить поворот главного экрана"},
            {"Home grid columns","Столбцы сетки главного экрана"},{"Home grid rows","Строки сетки главного экрана"},
            {"Dock icons","Значки панели избранного"},{"Show labels in dock","Показывать подписи в панели избранного"},
            {"Two-line app labels","Двухстрочные подписи приложений"},
            {"Infinite home screen scrolling","Бесконечная прокрутка главного экрана"},
            {"App icon shape","Форма значков приложений"},{"App label size","Размер подписей приложений"},
            {"Hide app labels","Скрыть подписи приложений"},{"Home folder columns","Столбцы папок главного экрана"},
            {"Home folder rows","Строки папок главного экрана"},{"Collaboration theme pack","Тематический набор сотрудничества"},
            {"Unlock all fingerprint animations","Разблокировать все анимации отпечатка пальца"},
            {"Chisa edition","Стиль Chisa"},{"Fighting Buddha edition","Стиль Fighting Buddha"},
            {"Wuthering Waves edition","Стиль Wuthering Waves"},{"Luo Tianyi edition","Стиль Luo Tianyi"},
            {"GOLDEN SAGA edition","Стиль GOLDEN SAGA"},{"Charging animation","Анимация зарядки"},
            {"Import custom charging frames…","Импортировать пользовательские кадры зарядки…"},
            {"Play charging animation on every screen-on","Показывать анимацию зарядки при каждом включении экрана"},
            {"Skip the APK scan","Пропустить проверку APK"},{"Hide \"install from the store\" prompt","Скрыть предложение установить из магазина"},
            {"Hide risk / fraud warnings","Скрыть предупреждения о риске / мошенничестве"},
            {"Hide pure-mode switch","Скрыть переключатель чистого режима"}
        };
        for (String[] p : finalFeatureLabels) TEXT.put(p[0], p[1]);



    }
    /** Translate only when this app's selected locale is Russian (not merely when the phone is Russian). */
    private static boolean isRussianAppLocale() {
        try {
            String tags = androidx.appcompat.app.AppCompatDelegate.getApplicationLocales().toLanguageTags();
            return tags != null && tags.toLowerCase(java.util.Locale.ROOT).startsWith("ru");
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static String t(String value) {
        if (value == null || !isRussianAppLocale()) return value;
        String translated = TEXT.get(value);
        if (translated != null) return translated;
        String trimmed = value.trim();
        translated = TEXT.get(trimmed);
        return translated == null ? value : value.replace(trimmed, translated);
    }
    /** Translate any currently visible hard-coded TextView labels in an activity's view tree. */
    public static void apply(View root) {
        if (root == null) return;
        if (root instanceof TextView) {
            TextView tv = (TextView) root;
            CharSequence value = tv.getText();
            if (value instanceof String) tv.setText(t((String) value));
            CharSequence description = tv.getContentDescription();
            if (description instanceof String) tv.setContentDescription(t((String) description));
        }
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) apply(group.getChildAt(i));
        }
    }

    public static String[] choices(String[] values) {
        if (values == null) return null;
        String[] out = values.clone();
        for (int i = 0; i < out.length; i++) out[i] = t(out[i]);
        return out;
    }
}
