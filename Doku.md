# Technische Dokumentation CityFeedback

## 1. Einleitung und Projektübersicht

### 1.1 Projektbeschreibung

CityFeedback ist eine digitale Anwendung zur Erfassung und Verwaltung von Beschwerden und Anliegen aus der Bevölkerung. Bürgerinnen und Bürger können Beschwerden einreichen, deren Bearbeitungsstatus anschließend nachvollzogen und verwaltet werden kann.

Das Projekt wird im Rahmen des Moduls Moderne Softwareentwicklung entwickelt. Dabei werden verschiedene Konzepte moderner Softwareentwicklung praktisch angewendet.

### 1.2 Zielsetzung des Projekts

Ziel des Projekts ist die Entwicklung einer modularen Anwendung, die eine strukturierte Erfassung und Bearbeitung von Bürgerbeschwerden ermöglicht.

Dabei stehen insbesondere folgende Aspekte im Vordergrund:
- Eine übersichtliche Erfassung von Beschwerden
- Die Verwaltung und Nachverfolgung des Bearbeitungsstatus
- Eine klare Trennung zwischen den einzelnen Systemkomponenten
- Eine modulare und erweiterbare Softwarearchitektur
- Die Anwendung moderner Softwareentwicklungsmethoden
- Die Sicherstellung der Softwarequalität durch automatisierte Tests

### 1.3 Projektumfangs

Die Projektarbeit konzentriert sich auf die serverseitige Implementierung. Die vorhandene HTML-Benutzeroberfläche wird über den Server bereitgestellt und ermöglicht die Interaktion mit dem Backend.

Der Schwerpunkt der nachfolgenden Dokumentation liegt jedoch auf der Backend-Architektur, den fachlichen Komponenten, der HTTP-Schnittstelle, der Ereignisverarbeitung und den eingesetzten Qualitätssicherungsmaßnahmen.


## 2. Anforderungen und fachliches Konzept


## 3. Gesamtsystem und Architektur

### 3.1 Gesamtarchitektur

CityFeedbackist modular aufgebaut. Die fachlichen Funktionen werden in getrennten Bereichen organisiert, damit die einzelnen Komponenten möglichst unabhängig voneinander entwickelt und erweitert werden können.

Das Backend orientiert sich an einer Schichtenarchitektur. Dabei werden die API, die Anwendungslogik, das fachliche Modell und die technische Infrastruktur voneinander getrennt. Die Kommunikation zwischen Benutzeroberfläche und Backend erfolgt über HTTP.

### 3.2 Backend-Architektur

Das Backend ist in verschiedene Schichtem aufgeteilt, die unterschiedliche Verantwortlichkeiten übernehmen. Die zentrale Struktur befindet sich unter `src/main/java/cityfeedback/`. Die Verantwortlichkeiten teilen sich wie folgt auf:

- API: Kommunikation mit externen Anfragen
- Application:	Steuerung der Anwendungsfälle
- Domain: Fachliche Regeln und Geschäftslogik
- Infrastructure: Technische Implementierungen, beispielsweise die Speicherung

Diese Aufteilung orientiert sich an Prinzipien des Domain-Driven Design (DDD). Fachliche Logik und technische Implementierungsdetails werden voneinander getrennt.

### 3.3 Bounded Contexts

Das fachliche Modell sieht zwei Bounded Contexts vor:

#### Identity Context

Der Identity Context ist für die Verwaltung von Benutzern und deren Rollen vorgesehen. Die entsprechenden Paketstrukturen sind im aktuellen Projekt bereits vorbereitet. Eine konkrete Implementierung der Benutzerverwaltung ist jedoch noch nicht vorhanden.

#### Complaint Management Context

Der Complaint Management Context enthält die implementierte Logik zur Verwaltung von Beschwerden. Dazu gehören die Erstellung von Beschwerden, die Validierung der Eingaben, die Verwaltung des Bearbeitungsstatus und die Verarbeitung von Domain Events.

## 4. Technische Grundlagen

### 4.1 Verwendete Technologien

| Technologie | Verwendung |
| :--- | :--- |
| Java 17 | Programmiersprache |
| Maven | Build- und Abhängigkeitsverwaltung |
| JUnit 5 | Automatisierte Tests |
| JaCoCo | Messung der Testabdeckung |
| Spring Context | Dependency Injection und Konfiguration |
| Spring AOP | Umsetzung aspektorientierter Programmierung |
| AspectJ Weaver | Unterstützung von Spring AOP |
| Visual Studio Code | Entwicklungsumgebung |
| Git und GitHub | Versionsverwaltung und Zusammenarbeit 

### 4.2 Maven-Konfiguration

Das Projekt verwendet Maven zur Verwaltung der Abhängigkeiten und zum Ausführen der Build- und Testprozesse. Die wichtigsten Einstellungen in der `pom.xml` sind:

| Einstellung | Wert |
| :--- | :--- |
| groupId | de.cityfeedback |
| artifactId | cityfeedback |
| version | 1.0-SNAPSHOT |
| Java-Version | 17 |
| JUnit Jupiter | 5.11.4 |
| Spring Context | 6.2.8 |
| Spring AOP | 6.2.8 |
| AspectJ Weaver | 1.9.24 |
| Maven Compiler Plugin | 3.13.0 |
| Maven Surfire Plugin | 3.5.2 |
| JaCoCo | 0.8.16 

JaCoCo ist so konfiguriert, dass während der Tests die Testabdeckung erfasst und während der Maven-Phase `verify` ein entsprechender Bericht erstellt wird.

## 5. Frontend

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