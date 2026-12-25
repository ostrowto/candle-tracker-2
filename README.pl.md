# Candle Tracker 2

<p>
  <a href="README.md">🇬🇧 English</a> &nbsp;|&nbsp;
  <a href="README.de.md">🇩🇪 Deutsch</a> &nbsp;|&nbsp;
  <strong>🇵🇱 Polski</strong>
</p>

**Optyczny audytor świec i egzekucji brokera dla Androida — napisany w Kotlin, Jetpack Compose, CameraX i Google ML Kit OCR, utrzymany w kontrastowej stylistyce Federal Standard Blue.**

**Wymagane są 2 urządzenia:** otwórz wykres giełdowy (`Trading 212`, `Revolut`, `XTB`, `TradingView` i inne) na pierwszym urządzeniu (**drugi telefon, tablet lub monitor komputera**), a następnie trzymaj albo zamocuj **osobny telefon z uruchomionym Candle Tracker 2 pod lekkim kątem nad tym ekranem**. Aplikacja weryfikuje czas zamykania świec względem czasu referencyjnego giełdy, wykrywa zawieszenia, wygaszenia ekranu i monity blokady, wykonuje zdjęcia głosowo bez dotykania telefonu oraz eksportuje opisane raporty dowodowe e-mailem.

> **W 100% angielski interfejs w aplikacji** — wszystkie etykiety HUD, kroki kreatora, alerty i wygenerowane raporty wewnątrz aplikacji są w języku angielskim.

![Candle Tracker 2 — Skalibrowany podgląd na żywo i podwójne timery](docs/04-ready-live-viewfinder.png)

---

## 📐 Jak to działa — konfiguracja z dwoma urządzeniami (wymagane)

Candle Tracker 2 obserwuje inny wyświetlacz **wyłącznie optycznie przez tylną kamerę** (nie ingeruje w aplikację brokera i nie odczytuje z niej danych systemowo). Do prawidłowego działania potrzebne są **2 osobne urządzenia**:

1. **Urządzenie 1 — ekran z wykresem:** drugi telefon, tablet albo monitor komputera/laptopa z otwartym wykresem świecowym oraz widocznym górnym paskiem nazwy instrumentu i brokera.
2. **Urządzenie 2 — telefon audytujący:** telefon z Androidem z uruchomionym **Candle Tracker 2**, trzymany w ręku lub zamocowany na małym statywie/uchwycie **pod lekkim kątem** nad ekranem z wykresem.

### Wskazówki ustawienia

- **Lekki kąt (zalecane ok. 15°–30°):** pochyl telefon audytujący lekko nad drugim telefonem, tabletem lub monitorem zamiast trzymać go idealnie płasko i prostopadle nad szkłem. Dzięki temu unikasz odbić lamp, refleksów i efektu lustra na ekranie.
- **Odległość i kadr:** w **Kroku 1 (OCR)** w kadrze musi być widoczny cały górny pasek, aby kamera rozpoznała ticker i brokera. Następnie ustaw celownik na **prawą, aktualnie tworzącą się świecę**.
- **Jasność i brak wygaszania:** ustaw wygodną jasność na ekranie z wykresem, wyłącz jego automatyczne usypianie i ustabilizuj telefon audytujący (przy audytach 5–25 minut najlepiej sprawdza się mały statyw lub ramię na biurko).
- **Brak prążków (efekt mory):** jeśli na monitorze komputera pojawią się faliste paski, zmień nieco odległość lub kąt nachylenia, aż krawędzie świec będą ostre.

---

## ✨ Co nowego w Candle Tracker 2

- **Stylistyka i ergonomia Federal Standard Blue (`CandleTrackerTheme.kt`):**
  - Kontrastowa paleta **Federal Standard Safety / Highway / Coast Guard Blue** (`#004472` tło, `#0F4267` wgłębienia, `#09568D` karty i dialogi, `#0090C7` / `#47ADD5` cyjanowe akcenty, `#FFCC00` złoto świecy, `#2CF59B` zieleń wzrostu, `#FF6B78` koral spadku).
  - Spójne zaokrąglone okna dialogowe (`20.dp`) z cyjanową ramką `1.5.dp` (`#0090C7`), równe przyciski szybkiego sterowania (`42.dp`) oraz czyste odstępy od pasków systemowych (`statusBarsPadding` / `navigationBarsPadding`).
  - Nowa adaptacyjna ikona aplikacji w odcieniach błękitu z cyjanowym celownikiem, złotą kropką środka oraz zieloną i koralową świecą.
- **Poprawiony kreator kalibracji i celownik:**
  - Wyśrodkowane karty kreatora z czystym odstępem między górnym HUD a dolnym paskiem przycisków na różnych proporcjach ekranu.
  - Dodane przyciski powrotu **`← BACK`** w krokach 2, 3 i 4.
  - Naprawiony błąd prawego dolnego narożnika ramki celownika — teraz ramka jest idealnie symetryczna.
  - Pionowe podwójne timery pozostają ukryte w krokach 1–4 i pojawiają się czysto po kalibracji (`READY`) oraz podczas aktywnego audytu.
