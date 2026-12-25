# Candle Tracker 2

<p>
  <strong>🇬🇧 English</strong> &nbsp;|&nbsp;
  <a href="README.de.md">🇩🇪 Deutsch</a> &nbsp;|&nbsp;
  <a href="README.pl.md">🇵🇱 Polski</a>
</p>

**Optical candlestick and broker execution auditor for Android — built with Kotlin, Jetpack Compose, CameraX, and Google ML Kit OCR, designed in a high-contrast Federal Standard Blue visual theme.**

**Two devices are required:** open your trading chart (`Trading 212`, `Revolut`, `XTB`, `TradingView`, and others) on one device (**second phone, tablet, or PC monitor**), then hold or mount a **second Android phone running Candle Tracker 2 at a slight angle above that screen**. The app verifies candle close timing against reference exchange time, detects freezes, blackouts, and security lock prompts, triggers hands-free voice snapshots, and exports annotated portrait evidence cards by email.

> **100% English UI** — all HUD labels, wizard prompts, alerts, and exported audit reports inside the app are written in English.

![Candle Tracker 2 — Calibrated Live Viewfinder & Dual Vertical Timers](docs/04-ready-live-viewfinder.png)

---

## 📐 How It Works — Two-Device Setup (Required)

Candle Tracker 2 observes another display **optically through the rear camera** (it never reads, hooks into, or modifies your broker app). To use it properly, you need **two separate devices**:

1. **Device 1 — Chart Screen:** a second smartphone, tablet, or desktop/laptop monitor showing the live candlestick chart with the asset name / broker header visible at the top.
2. **Device 2 — Auditor Phone:** an Android phone running **Candle Tracker 2**, held or placed on a small desk stand/tripod **at a slight angle** above the chart screen.

### Positioning Tips

- **Slight angle (recommended ~15°–30°):** tilt the auditor phone slightly over the second phone, tablet, or monitor instead of holding it flat and straight above the glass. This reduces screen glare, mirror reflections, and overhead lamp hotspots.
- **Distance & framing:** keep the whole header bar visible during **Step 1 (OCR)** so the camera can read the ticker and broker automatically, then frame the **rightmost developing candlestick** inside the targeting reticle for tracking.
- **Brightness & orientation:** set the target screen to comfortable brightness, disable auto-sleep on the chart device, and keep the auditor phone steady (a cheap flexible phone arm or mini tripod works best for 5–25 minute audits).
- **Avoid moiré / flicker:** if wavy lines appear on a PC monitor, shift the distance or tilt angle by a few degrees until the candle edges look crisp.

---

## ✨ What's New in Candle Tracker 2

- **Federal Standard Blue Design & Ergonomics (`CandleTrackerTheme.kt`):**
  - High-contrast **Federal Standard Safety / Highway / Coast Guard Blue** palette (`#004472` DoT Highway Blue backdrop, `#0F4267` Handicap Blue wells, `#09568D` OSHA Safety Blue cards/dialogs, `#0090C7` / `#47ADD5` vivid cyan accents, `#FFCC00` candle gold, `#2CF59B` bullish gain, `#FF6B78` bearish coral).
  - Consistent `20.dp` rounded modal dialogs with `1.5.dp` `#0090C7` cyan borders, uniform `42.dp` quick-action control chips, and edge-to-edge `statusBarsPadding` / `navigationBarsPadding`.
  - Clean adaptive launcher icon styled in matching blue with gold center reticle dot and green/coral candlesticks.
- **Refined Setup Wizard & Viewfinder Ergonomics:**
  - Centered wizard cards with clean clearance between the Top HUD and Bottom Controls across all aspect ratios.
  - Added **`← BACK`** navigation buttons on Steps 2, 3, and 4.
  - Fixed the bottom-right viewfinder reticle bracket geometry for a crisp, symmetrical targeting frame.
  - Dual Vertical Timers automatically stay hidden during setup Steps 1–4 and appear cleanly once calibrated (`READY`) or actively tracking.
- **100% English Localization & Clean Brand Identity:**
  - Package `com.example.candletracker2`, app label **`Candle Tracker 2`**, gallery evidence folder `Pictures/CandleTracker2`, and updated email report cards styled in matching deep blue.

