# Candle Tracker 2

<p>
  <a href="README.md">🇬🇧 English</a> &nbsp;|&nbsp;
  <strong>🇩🇪 Deutsch</strong> &nbsp;|&nbsp;
  <a href="README.pl.md">🇵🇱 Polski</a>
</p>

**Optischer Kerzen- und Broker-Ausführungsprüfer für Android — entwickelt mit Kotlin, Jetpack Compose, CameraX und Google ML Kit OCR, gestaltet im kontrastreichen Federal-Standard-Blue-Design.**

**Zwei Geräte erforderlich:** Öffnen Sie den Handelschart (`Trading 212`, `Revolut`, `XTB`, `TradingView` und weitere) auf einem Gerät (**zweites Smartphone, Tablet oder PC-Monitor**) und halten bzw. befestigen Sie ein **zweites Android-Smartphone mit Candle Tracker 2 in einem leichten Winkel über diesem Bildschirm**. Die App prüft Kerzenschlusszeiten gegen die Referenzbörsenzeit, erkennt Einfrieren, Verdunkelungen und Sperrabfragen, löst freihändige Sprach-Schnappschüsse aus und exportiert kommentierte Beweiskarten per E-Mail.

> **100 % englische App-Oberfläche** — alle HUD-Beschriftungen, Assistentenhinweise, Warnungen und exportierten Prüfberichte in der App sind auf Englisch gehalten.

![Candle Tracker 2 — Kalibrierter Live-Sucher & Doppel-Timer](docs/04-ready-live-viewfinder.png)

---

## 📐 Funktionsweise — Aufbau mit zwei Geräten (erforderlich)

Candle Tracker 2 überwacht einen anderen Bildschirm **rein optisch über die Rückkamera** (ohne Zugriff auf die Broker-App). Für den Betrieb werden daher **zwei getrennte Geräte** benötigt:

1. **Gerät 1 — Chart-Bildschirm:** ein zweites Smartphone, ein Tablet oder ein Desktop-/Laptop-Monitor mit geöffnetem Kerzenchart und sichtbarer Kopfzeile (Asset-/Broker-Name).
2. **Gerät 2 — Prüf-Smartphone:** ein Android-Smartphone mit **Candle Tracker 2**, das **in einem leichten Winkel** über dem Chart-Bildschirm gehalten oder auf einem kleinen Tischstativ befestigt wird.

### Hinweise zur Ausrichtung

- **Leichter Winkel (empfohlen ca. 15°–30°):** Neigen Sie das Prüf-Smartphone leicht über dem zweiten Smartphone, Tablet oder Monitor, statt es völlig flach und senkrecht über das Glas zu halten. So vermeiden Sie Spiegelungen, Blendung und Reflexionen von Deckenlampen.
- **Abstand & Bildausschnitt:** In **Schritt 1 (OCR)** sollte die obere Kopfzeile vollständig sichtbar sein, damit Ticker und Broker automatisch erkannt werden. Danach wird die **rechte, gerade entstehende Kerze** im Fadenkreuz ausgerichtet.
- **Helligkeit & Ruhemodus:** Stellen Sie die Helligkeit angenehm ein, deaktivieren Sie die automatische Bildschirmsperre auf dem Chart-Gerät und halten Sie das Prüf-Smartphone ruhig (für Prüfungen über 5–25 Minuten empfiehlt sich ein kleines Stativ oder ein Schwanenhals-Halter).
- **Moiré vermeiden:** Falls bei einem PC-Monitor feine Wellenlinien erscheinen, ändern Sie Abstand oder Winkel um wenige Grad, bis die Kerzenkanten scharf sind.

---

## ✨ Neuerungen in Candle Tracker 2

- **Federal-Standard-Blue-Design & Ergonomie (`CandleTrackerTheme.kt`):**
  - Kontrastreiche **Federal-Standard-Safety-/Highway-/Coast-Guard-Blue**-Palette (`#004472` Hintergrund, `#0F4267` Innenflächen, `#09568D` Karten & Dialoge, `#0090C7` / `#47ADD5` Cyan-Akzente, `#FFCC00` Kerzengold, `#2CF59B` Gewinn-Grün, `#FF6B78` Verlust-Koralle).
  - Einheitliche abgerundete Dialoge (`20.dp`) mit `1.5.dp`-Cyanrahmen (`#0090C7`), gleich hohe `42.dp`-Schnelltasten sowie saubere Randabstände (`statusBarsPadding` / `navigationBarsPadding`).
  - Neues adaptives App-Symbol im passenden Blau mit goldenem Fadenkreuzpunkt sowie grüner und korallenroter Kerze.
- **Verbesserter Einrichtungsassistent & Sucher:**
  - Mittig zwischen oberem HUD und unterer Steuerleiste ausgerichtete Assistentenkarten für alle Bildschirmformate.
  - **`← BACK`**-Schaltflächen in den Schritten 2, 3 und 4 hinzugefügt.
  - Geometrie der unteren rechten Sucherecke korrigiert, sodass ein symmetrischer Zielrahmen entsteht.
  - Die vertikalen Doppel-Timer bleiben während der Einrichtungsschritte 1–4 ausgeblendet und erscheinen sauber im Zustand `READY` sowie während der aktiven Aufzeichnung.
