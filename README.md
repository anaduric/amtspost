# Amtspost

Amtspost ist eine Android-App, die österreichischen Bürgerinnen und Bürgern hilft, Behördenbriefe, Bescheide und offizielle Dokumente zu verstehen. Statt sich durch komplizierte Amtssprache zu kämpfen, fotografiert man den Brief, eine KI erklärt den Inhalt in einfacher Sprache, und extrahiert automatisch Fristen sowie To-Dos.

Entwickelt im Rahmen der Ausbildung bei CODERS.BAY Vienna.

## Funktionen

- Login und Registrierung mit E-Mail und Passwort
- Foto eines Behördenbriefs aus der Galerie auswählen
- KI-Analyse des Briefes mittels OpenAI Vision (GPT-4.1 mini)
- Automatische Extraktion von Erklärung, Fristen und To-Dos
- Mehrsprachigkeit: Deutsch, Englisch und Serbisch — die KI antwortet in der vom Nutzer gewählten Sprache
- Lokale Speicherung aller Briefe, Fristen und To-Dos auf dem Gerät
- Abhaken von To-Dos, Bearbeiten des Brieftitels, Löschen von Briefen
- Übersicht auf dem Startbildschirm: Anzahl gespeicherter Briefe, offene To-Dos und nächste Frist
- Einstellungen: Sprache ändern, Passwort ändern, Abmelden

## Technologien

| Bereich                 | Technologie                            |
|-------------------------|----------------------------------------|
| UI                      | Jetpack Compose                        |
| Architektur             | MVVM (ViewModel + StateFlow)           |
| Navigation              | Navigation Compose (typsichere Routen) |
| Lokale Datenspeicherung | Exposed (H2-Datenbank)                 |
| Remote-Datenspeicherung | Firebase Firestore                     |
| Netzwerk-Client         | Ktor                                   |
| KI-Integration          | OpenAI API (GPT-4.1 mini, Vision)      |

Bewusst **nicht** verwendet: Unity, Retrofit, Room, Dagger/Hilt.

## Architektur

Die App folgt dem MVVM-Muster. Ein zentrales `Repository`-Objekt kombiniert per Delegation zwei Datenquellen:

- `UserAPI` (`UserRemoteDataSource`) — verwaltet Benutzerkonten in Firebase Firestore
- `LetterAPI` (`LetterLocalDataSource`) — verwaltet Briefe, Analysen, Fristen und To-Dos lokal über Exposed

```
app/src/main/java/com/example/amtspost/
├── data/
│   ├── remote/                # Firebase: User, UserAPI, UserRemoteDataSource, CurrentSession
│   ├── local/                 # Exposed: LetterAPI, LetterLocalDataSource
│   │   └── model/
│   │       ├── schema/        # Tabellen: Letters, Analyses, Deadlines, Todos
│   │       └── dao/           # Entities: Letter, Analysis, Deadline, Todo
│   ├── openai/                # OpenAIService, Request/Response-Modelle, AnalysisResult
│   └── Repository.kt
└── ui/
    ├── start/                 # StartScreen
    ├── login/                 # LoginScreen (Login & Registrierung)
    ├── home/                  # HomeScreen (Postfach-Übersicht)
    ├── scan/                  # ScanScreen (Bildauswahl + Analyse-Trigger)
    ├── analysis/              # AnalysisScreen (KI-Ergebnis anzeigen & speichern)
    ├── detail/                # DetailScreen (gespeicherter Brief im Detail)
    ├── settings/              # SettingsScreen (Sprache, Passwort, Logout)
    ├── components/            # Wiederverwendbare Base-Composables
    └── theme/                 # Farbpalette, Typografie, Shapes
```

### Datenmodell (Exposed)

```
Letters (1) ──── (1) Analyses (1) ──── (n) Deadlines
                              └──── (n) Todos
```

- **Letters**: Titel, Datum, zugehörige Benutzer-ID
- **Analyses**: KI-generierte Erklärung des Briefes, referenziert genau einen Letter
- **Deadlines**: extrahierte Fristen mit Titel und Datum, referenzieren eine Analysis
- **Todos**: extrahierte Aufgaben mit Erledigt-Status, referenzieren eine Analysis

## Bildschirme

1. **Start** — Begrüßungsbildschirm mit Logo und Einstiegspunkt
2. **Login** — Anmeldung und Registrierung (inkl. Sprachauswahl bei Registrierung)
3. **Postfach (Home)** — Liste aller gespeicherten Briefe, Statistik-Karten, Schnellzugriff zum Scannen
4. **Scan** — Foto auswählen, Vorschau, KI-Analyse starten
5. **Analyse** — KI-Ergebnis (Erklärung, Fristen, To-Dos) ansehen und speichern
6. **Detail** — Gespeicherten Brief ansehen, Titel bearbeiten, To-Dos abhaken, Brief löschen
7. **Einstellungen** — Sprache wechseln, Passwort ändern, abmelden

## KI-Analyse

Beim Scannen wird das Foto als Base64-codiertes Bild zusammen mit einem strukturierten Prompt an die OpenAI Chat-Completions-API (Modell `gpt-4.1-mini`) gesendet. Die KI liefert die Antwort in einem festen Format zurück (Titel, Erklärung, Fristen, To-Dos), das anschließend in der App geparst und in Exposed gespeichert wird. Die Antwortsprache richtet sich nach der in den Einstellungen gewählten Sprache des angemeldeten Benutzers.

## Setup

1. Repository klonen
2. `google-services.json` von Firebase in den `app/`-Ordner legen
3. In `local.properties` den OpenAI API-Key hinterlegen:
   ```
   OPENAI_API_KEY=dein-api-key
   ```
4. In Firebase Firestore eine Sammlung `users` anlegen (wird beim ersten Registrieren automatisch befüllt)
5. Projekt in Android Studio öffnen und synchronisieren
6. App auf Emulator oder Gerät starten (Min SDK 29)

## Bekannte Einschränkungen

- Passwörter werden zur Vereinfachung direkt in Firestore abgeglichen statt über Firebase Authentication — für ein Schulprojekt ausreichend, für den Produktivbetrieb nicht geeignet
- Das Datenbankschema wird beim ersten Start einmalig angelegt; spätere Schemaänderungen erfordern aktuell das Löschen der lokalen Datenbankdatei (in Produktion würde man ein Migrations-Tool wie Flyway einsetzen)
- Fristen werden per Regex aus dem KI-Text extrahiert; ist kein erkennbares Datum vorhanden, wird die Frist ohne Datum angezeigt