- **Spójna angielska identyfikacja:**
  - Pakiet `com.example.candletracker2`, nazwa **`Candle Tracker 2`**, folder dowodów w galerii `Pictures/CandleTracker2` oraz nowe niebieskie karty raportu e-mail.

---

## 📸 Zrzuty ekranu (Prawdziwe urządzenie — Nothing Phone (2a), Android 17)

| Krok 1 — OCR instrumentu i brokera | Okno własnego instrumentu i brokera | Krok 2 — Interwał i plan audytu |
|:---:|:---:|:---:|
| ![Krok 1 OCR instrumentu](docs/01-step1-asset-ocr.png) | ![Okno własnego instrumentu](docs/02-custom-asset-dialog.png) | ![Krok 2 interwał i plan](docs/03-step2-timeframe-plan.png) |

| Skalibrowany celownik i podwójne timery | Aktywny HUD audytu i radar ruchu |
|:---:|:---:|
| ![Skalibrowany podgląd na żywo](docs/04-ready-live-viewfinder.png) | ![Aktywny HUD audytu](docs/05-active-audit-hud.png) |

---

## ⚙️ Najważniejsze funkcje

- **4-etapowy kreator kalibracji optycznej:**
  1. **OCR instrumentu i brokera (`ML Kit Text Recognition 16.0.1`)** — automatycznie skanuje górne 42% ekranu aplikacji maklerskiej, rozpoznając ticker i nazwę brokera, z szybkimi przyciskami (`GOLD / XAU/USD`, `NASDAQ 100`, `SILVER`, `EUR/USD`, `BITCOIN`, `AAPL`) i ręczną edycją.
  2. **Interwał świec i plan audytu** — wybór `1M`, `5M`, `10M` lub `15M` oraz jednego z trzech planów: **`1-CANDLE QUICK` (3 zdjęcia)**, **`5-CANDLE AUDIT` (8 zdjęć)** albo **`25-CANDLE DEEP` (25 zdjęć)**.
  3. **Weryfikacja dotyku wykresu** — wykrywa obecność dłoni lub palca, potwierdzając interakcję z ekranem.
  4. **Ustawienie celownika** — precyzyjne wycelowanie 3-znacznikowego celownika w prawą, właśnie budującą się świecę.
- **Pionowe podwójne timery (obserwowana świeca vs czas referencyjny):**
  - Lewy cyjanowy słupek odmierza **czas trwania świecy obserwowany kamerą**.
  - Prawy złoty słupek pokazuje **wzorcowy czas interwału (UTC / NTP)**.
  - Wskaźnik `Δ DRIFT` od razu sygnalizuje opóźnienia.
- **Wykrywanie zakłóceń na żywo (`CameraX 1.4.1`):**
  - Monitoruje stabilność jasności obrazu i wykrywa **zasłonięcie ręką**, **wygaszenie / przyciemnienie ekranu** oraz **monity blokady / PIN** (dodatkowo przycisk **`🔒 LOCK`** do ręcznego oznaczania blokad brokera).
  - Aktywny **Trade Radar** oznacza strefy potencjalnego wejścia i wyjścia sygnałem dźwiękowym i wibracją.
- **Wyzwalacz głosowy i galeria dowodów:**
  - Przełączany nasłuch **`🎤 VOICE`** pozwala robić dodatkowe zdjęcia ręczne (`SHOT (+1)`) poleceniem głosowym.
  - Zapisuje pionowe opisane pliki JPEG w folderze **`Pictures/CandleTracker2`** ze strzałkami wyłącznie na marginesach — 100% wykresu pozostaje odsłonięte.
- **Karta audytu ex-post i eksport e-mailem:**
  - Tworzy niebieską **kartę audytu brokera (PNG)** z maksymalnym potencjałem Long/Short, średnim, najkrótszym i najdłuższym czasem świecy, liczbą opóźnień, czasem wygaszeń oraz oceną rzetelności (`%`).
  - Pobiera referencyjne znaczniki czasu z **Yahoo Finance** (`EURUSD=X`) do porównania.
  - Wysyła raport tekstowy wraz z podpisanymi zdjęciami przez `FileProvider` w aplikacji pocztowej lub kopiuje treść do schowka.
- **Stale włączony ekran:** blokuje wygaszanie wyświetlacza (`FLAG_KEEP_SCREEN_ON`) na czas audytu.

---

## 🏗️ Architektura

```mermaid
flowchart TD
    A["CameraX 1.4.1 Podgląd na żywo<br/>(ImageAnalysis + latarka)"] --> B["ML Kit OCR<br/>(Ticker i pasek brokera)"]
    A --> C["Analiza jasności i krawędzi<br/>(Dłoń / Blackout / Przesunięcia)"]
    D["Wyzwalacz głosowy<br/>(AudioRecord)"] --> E["Silnik zdjęć dowodowych<br/>(Strzałki na marginesach + galeria)"]
    C --> F["Podwójne timery i radar<br/>(Obserwowany vs referencyjny)"]
    F --> E
    G["Referencja Yahoo Finance<br/>(Czas wzorcowy giełdy)"] --> H["Silnik audytu brokera<br/>(Ocena ex-post i karta PNG)"]
    E --> H
    H --> I["Eksport e-mail (FileProvider)<br/>i kopiowanie do schowka"]
```

