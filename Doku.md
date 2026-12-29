# CityFeedback – Finale Dokumentation

**Modul:** Moderne Softwareentwicklung  
**Team: 12**
**Teammitglieder: Enes Boz (104675) / Jannis-Luca Wagner ()**

## 1. Einführung und Kontext

### 1.1 Problemstellung und Zielsetzung

Die Meldung und Bearbeitung kommunaler Anliegen, wie defekter Straßenlaternen oder beschädigter Straßen, kann durch eine digitale Anwendung vereinfacht werden.

Mit CityFeedback wurde eine Webanwendung entwickelt, die das Erfassen, Anzeigen und Ändern des Bearbeitungsstatus von Bürgerbeschwerden ermöglicht.
Im Mittelpunkt der Projektarbeit stehen eine modulare Softwarearchitektur sowie die praktische Anwendung moderner Softwareentwicklungsmethoden.

### 1.2 Technologie-Stack

| Technologie | Einsatzbereich |
|---|---|
| Java 17 | Backend und Domänenlogik |
| HTML, CSS, JavaScript | Benutzeroberfläche |
| Maven | Build- und Abhängigkeitsverwaltung |
| Spring Context, Spring AOP, AspectJ | Dependency Injection und aspektorientierte Programmierung |
| JUnit 5, JaCoCo | Automatisierte Tests und Testabdeckung |
| Git, GitHub, GitHub Actions | Versionsverwaltung und Continuous Integration |
| VS Code, GitHub Codespaces | Entwicklungsumgebung |
| PlantUML | Domänenmodellierung |

## 2. Repository-Setup und Continuous Integration

### 2.1 Repository und Projektorganisation

Für die gemeinsame Entwicklung verwenden wir Git und GitHub. Änderungen werden in separaten Branches entwickelt und über Pull Requests in den Main-Branch integriert. Die Architektur orientiert sich an Domain-Driven Design (DDD) und trennt fachliche Logik, Anwendungslogik, API und Infrastruktur.

Repository: 
https://github.com/janniswa/moderneSoftwareentwicklung

### 2.2 CI-Pipeline

Die automatisierte Qualitätssicherung erfolgt über GitHub Actions. Die Pipeline ist in `.github/workflows/ci.yml` konfiguriert und wird bei Pushes und Pull Requests ausgeführt.

Der automatisierte Ablauf umfasst:

- Auschecken des Repositorys
- Einrichtung von Java 17 und Maven-Caching
- Kompilierung und Ausführung der JUnit-Tests
- Erstellung des JaCoCo-Berichts zur Testabdeckung

Hierfür wird der Maven-Befehl `mvn -B clean verify` verwendet. Ein automatisiertes Deployment (CD) wurde im Rahmen des aktuellen Projektumfangs nicht umgesetzt.

![Konfiguration der CI-Pipeline](docs/finale-dokumentation/CI-Pipeline.png)

*Abbildung 1: Konfiguration der GitHub-Actions-CI-Pipeline.*

## 3. Domain-Modellierung und Event-Struktur

### 3.1 Domain Events

Im Rahmen des Event Stormings wurden die zentralen fachlichen Ereignisse von CityFeedback identifiziert.

| Domain Event | Bedeutung | Umsetzungsstand |
|---|---|---|
| UserRegistered | Registrierung eines Benutzers | Nicht umgesetzt |
| UserLoggedIn | Anmeldung eines Benutzers | Nicht umgesetzt |
| ComplaintCreated | Erstellung einer Beschwerde | Implementiert |
| CommentAdded | Hinzufügen eines Kommentars | Nicht umgesetzt |
| ComplaintStatusChanged | Änderung des Bearbeitungsstatus | Implementiert |
| ComplaintResolved | Abschluss einer Beschwerde | Über Statusänderung umgesetzt |

Aufgrund des reduzierten Projektumfangs wurden `ComplaintCreated` und `ComplaintStatusChanged` priorisiert. Beide Domain Events wurden erfolgreich implementiert.
Die erzeugten Ereignisse werden durch einen Domain Event Handler verarbeitet und protokolliert. Der Abschluss einer Beschwerde wird über den Status `RESOLVED` abgebildet, ohne ein separates `ComplaintResolved`-Event zu erzeugen.