---

## 📸 Screenshots (Real Device — Nothing Phone (2a), Android 17)

| Step 1 — Asset & Broker OCR | Custom Asset & Broker Dialog | Step 2 — Interval & Audit Plan |
|:---:|:---:|:---:|
| ![Step 1 Asset OCR](docs/01-step1-asset-ocr.png) | ![Custom Asset Dialog](docs/02-custom-asset-dialog.png) | ![Step 2 Interval and Plan](docs/03-step2-timeframe-plan.png) |

| Calibrated Viewfinder & Dual Timers | Active Audit HUD & Trade Radar |
|:---:|:---:|
| ![Ready Live Viewfinder](docs/04-ready-live-viewfinder.png) | ![Active Audit HUD](docs/05-active-audit-hud.png) |

---

## ⚙️ Core Features

- **4-Step Guided Optical Calibration Wizard:**
  1. **Asset & Broker OCR (`ML Kit Text Recognition 16.0.1`)** — scans the upper 42% header bar of a trading app automatically to detect ticker symbols and broker names, with instant quick chips (`GOLD / XAU/USD`, `NASDAQ 100`, `SILVER`, `EUR/USD`, `BITCOIN`, `AAPL`) and manual editing.
  2. **Candle Interval & Audit Plan** — choose `1M`, `5M`, `10M`, or `15M` candles and one of three structured plans: **`1-CANDLE QUICK` (3 shots)**, **`5-CANDLE AUDIT` (8 shots)**, or **`25-CANDLE DEEP` (25 shots)**.
  3. **Chart Touch Verification** — detects hand/finger occlusion on the target chart to confirm live interaction.
  4. **Reticle Alignment** — aligns the precision 3-notch reticle on the rightmost developing candlestick.
- **Dual Vertical Timers (Observed Candle vs Reference Clock):**
  - Left cyan bar tracks the **observed developing candle** elapsed time on camera.
  - Right gold bar tracks **reference UTC / NTP wall-clock candle boundaries**.
  - Live `Δ DRIFT` readout highlights delays immediately.
- **Live Momentum & Disruption Detection (`CameraX 1.4.1`):**
  - Tracks luminance stability to flag **hand occlusion**, **screen blackout/dimming**, and **security lock / PIN prompts** (plus a dedicated **`🔒 LOCK`** button to log broker freezes manually).
  - Live **Trade Radar** highlights early-dip (`BUY`) and expansion-peak (`SELL`) zones with audio cues and haptics.
- **Hands-Free Voice Trigger & Evidence Gallery:**
  - Toggleable **`🎤 VOICE`** listener triggers extra manual snapshots (`SHOT (+1)`) by voice command.
  - Saves upright portrait annotated JPEGs to **`Pictures/CandleTracker2`** with margin-only arrows so 100% of the chart area stays uncovered.
- **Retro-Trading Ex-Post Audit Card & Email Export:**
  - Generates a blue-themed **Broker Audit Card PNG**, calculates max long/short potential, average/min/max candle duration, lag count, blackout time, and integrity score (`%`).
  - Fetches **Yahoo Finance** ground-truth candle timestamps (`EURUSD=X` reference) for comparison.
  - Exports the full text summary plus annotated gallery photos via `FileProvider` email chooser or copies raw text to the clipboard.
- **Always-Awake Monitoring:** keeps the screen on (`FLAG_KEEP_SCREEN_ON`) for uninterrupted desk audits.

---

## 🏗️ Architecture

```mermaid
flowchart TD
    A["CameraX 1.4.1 Live Preview<br/>(ImageAnalysis + Torch)"] --> B["ML Kit OCR<br/>(Ticker & Broker Header)"]
    A --> C["Luminance & Edge Analyzer<br/>(Occlusion / Blackout / Shifts)"]
    D["Voice Trigger Listener<br/>(AudioRecord)"] --> E["Evidence Snapshot Engine<br/>(Margin Arrows + Gallery)"]
    C --> F["Dual Timer & Trade Radar<br/>(Observed vs Reference Clock)"]
    F --> E
    G["Yahoo Finance Reference<br/>(Ground-Truth Timestamps)"] --> H["Broker Audit Engine<br/>(Ex-Post Score & Report Card)"]
    E --> H
    H --> I["Email Export (FileProvider)<br/>& Clipboard Summary"]
```