### Struktura projektu

- `candletracker2/src/main/java/com/example/candletracker2/CandleTrackerTheme.kt` — paleta `CtColors` Federal Standard Blue i motyw Material 3.
- `candletracker2/src/main/java/com/example/candletracker2/MainActivity.kt` — obsługa CameraX, parser ML Kit OCR, 4-etapowy kreator, podwójne timery, nasłuch głosowy, oznaczanie zdjęć, karta raportu e-mail i interfejs Compose.
- `candletracker2/src/main/res/drawable/ic_launcher_*.xml` — adaptacyjna ikona w kolorze Highway Blue z cyjanowym celownikiem, złotą kropką oraz zieloną i koralową świecą.
- `candletracker2/src/main/res/xml/file_paths.xml` — ścieżki `FileProvider` do załączników raportu.

---

## 📥 Pobieranie i instalacja (APK)

Gotowy plik debug APK znajduje się w wydaniu na GitHubie:

1. Otwórz **[Releases → Najnowsza wersja (`v2.0`)](https://github.com/ostrowto/candle-tracker-2/releases/latest)** i pobierz **`candletracker2-debug.apk`**.
2. Prześlij plik na telefon z Androidem (`Android 8.0+`, API 26+) i zezwól na instalację z nieznanego źródła.
3. Przy pierwszym uruchomieniu przyznaj uprawnienia **Kamery** oraz opcjonalnie **Mikrofonu** (wyłącznie do wyzwalacza głosowego).

### Kompilacja ze źródeł

```bash
git clone https://github.com/ostrowto/candle-tracker-2.git
cd candle-tracker-2
./gradlew :candletracker2:assembleDebug
```

Plik wynikowy: `candletracker2/build/outputs/apk/debug/candletracker2-debug.apk`

Instalacja przez ADB:

```bash
adb install -r candletracker2/build/outputs/apk/debug/candletracker2-debug.apk
```

---

## 📱 Przetestowany sprzęt

Kompilacja, instalacja, nadanie uprawnień, zimny start i praca bez błędów zostały zweryfikowane na prawdziwych telefonach:

| Urządzenie | Model | Android / API | Połączenie | Status |
|:---|:---|:---|:---|:---|
| **Nothing Phone (2a)** | `A142` | Android 17 (API 37) | USB ADB | Zainstalowano, zweryfikowano i wykonano 5 zrzutów (`1084×2412`) |
| **Samsung Galaxy S20 FE 5G** | `SM-G781B` | Android 13 (API 33) | Wi-Fi ADB | Zainstalowano i zweryfikowano zimny start |
| **Samsung Galaxy A21s** | `SM-A217F` | Android 12 (API 31) | Wi-Fi ADB | Zainstalowano i zweryfikowano zimny start |

---

## 🔧 Uprawnienia

- `CAMERA` — podgląd wykresu na żywo, analiza optyczna oraz zdjęcia dowodowe.
- `RECORD_AUDIO` — opcjonalny głosowy wyzwalacz zdjęć podczas aktywnego audytu.
- `INTERNET` / `ACCESS_NETWORK_STATE` — pobieranie wzorcowych znaczników czasu świec (Yahoo Finance).
- `VIBRATE` — haptyczne potwierdzenia kroków kreatora, wykrycia OCR, blokad oraz zdjęć.

---

## 🔗 Powiązane projekty

- **[stock-clock-one](https://github.com/ostrowto/stock-clock-one)** — całodobowy zegar giełdowy NTP i monitor NASDAQ/GPW.
- **[atomic-clock5](https://github.com/ostrowto/atomic-clock5)** — wielojęzyczny (`EN | DE | PL`) zegar ścienny NTP z obsługą 16 landów Niemiec.
- **[atomic-clock6-weather](https://github.com/ostrowto/atomic-clock6-weather)** — zegar atomowy NTP z pogodą i regionalnymi świętami.
- **[lg-tv-clock5](https://github.com/ostrowto/lg-tv-clock5)** — pełnoekranowy zegar atomowy na LG webOS TV (`IPK`).
- **[wifi-diag-3d](https://github.com/ostrowto/wifi-diag-3d)** — mobilny analizator widma i diagnostyki Wi-Fi 3D.

---

## ⚠️ Zastrzeżenie

Candle Tracker 2 to eksperymentalne narzędzie optyczne do prywatnej analizy i pomiaru czasu świec. Nie stanowi **porady inwestycyjnej**, nie składa zleceń ani nie gwarantuje prawnie wiążących wyników oceny brokera.

## 📄 Licencja

Udostępniono na licencji [MIT](LICENSE).