- **Durchgängige englische Benennung:**
  - Paket `com.example.candletracker2`, App-Name **`Candle Tracker 2`**, Galerieordner `Pictures/CandleTracker2` und neu gestaltete blaue E-Mail-Berichtskarten.

---

## 📸 Bildschirmfotos (Echtes Gerät — Nothing Phone (2a), Android 17)

| Schritt 1 — Asset- & Broker-OCR | Eigener Asset- & Broker-Dialog | Schritt 2 — Intervall & Prüfplan |
|:---:|:---:|:---:|
| ![Schritt 1 Asset OCR](docs/01-step1-asset-ocr.png) | ![Eigener Asset-Dialog](docs/02-custom-asset-dialog.png) | ![Schritt 2 Intervall und Plan](docs/03-step2-timeframe-plan.png) |

| Kalibrierter Sucher & Doppel-Timer | Aktives Prüf-HUD & Trade-Radar |
|:---:|:---:|
| ![Kalibrierter Live-Sucher](docs/04-ready-live-viewfinder.png) | ![Aktives Prüf-HUD](docs/05-active-audit-hud.png) |

---

## ⚙️ Kernfunktionen

- **4-stufiger optischer Kalibrierungsassistent:**
  1. **Asset- & Broker-OCR (`ML Kit Text Recognition 16.0.1`)** — liest automatisch die oberen 42 % der Handels-App aus, erkennt Ticker und Broker, bietet Schnellauswahl (`GOLD / XAU/USD`, `NASDAQ 100`, `SILVER`, `EUR/USD`, `BITCOIN`, `AAPL`) und manuelle Eingabe.
  2. **Kerzenintervall & Prüfplan** — Auswahl aus `1M`, `5M`, `10M`, `15M` sowie drei Plänen: **`1-CANDLE QUICK` (3 Fotos)**, **`5-CANDLE AUDIT` (8 Fotos)** oder **`25-CANDLE DEEP` (25 Fotos)**.
  3. **Berührungskontrolle des Charts** — erkennt Hand-/Fingerverdeckung zur Bestätigung der aktiven Interaktion.
  4. **Fadenkreuz-Ausrichtung** — zentriert das 3-Markierungs-Fadenkreuz auf der rechten, gerade entstehenden Kerze.
- **Vertikale Doppel-Timer (Beobachtete Kerze vs. Referenzuhr):**
  - Der linke Cyan-Balken misst die **auf der Kamera beobachtete Kerzenlaufzeit**.
  - Der rechte Gold-Balken zeigt die **Referenz-Kerzenintervalle (UTC / NTP)**.
  - Die Live-Anzeige `Δ DRIFT` macht Verzögerungen sofort sichtbar.
- **Echtzeit-Erkennung von Störungen (`CameraX 1.4.1`):**
  - Überwacht die Helligkeitsstabilität und meldet **Handverdeckung**, **Bildschirmverdunkelung / Blackout** sowie **PIN-/Sperrabfragen** (zusätzlich manuelle Erfassung über **`🔒 LOCK`**).
  - Ein Live-**Trade-Radar** hebt potenzielle Einstiegs- und Ausstiegszonen mit Ton und Vibration hervor.
- **Freihändige Sprachsteuerung & Beweisgalerie:**
  - Ein zuschaltbarer **`🎤 VOICE`**-Auslöser nimmt manuelle Zusatzfotos (`SHOT (+1)`) per Sprachbefehl auf.
  - Speichert hochformatige, kommentierte JPEGs unter **`Pictures/CandleTracker2`** mit Pfeilen ausschließlich am Rand, damit der Chart vollständig sichtbar bleibt.
- **Ex-Post-Prüfkarte & E-Mail-Export:**
  - Erzeugt eine blaue **Broker-Prüfkarte (PNG)** mit Long-/Short-Potenzial, Durchschnitts-, Minimal- und Maximallaufzeit, Verzögerungen, Ausfallzeit und Integritätswertung (`%`).
  - Ruft **Yahoo Finance**-Referenzzeitstempel (`EURUSD=X`) zum Vergleich ab.
  - Exportiert Textbericht und kommentierte Galeriefotos über `FileProvider` per E-Mail oder in die Zwischenablage.
- **Dauerhaft aktives Display:** verhindert das Abschalten des Bildschirms (`FLAG_KEEP_SCREEN_ON`) während längerer Prüfungen.

---

## 🏗️ Architektur

```mermaid
flowchart TD
    A["CameraX 1.4.1 Live-Vorschau<br/>(ImageAnalysis + Taschenlampe)"] --> B["ML Kit OCR<br/>(Ticker & Broker-Kopfzeile)"]
    A --> C["Helligkeits- & Kantenanalyse<br/>(Verdeckung / Blackout / Wechsel)"]
    D["Sprachauslöser<br/>(AudioRecord)"] --> E["Beweisfoto-Engine<br/>(Randpfeile + Galerie)"]
    C --> F["Doppel-Timer & Trade-Radar<br/>(Beobachtet vs. Referenzuhr)"]
    F --> E
    G["Yahoo Finance Referenz<br/>(Vergleichszeitstempel)"] --> H["Broker-Prüf-Engine<br/>(Ex-Post-Wertung & Berichtskarte)"]
    E --> H
    H --> I["E-Mail-Export (FileProvider)<br/>& Zwischenablage"]
```