### Project Layout

- `candletracker2/src/main/java/com/example/candletracker2/CandleTrackerTheme.kt` — `CtColors` Federal Standard Blue palette & Material 3 theme.
- `candletracker2/src/main/java/com/example/candletracker2/MainActivity.kt` — CameraX pipeline, ML Kit OCR parser, 4-step wizard, dual vertical timers, voice listener, annotated photo exporter, email report card, and Compose HUD.
- `candletracker2/src/main/res/drawable/ic_launcher_*.xml` — Adaptive launcher icon in DoT Highway Blue, cyan reticle, green/coral candles, and gold center dot.
- `candletracker2/src/main/res/xml/file_paths.xml` — `FileProvider` sharing paths for audit report attachments.

---

## 📥 Download & Install (APK)

Pre-built debug APK is attached to the GitHub Release:

1. Open **[Releases → Latest (`v2.0`)](https://github.com/ostrowto/candle-tracker-2/releases/latest)** and download **`candletracker2-debug.apk`**.
2. Transfer it to your Android device (`Android 8.0+`, API 26+) and enable *"Install unknown apps"* if prompted.
3. Grant **Camera** and **Microphone** permissions on first launch (Microphone is optional — only needed for hands-free voice snapshots).

### Build from Source

```bash
git clone https://github.com/ostrowto/candle-tracker-2.git
cd candle-tracker-2
./gradlew :candletracker2:assembleDebug
```

Output APK: `candletracker2/build/outputs/apk/debug/candletracker2-debug.apk`

Install via ADB:

```bash
adb install -r candletracker2/build/outputs/apk/debug/candletracker2-debug.apk
```

---

## 📱 Tested Hardware

Verified build, installation, permission grant, cold launch, and zero-crash runtime execution on real devices:

| Device | Model | Android / API | Connection | Status |
|:---|:---|:---|:---|:---|
| **Nothing Phone (2a)** | `A142` | Android 17 (API 37) | USB ADB | Installed, verified & all 5 screenshots captured (`1084×2412`) |
| **Samsung Galaxy S20 FE 5G** | `SM-G781B` | Android 13 (API 33) | Wi-Fi ADB | Installed & cold launch verified |
| **Samsung Galaxy A21s** | `SM-A217F` | Android 12 (API 31) | Wi-Fi ADB | Installed & cold launch verified |

---

## 🔧 Permissions

- `CAMERA` — Live chart viewfinder, optical stability analysis, and evidence snapshots.
- `RECORD_AUDIO` — Optional hands-free voice command trigger during active sessions.
- `INTERNET` / `ACCESS_NETWORK_STATE` — Reference exchange candle timestamps (Yahoo Finance).
- `VIBRATE` — Tactile feedback on wizard steps, OCR matches, lock alerts, and snapshots.

---

## 🔗 Related Projects

- **[stock-clock-one](https://github.com/ostrowto/stock-clock-one)** — Always-on NTP-synchronized market clock & live NASDAQ/GPW monitor.
- **[atomic-clock5](https://github.com/ostrowto/atomic-clock5)** — Multi-language (`EN | DE | PL`) NTP wall clock with 16 German states support.
- **[atomic-clock6-weather](https://github.com/ostrowto/atomic-clock6-weather)** — Atomic NTP clock with live weather & regional holidays.
- **[lg-tv-clock5](https://github.com/ostrowto/lg-tv-clock5)** — LG webOS TV full-screen atomic clock (`IPK`).
- **[wifi-diag-3d](https://github.com/ostrowto/wifi-diag-3d)** — Android 3D Wi-Fi spectrum & diagnostics visualizer.

---

## ⚠️ Disclaimer

Candle Tracker 2 is an experimental optical monitoring and timing-audit utility for personal research. It does **not** provide financial advice, execute trades, or guarantee broker compliance metrics.

## 📄 License

Released under the [MIT License](LICENSE).