### 3.2 Domain-Driven Design

Das fachliche Modell unterscheidet zwei Bounded Contexts:

- **Identity Context:** Geplante Benutzerverwaltung mit dem Aggregate Root `User`. Dieser Context wurde konzeptionell modelliert, aber nicht implementiert.
- **Complaint Management Context:** Implementierter Kernbereich zur Verwaltung von Beschwerden mit dem Aggregate Root `Complaint`.

Das Aggregate `Complaint` kapselt die fachlichen Regeln, die Eingabevalidierung, die erlaubten Statusänderungen und die Erzeugung der Domain Events.
Die Trennung zwischen Domain, Application, API und Infrastructure unterstützt die Modularität, Testbarkeit und Erweiterbarkeit der Anwendung.

![Bounded Contexts](docs/exercise-03/03-bounded-context/Bounded_Contexts.png)

*Abbildung 2: Konzeptionelle Darstellung der Bounded Contexts von CityFeedback.*

## 4. Projektimplementierung und Qualitätssicherung

### 4.1 Backend-Architektur und Projektstruktur

Das Backend basiert auf einer modularen Schichtenarchitektur mit folgenden Verantwortlichkeiten:

| Schicht | Verantwortlichkeit |
|---|---|
| API | HTTP-Schnittstelle über `BeschwerdeServer` |
| Application | Anwendungslogik über `BeschwerdeService` |
| Domain | Fachliches Modell, Validierung und Domain Events |
| Infrastructure | In-Memory-Speicherung der Beschwerden |

Die einzelnen Schichten kommunizieren über klar definierte Schnittstellen. Das Repository-Interface entkoppelt die Anwendungslogik von der konkreten Speicherimplementierung. Die Beschwerden werden in einer `ConcurrentHashMap` gespeichert. Eine persistente Datenbank wurde bewusst nicht eingesetzt.
Spring ermöglicht die Dependency Injection. Mithilfe von Spring AOP werden Methodenaufrufe und Fehler protokolliert, ohne die fachliche Logik damit zu vermischen.
Durch funktionale Programmierkonzepte wie Streams, Lambda-Ausdrücke und Method References wurden bestehende Implementierungen vereinfacht sowie Funktionen zur
Gruppierung, Aggregation und Filterung ergänzt.

| Produktivcode | Testcode und Projektdateien |
|---|---|
| ![Projektstruktur 1](docs/finale-dokumentation/Projektstruktur-1.png) | ![Projektstruktur 2](docs/finale-dokumentation/Projektstruktur-2.png) |

*Abbildung 3: Projektstruktur von CityFeedback in VS Code.*

### 4.2 Benutzeroberfläche und Nutzerinteraktion

Die Benutzeroberfläche wurde mit HTML, CSS und JavaScript umgesetzt und kommuniziert über HTTP mit dem Java-Backend.

Der zentrale Nutzerinteraktionsfluss umfasst:

1. Eingabe von Titel, Beschreibung und Kategorie.
2. Validierung und Speicherung der Beschwerde.
3. Anzeige der Beschwerde in der Übersicht.
4. Änderung des Status von Offen über In Bearbeitung
   zu Erledigt.

Die Beschwerdeübersicht wird nach Änderungen automatisch aktualisiert. Fehlermeldungen informieren über ungültige Eingaben oder fehlgeschlagene Anfragen.

![Benutzeroberfläche](docs/finale-dokumentation/Benutzeroberflaeche.png)

*Abbildung 4: Benutzeroberfläche mit Beschwerdeformular und verschiedenen Bearbeitungsstatus.*

### 4.3 Teststrategie und Softwarequalität

Die Entwicklung der zentralen Domänenlogik orientierte sich am Test-Driven-Development-Ansatz (TDD).
Mithilfe von JUnit 5 werden insbesondere die folgenden Bereiche automatisiert getestet:

