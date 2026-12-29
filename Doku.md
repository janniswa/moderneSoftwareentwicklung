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

## 6. Technische Herausforderungen

### Testbarkeit des HTTP-Servers

Durch die Erweiterung der Anwendung um einen HTTP-Server sank zunächst die gesamte Testabdeckung. Der Server wurde refaktorisiert, sodass er innerhalb automatisierter JUnit-Tests gestartet und beendet werden kann. Zusätzliche Integrationstests verbesserten die Testabdeckung.

### Integration von Spring AOP

Eine Herausforderung bestand darin, die aspektorientierte Protokollierung in die bestehende Java-Architektur zu integrieren. Durch die Konfiguration des Spring
Application Contexts und die Verwendung eines Spring-AOP-Proxys konnten Methodenaufrufe und Ausnahmen unabhängig von der Geschäftslogik protokolliert werden.

### Fehlererkennung durch Continuous Integration

Bei der Ergänzung funktionaler Collection-Operationen in Übung 7 trat ein Kompilierungsfehler durch falsch positionierte geschweifte Klammern in der Testklasse auf. Der Fehler wurde durch die CI-Pipeline erkannt, anhand der Fehlermeldungen analysiert und behoben. Der anschließende CI-Durchlauf war erfolgreich.

## 7. Projektabschluss und Reflexion

### 7.1 Erreichte Meilensteine

Beide priorisierten Domain Events, `ComplaintCreated` und `ComplaintStatusChanged`, wurden erfolgreich implementiert und in die Benutzeroberfläche integriert.

Weitere erreichte Meilensteine sind:

- Umsetzung einer modularen DDD-orientierten Architektur
- Entwicklung einer funktionsfähigen Webanwendung
- Einrichtung einer automatisierten CI-Pipeline
- Implementierung automatisierter Tests und Coverage-Messung
- Integration von Domain Events und Spring AOP
- Anwendung funktionaler Programmierkonzepte

Aufgrund der reduzierten Teamgröße wurde der Projektumfang auf die zentralen Geschäftsprozesse
beschränkt. Eine vollständige Benutzer- und Rollenverwaltung, eine Kommentarfunktion, eine persistente Datenbank sowie ein automatisiertes Deployment wurden nicht umgesetzt.

### 7.2 Technische Innovationen

Besonders hervorzuheben ist die Kombination aus Domain-Driven Design, ereignisorientierter Verarbeitung, aspektorientierter Programmierung und funktionalen
Programmierkonzepten innerhalb einer gemeinsamen Softwarearchitektur. Diese Ansätze unterstützen die Modularität, Wartbarkeit und Erweiterbarkeit der Anwendung.

### 7.3 Lessons Learned und Fazit

Im Rahmen des Projekts haben wir gelernt, moderne Softwareentwicklungsmethoden praktisch einzusetzen und miteinander zu kombinieren.
Insbesondere die Trennung fachlicher und technischer Verantwortlichkeiten, das testgetriebene Vorgehen und die automatisierte Qualitätssicherung haben sich als wertvoll erwiesen. Der Einsatz von LLMs konnte die Entwicklung beschleunigen, erforderte jedoch eine kritische Bewertung und eigenständige Überprüfung der vorgeschlagenen Lösungen. Insgesamt wurde trotz des reduzierten Projektumfangs eine funktionsfähige und erweiterbare Anwendung entwickelt, die eine Grundlage für weitere Funktionalitäten bietet.
