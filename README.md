# RedMagic Tweaks

An LSPosed module and settings app for **REDMAGIC** phones. Status bar, Control Center, lock screen and always-on display, notifications, volume and power menu, the stock launcher and recent apps, Game Space, charging and fingerprint animations, `.MTZ`/`.ZMTP` themes, boot animations and system extras.

Every tweak is **off** until you turn it on, every visual option shows a **preview before you apply it**, Detailed mode explains every setting in place, and a **fail-safe** brings the phone back to stock if something goes wrong.

> Not affiliated with nubia, ZTE or REDMAGIC. REDMAGIC is their trademark.

<p align="center">
  <img src="docs/images/app-3-status-bar.png" width="32%" alt="Status bar category with its live preview">
</p>

**Latest: [v1.5.0](../../releases/latest)** · English and Русский

## What's new in v1.5

- **MTZ Theme Studio Fixes & 60 FPS 3D MAML Icons**: fixed nested `icons` extraction so `.MTZ` themes with `preview/` or `wallpaper/` folders no longer fail with *"no icons found"*; added a live 60 FPS 3D MAML fancy icon engine (animated clock hands, live calendar, spring animations, RedMagic stock app aliases), an 18-step `<IconFilters>` compositor + pipeline inspector, per-app custom icon picker, and an always-visible **Restore stock icons** button/dialog.
- **In-App GitHub Update Checker**: checks GitHub Releases automatically on launch (every 6 hours, toggleable in Settings) and manually from **Settings** or **About & credits**, showing a Home update banner, changelog, and direct APK download button.
- **Stability & Hook Fixes**: fixed `ArrayIndexOutOfBoundsException` on 1-arg `*icon*` hooks in `SensorFingerprintHooks`, and added missing-font caching & strict clock-face gating from v1.4.0 user logs.
- **Includes everything from v1.4**: 3-tab floating capsule layout (`One UI · Floating Nav`) + 6-layout switcher, One UI 8.5 Control Center + Landscape Quick Panel fix, Dynamic Island / Live Pill, `.MTZ`/`.MTX` → `.ZMTP` converter, 3D workspace transitions, volume/power QoL shortcuts, Bluetooth per-device volume memory, notification cooldown & keyword mute, URL tracker stripping, clipboard auto-clear, and per-game auto Charge Separation.