- Erstellung und Validierung von Beschwerden
- Zulässige und unzulässige Statusänderungen
- Erzeugung und Verarbeitung von Domain Events
- Speicherung und Abruf von Beschwerden
- HTTP-Schnittstellen
- Gruppierung und Filterung von Beschwerden

JaCoCo dient zur Messung der Testabdeckung. Durch zusätzliche HTTP-Integrationstests konnte die Instruction Coverage in Übung 5 von 39,72 % auf 90,11 % gesteigert werden. Die automatisierte CI-Pipeline überprüft den Build und die Tests bei Änderungen am Repository. Die Benutzeroberfläche wurde zusätzlich manuell im Browser getestet.

## 5. LLM-Integration

Während der Projektentwicklung wurden die Large Language Models (LLMs) ChatGPT und Claude unterstützend eingesetzt. Die wichtigsten Einsatzbereiche waren:

- Analyse und Optimierung der Softwarearchitektur
- Generierung und Erweiterung von JUnit-Testfällen
- Unterstützung bei der Backend- und Frontend-Entwicklung
- Analyse technischer Schulden und Softwaremetriken
- Integration von AOP und funktionaler Programmierung
- Fehlersuche anhand von CI-Protokollen

Ein konkreter Mehrwert zeigte sich bei der testgetriebenen Entwicklung des Complaint-Aggregates. Mithilfe von Claude wurden geeignete Testfälle und Verbesserungen der Domänenlogik identifiziert. ChatGPT unterstützte unter anderem die Entwicklung der HTTP-Integrationstests sowie die Umsetzung funktionaler Collection Operationen. Die generierten Vorschläge wurden kritisch bewertet, an die bestehende Projektarchitektur angepasst und durch automatisierte Tests sowie manuelle Funktionstests überprüft. Nicht alle Vorschläge wurden übernommen, um unnötige Komplexität zu vermeiden. Der LLM-Einsatz reduzierte den Entwicklungsaufwand, ersetzte jedoch weder das eigene Verständnis des Codes noch dessen technische Überprüfung.

## 6. Backend

### 6.1 Aufbau des Backends

Das Backend befindet sich im Verzeichnis `src/main/java/cityfeedback/complaint`.

Die Dateien sind in verschiedene Pakete aufgeteilt:

| Paket | Aufgabe |
| :--- | :--- |
| `api` | Bereitstellung der HTTP-Schnittstelle |
| `application` | Umsetzung der Anwendungslogik |
| `domain` | Fachliches Modell und Geschäftsregeln |
| `domain.repository` | Definition des Repository-Interfaces |
| `infrastructure` | Technische Implementierung der Speicherung |

### 6.2 API

Die Datei `BeschwerdeServer.java` stellt den HTTP-Server bereit. Dafür wird der in Java enthaltene `HttpServer` verwendet.

Folgende Endpunkte sind implementiert:

| HTTP-Methode | Endpunkt | Funktion |
| :--- | :--- | :--- |
| `GET` | `/api/beschwerden` | Alle Beschwerden abrufen |
| `POST` | `/api/beschwerden` | Eine neue Beschwerde erstellen |

Beim Erstellen einer Beschwerde werden die Formulardaten über `application/x-www-form-urlencoded` übertragen. Erwartet werden die Felder `titel`, `beschreibung` und `kategorie`.

Zusätzlich stellt der Server die Datei `index.html` als statische Startseite bereit.

Die API behandelt verschiedene Fehlerfälle:
- `400 Bad Request`: Ungültige Eingaben
- `404 Not Found`: Nicht vorhandene Ressource
- `405 Method Not Allowed`: Nicht unterstützte HTTP-Methode
- `415 Unsupported Media Type`: Nicht unterstützter Content-Type

Die maximale Größe der Formulardaten ist auf 8192 Bytes begrenzt.

### 6.3 Anwendungslogik

Die Datei `BeschwerdeService.java` enthält die zentrale Anwendungslogik für die Verwaltung von Beschwerden.

