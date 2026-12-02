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
    }
    public static String t(String value) {
        if (value == null) return null;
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