### Projektstruktur

- `candletracker2/src/main/java/com/example/candletracker2/CandleTrackerTheme.kt` — `CtColors`-Federal-Standard-Blue-Palette und Material-3-Design.
- `candletracker2/src/main/java/com/example/candletracker2/MainActivity.kt` — CameraX-Pipeline, ML-Kit-OCR-Parser, 4-Stufen-Assistent, Doppel-Timer, Sprachsteuerung, Foto-Markierung, E-Mail-Berichtskarte und Compose-Oberfläche.
- `candletracker2/src/main/res/drawable/ic_launcher_*.xml` — Adaptives Symbol in Highway-Blau mit Cyan-Rahmen, grünen/korallenroten Kerzen und goldenem Mittelpunkt.
- `candletracker2/src/main/res/xml/file_paths.xml` — `FileProvider`-Freigabepfade für E-Mail-Anhänge.

---

## 📥 Download & Installation (APK)

Die fertige Debug-APK befindet sich im GitHub-Release:

1. **[Releases → Neueste Version (`v2.0`)](https://github.com/ostrowto/candle-tracker-2/releases/latest)** öffnen und **`candletracker2-debug.apk`** herunterladen.
2. Auf das Android-Gerät übertragen (`Android 8.0+`, API 26+) und bei Bedarf *„Unbekannte Apps installieren“* erlauben.
3. Beim ersten Start **Kamera** und optional **Mikrofon** (für Sprach-Schnappschüsse) freigeben.

### Aus dem Quellcode bauen

```bash
git clone https://github.com/ostrowto/candle-tracker-2.git
cd candle-tracker-2
./gradlew :candletracker2:assembleDebug
```

Ausgabedatei: `candletracker2/build/outputs/apk/debug/candletracker2-debug.apk`

Installation per ADB:

```bash
adb install -r candletracker2/build/outputs/apk/debug/candletracker2-debug.apk
```

---

## 📱 Getestete Geräte

Build, Installation, Berechtigungsvergabe, Kaltstart und absturzfreier Betrieb wurden auf echten Geräten geprüft:

| Gerät | Modell | Android / API | Verbindung | Status |
|:---|:---|:---|:---|:---|
| **Nothing Phone (2a)** | `A142` | Android 17 (API 37) | USB-ADB | Installiert, geprüft & alle 5 Bildschirmfotos aufgenommen (`1084×2412`) |
| **Samsung Galaxy S20 FE 5G** | `SM-G781B` | Android 13 (API 33) | WLAN-ADB | Installiert & Kaltstart geprüft |
| **Samsung Galaxy A21s** | `SM-A217F` | Android 12 (API 31) | WLAN-ADB | Installiert & Kaltstart geprüft |

---

## 🔧 Berechtigungen

- `CAMERA` — Live-Chartsucher, optische Stabilitätsprüfung und Beweisfotos.
- `RECORD_AUDIO` — Optionale freihändige Sprachauslösung während aktiver Sitzungen.
- `INTERNET` / `ACCESS_NETWORK_STATE` — Abruf von Referenzzeitstempeln (Yahoo Finance).
- `VIBRATE` — Haptische Rückmeldung bei Schritten, OCR-Treffern, Sperrwarnungen und Aufnahmen.

---

## 🔗 Verwandte Projekte

- **[stock-clock-one](https://github.com/ostrowto/stock-clock-one)** — Dauerhaft aktiver NTP-Börsenuhr- & Live-NASDAQ/GPW-Monitor.
- **[atomic-clock5](https://github.com/ostrowto/atomic-clock5)** — Mehrsprachige (`EN | DE | PL`) NTP-Wanduhr mit 16 deutschen Bundesländern.
- **[atomic-clock6-weather](https://github.com/ostrowto/atomic-clock6-weather)** — Atomzeit-NTP-Uhr mit Wetteranzeige und regionalen Feiertagen.
- **[lg-tv-clock5](https://github.com/ostrowto/lg-tv-clock5)** — LG-webOS-TV-Vollbilduhr (`IPK`).
- **[wifi-diag-3d](https://github.com/ostrowto/wifi-diag-3d)** — Android-3D-WLAN-Spektrum- und Diagnosewerkzeug.

---

## ⚠️ Hinweis

Candle Tracker 2 ist ein experimentelles optisches Überwachungs- und Zeitprüfwerkzeug für persönliche Analysen. Es stellt **keine Finanzberatung** dar, führt keine Orders aus und garantiert keine rechtsverbindlichen Broker-Prüfwerte.

## 📄 Lizenz

Veröffentlicht unter der [MIT-Lizenz](LICENSE).