Zu den Aufgaben gehören:
- Erstellen und Speichern von Beschwerden
- Abrufen aller Beschwerden
- Abrufen einer einzelnen Beschwerde anhand ihrer ID
- Ändern des Bearbeitungsstatus
- Verarbeiten der erzeugten Domain Events

Der Service verwendet das Repository-Interface und einen Domain-Event-Handler. Dadurch ist die Anwendungslogik nicht direkt von der konkreten Speicherimplementierung abhängig.

### 6.4 Fachliches Modell

Die Datei `Complaint.java` enthält das fachliche Modell einer Beschwerde.

Eine Beschwerde besitzt folgende Attribute:

| Attribut | Datentyp | Beschreibung |
| :--- | :--- | :--- |
| `id` | `String` | Eindeutige ID der Beschwerde |
| `citizenId` | `String` | ID der erstellenden Person |
| `title` | `String` | Titel der Beschwerde |
| `description` | `String` | Beschreibung des Anliegens |
| `category` | `String` | Kategorie der Beschwerde |
| `status` | `ComplaintStatus` | Aktueller Bearbeitungsstatus |
| `createdAt` | `LocalDateTime` | Erstellungszeitpunkt |

Die Datei `ComplaintStatus.java` definiert die möglichen Bearbeitungsstatus:
- `OPEN`: Die Beschwerde wurde erstellt und ist noch offen.
- `IN_PROGRESS`: Die Beschwerde wird bearbeitet.
- `RESOLVED`: Die Beschwerde wurde abgeschlossen.

Die fachlichen Regeln und Validierungen sind im Domänenmodell umgesetzt. Dazu gehören unter anderem die Prüfung auf leere Eingaben und die Einhaltung von Mindestlängen.

### 6.5 Repository und Speicherung

Die Datei `ComplaintRepository.java` definiert die Schnittstelle für den Zugriff auf Beschwerden.

Die Datei `BeschwerdeSpeicher.java` enthält die konkrete Implementierung. Die Beschwerden werden aktuell in einer `ConcurrentHashMap` gespeichert.

Die Speicherung erfolgt ausschließlich im Arbeitsspeicher. Nach einem Neustart des Servers sind die gespeicherten Beschwerden daher nicht mehr vorhanden.

### 6.6 Domain Events

Das Backend verwendet Domain Events, um wichtige fachliche Ereignisse abzubilden.

Die folgenden Ereignisse sind implementiert:

| Datei | Bedeutung |
| :--- | :--- |
| `DomainEvent.java` | Gemeinsames Interface für Domain Events |
| `ComplaintCreated.java` | Eine neue Beschwerde wurde erstellt. |
| `ComplaintStatusChanged.java` | Der Bearbeitungsstatus einer Beschwerde wurde geändert. |


Die Datei `DomainEventHandler.java` definiert die Schnittstelle zur Verarbeitung von Ereignissen, während die Datei `LoggingDomainEventHandler.java` die Ereignisse verarbeitet und Informationen dazu in der Konsole ausgibt. Die erzeugten Ereignisse werden nach ihrer Verarbeitung aus der jeweiligen Beschwerde entfernt.

### 6.7 Dependency Injection und AOP

Für die Konfiguration der Abhängigkeiten wird Spring verwendet.

Die Datei `AopConfig.java` konfiguriert den Spring Application Context und stellt die benötigten Komponenten bereit.

Die Datei `LoggingAspect.java` enthält die aspektorientierte Protokollierung.

Dabei werden zwei Arten von Ereignissen protokolliert:
- `@Before`: Protokolliert den Aufruf von Methoden des `BeschwerdeService`.
- `@AfterThrowing`: Protokolliert Ausnahmen, die innerhalb dieser Methoden auftreten.

Dadurch wird die Protokollierung von der eigentlichen Anwendungslogik getrennt.

## 7. Zusammenarbeit der Komponenten

## 8. Qualitätssicherung und Tests

### 8.1 Automatisierte Tests

Für die Qualitätssicherung werden automatisierte Tests mit JUnit 5 eingesetzt.