> Looking for the standalone RedMagic 12 Pro+ (`12.0.21`) GameSpace port? Check out [HammadY2346/RM12-GameSpace-Port](https://github.com/HammadY2346/RM12-GameSpace-Port).

## Supported phones

| Phone | Firmware | Status |
|---|---|---|
| REDMAGIC 10S Pro / 10 Pro (NX789J) | **Global / EEA RedMagic OS 11** (Android 16) | Supported. Every hook is checked against the global firmware (11.0.4) |
| REDMAGIC 10S Pro / 10 Pro (NX789J) | China RedMagic OS `11.0.12` / `11.0.11` (Android 16) | Works (tested on `11.0.12` / `11.0.11`). China-only extras (Phone Manager, Magic Voice, screen cast extras, the Chinese installer) are not included |
| Other REDMAGIC models | RedMagic OS 10 / 11 | Not tested. Most hooks look classes up by name and skip what they can't find, so a tweak may simply do nothing |

## Requirements

- Root: [KernelSU](https://kernelsu.org), [SukiSU Ultra](https://github.com/SukiSU-Ultra/SukiSU-Ultra) or [Magisk](https://github.com/topjohnwu/Magisk)
- LSPosed: [Vector / LSPosed by JingMatrix](https://github.com/JingMatrix/Vector) (API 82 or newer)

## Install

1. Download the APK from [Releases](../../releases) and install it. This repository publishes the app and docs only —
   the source stays private.
2. In LSPosed, enable **RedMagic Tweaks** and tick every app in its recommended scope (System Framework, System UI,
   launcher, Game Space apps, Settings, Theme Store and the rest). LSPosed may warn about system apps; that is expected.
3. Reboot once.
4. Open RedMagic Tweaks. The status card must say **Active**. Turn on what you like; the app offers the right restart
   (System UI, the app that changed, or a reboot) after each change.

## What's inside

| Category | Highlights |
|---|---|
| **Looks** | One UI 8 / Liquid Glass / Cyber Neon / AquaCore looks or back to stock in one tap, saved layouts you can switch between, export and import |
| **Status bar** | Clock fonts, size, colour, seconds and date · Dynamic Island / Live Pill · battery shapes and readouts · 16 icon packs · Wi-Fi and signal styles · network speed · notification icon limit and "+N" count |
| **Quick panel** | Split shade (Control Center) with One UI 8.5 refinements & Landscape Quick Panel fix · columns, gaps, slider position and style · tile and slider colours · Liquid Glass presets · classic panel grids, tile shapes and finishes |
| **Notifications** | Card finishes, blur corners, heads-up blur & rim fixes · notification cooldown · keyword mute · keep after unlock · original app icons |
| **Lock screen & AOD** | One UI lock and AOD clocks · AquaCore & Deuterium clean-room clocks · your own video on the lock screen and AOD · AOD clock position · clock and date colours, size, position and rotation · hide widgets and hints · double-tap to sleep · AOD seconds, date, brightness and burn-in protection |
| **Fingerprint** | Built-in procedural & imported unlock animations · idle icon styles, colours and size · collaboration styles |
| **Volume & power** | Volume bar width, height, shape, colours and gradients, icon place, level number, side, position and timeout · Volume cursor & always-media · screen-off Volume track skip & Power torch · power menu button finish, position, layout and dim · no high-volume warning · volume in Do Not Disturb |
| **Charging & battery** | Built-in procedural & imported charging animations · charging readout on the lock screen · ultra power saving · charge separation (also at 100 %, plus per-game auto) · battery health page |
| **Display & performance** | Auto refresh rate up to the panel's top rate (144 Hz stock, 165 Hz with a panel mod on Android 16) · force refresh rate in every app, 60 Hz in video apps · screen timeout 30 min / never · small windows for every app |
| **Home, drawer & recents** | **Xiaomi `.MTZ` / `.MTX` 3D Icon Engine & `.ZMTP` Theme Converter** · icon packs (zip/theme, built-in sets), icon shape and size · horizontal paged app drawer with your own order · 3D workspace page transitions · grid, dock, labels and folders · **recent apps styles: carousel, stack, cover flow, grid, list** |
| **Gaming** | Frame interpolation in every game · game full screen · Game view · Game Assist in every app · macros and combos in any game · Super Resolution with Diablo mode · key mapping and fan light options · per-game auto Charge Separation |
| **Fonts, themes & boot** | Lock clock font import · boot animations (RisingOS set plus your own) · Theme Store collaboration packs |
| **System & apps** | Settings extras · Google international mode · gestures · NFC · Bluetooth per-device volume memory & auto-resume · auto-strip URL tracking params · smart clipboard auto-clear · app cloning · airplane mode keeps Wi-Fi / Bluetooth · block ZTE telemetry |
| **Advanced** | Screenshots in protected apps, no thermal throttling of the refresh rate, phantom-process limit off and other tweaks that need care |

## If something goes wrong

RedMagic Tweaks has a fail-safe:

- **Safe mode** stops every tweak at once and keeps your settings, so turning it off brings everything back.
- **Crash guard**: if System UI, the launcher or another hooked app crashes 3 times within 5 minutes with the tweaks
  loaded, that app runs stock until you turn its tweaks back on in the app.
- **Boot-loop guard**: if the phone fails to finish booting twice in a row, the framework tweaks are skipped.
- **From outside the app**, any one of these works:
  - `su -c setprop persist.redmagictweaks.safe 1` from ADB or Termux, then reboot (set it to `0` to turn safe mode off)
  - untick RedMagic Tweaks in LSPosed and reboot
  - boot into your root manager's safe mode, which turns off LSPosed and every module
- **Logs**: turn on Record logs in the app, reproduce the problem, then Share as .txt and attach it to an issue.

## Source

This public repo is **RedMagic Tweaks** releases and documentation only (README, release notes, screenshots). The
application source stays private in `HammadY2346/rm-tweaks`. Install builds from [Releases](../../releases).

## Credits

| Who | What RedMagic Tweaks uses |
|---|---|
| **Hammad Yasin** ([HammadY2346](https://github.com/HammadY2346)) | Author: NX789J research, the module and app |
| **EliteDarkKaiser / Austin Young**, [nubia-ly](https://github.com/austineyoung2000/nubia-ly) | Quick Settings, status bar, clock, icon, notification, volume and power menu backends; fingerprint and charging catalogue; boot animation set. Used with permission |
| [RisingOS Revived](https://github.com/RisingOS-Revived) | Battery shapes, Wi-Fi and signal artwork, fingerprint icons and animations (Apache 2.0, notices in `app/src/main/assets/licenses`), boot animations (via nubia-ly) |
| **RedMagic Helper** by 酷安@卒迹 | Game Space hook targets (Game Assist everywhere, macros, Super Resolution with Diablo, combo and AI trigger speed). RedMagic Tweaks re-implements these hooks |
| Icon pack authors | Acherus, Aurora, Circular, Filled, Gradicon, Kai, Lorn, Nostalgic, OxygenOS, Outline, Plumpy, Pavlova UI, Rounded, Sam, Victor, Xperia (via nubia-ly) |
| **Mahmud0808** ([Iconify](https://github.com/Mahmud0808/Iconify)) & **Austin Young** | Inspiration for floating pill nav, bento showcase, segmented cards, and clean-room shade blur / toast / neon concepts |
| [Inter](https://rsms.me/inter/) (Rasmus Andersson), [Poppins](https://github.com/itfoundry/Poppins) (Indian Type Foundry) | The app's font, SIL Open Font License 1.1 |
| [Vector / LSPosed](https://github.com/JingMatrix/Vector), [Xposed API](https://api.xposed.info/) | Hook framework |
| Android Open Source Project, Material Components for Android | Platform and UI library, Apache License 2.0 |

Artwork and trademarks belong to their owners.

## License

[GNU General Public License v3.0](LICENSE). Bundled third-party assets in the APK keep their own licences.