Die Tests überprüfen unter anderem:
- Erstellung von Beschwerden
- Validierung der Eingaben
- Erlaubte und nicht erlaubte Statusänderungen
- Erzeugung von Domain Events
- Verarbeitung von Domain Events
- Speicherung und Abruf von Beschwerden
- Funktionen des Beschwerde-Services

Die Tests befinden sich unter `src/test/java`.

### 8.2 Testabdeckung mit JaCoCo

Zur Messung der Testabdeckung wird JaCoCo verwendet.

Der Bericht wird beim Maven-Befehl `mvn clean verify` erzeugt und befindet sich anschließend unter:

```text
target/site/jacoco/index.html
```

Der Bericht zeigt unter anderem die Abdeckung von Anweisungen und Verzweigungen. Die konkreten Werte können anhand des jeweils aktuellen Berichts ergänzt werden.

### 8.3 Softwaremetriken

Zur Untersuchung der Codequalität wurde die Erweiterung *Java Metrics* in Visual Studio Code verwendet.

Dabei wurden unter anderem folgende Kennzahlen betrachtet:
- Lines of Code (LOC)
- Halstead Length
- Halstead Vocabulary
- Halstead Volume
- Halstead Difficulty

Die Ergebnisse wurden dokumentiert und hinsichtlich der Verständlichkeit und Komplexität des Codes bewertet.

### 8.4 Technische Schulden

Die vorhandenen Backend-Dateien wurden manuell auf mögliche technische Schulden untersucht. Zusätzlich wurden Vorschläge eines Large Language Models eingeholt und bewertet.

Dabei wurden unter anderem folgende Punkte betrachtet:
- Verwendung von festen Zahlenwerten innerhalb der Validierung
- Direkter Aufruf von `LocalDateTime.now()`
- Möglichkeiten zur weiteren Verbesserung der Testbarkeit

Die vorgeschlagenen Änderungen wurden kritisch bewertet. Nicht jede mögliche Verbesserung wurde übernommen, da die bestehende Implementierung für den aktuellen Projektumfang ausreichend ist.

### 8.5 Funktionale Programmierung

Im Rahmen der Weiterentwicklung wurden ausgewählte Stellen mithilfe funktionaler Programmierung überarbeitet.

Dabei kamen unter anderem folgende Konzepte zum Einsatz:
- Stream API zur Verarbeitung von Collections
- Method References zur kompakteren Übergabe von Methoden
- Functional Interfaces zur Definition funktionaler Schnittstellen
- `Optional<T>` zur Darstellung möglicherweise fehlender Rückgabewerte

Beispiele aus dem Backend:
- Verarbeitung von Domain Events mit `forEach(eventHandler::handle)`
- Abrufen aller Beschwerden mit `stream().toList()`
- Verarbeitung von Formulardaten mit `Arrays.stream()` und `Collectors.toMap()`

`Optional<Complaint>` war bereits in der Repository- und Service-Implementierung vorhanden und wird zur Behandlung möglicherweise nicht gefundener Beschwerden verwendet.

## 9. Build, Installation und Ausführung

### 9.1 Voraussetzungen

Für die Entwicklung und Ausführung werden folgende Programme benötigt:
- Java Development Kit 17
- Apache Maven
- Visual Studio Code
- Git

### 9.2 Projekt bauen und testen

Die Maven-Befehle müssen im Verzeichnis `cityfeedback` ausgeführt werden.

Tests ausführen:

```bash
mvn test
```

Projekt vollständig bereinigen, bauen und überprüfen:

```bash
mvn clean verify
```

### 9.3 Backend starten

Zunächst können die benötigten Abhängigkeiten und das Projekt kompiliert werden:

```bash
mvn clean compile dependency:build-classpath "-Dmdep.outputFile=classpath.txt"
```

Anschließend kann der Server unter Windows mit folgendem Befehl gestartet werden:

```powershell
java -cp "target/classes;\$((Get-Content classpath.txt -Raw).Trim())" cityfeedback.complaint.api.BeschwerdeServer
```

Nach dem Start ist der Server unter Port `8080` erreichbar.

## 10. Projektorganisation und Zusammenarbeit

## 11. Grenzen, Fazit und Ausblick

## 12. Anhang
