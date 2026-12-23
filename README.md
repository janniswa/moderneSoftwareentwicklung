# Git Beginner Guide

## Was ist Git?
Git ist ein kostenloses, verteiltes Versionskontrollsystem. Es speichert die Historie eines Projektes und ermöglicht, Änderungen nachzuvollziehen, frühere Versionen wiederherzustellen und parallel an neuen Funktionen zu arbeiten.

### Vorteile von Git
- Versionskontrolle: Änderungen bleiben nachvollziehbar.
- Sicherheit: Frühere Projektstände können wiederhergestellt werden.
- Zusammenarbeit: Mehrere Entwickler können gleichzeitig am selben Projekt arbeiten.
- Parallele Entwicklung: Neue Funktionen lassen sich in separaten Branches entwickeln.
- Dokumentation: Commits zeigen, was geändert wurde und warum.
- Flexibilität: Git funktioniert auch ohne Internetverbindung mit einem lokalen Repository.

## Grundlagen
| Begriff | Bedeutung |
|---|---|
| Repository (Repo) | Projekt mit Dateien und Versionsgeschichte |
| Working Directory | Arbeitsverzeichnis, in dem du Dateien bearbeitest |
| Staging Area | Bereich, in dem du Änderungen für den nächsten Commit auswählst |
| Commit | Gespeicherter Projektstand mit einer Beschreibung |
| Branch | Separater Entwicklungszweig |
| Merge | Zusammenführen von Änderungen aus verschiedenen Branches |
| Remote Repository | Entferntes Repository, beispielsweise auf GitHub |
| Push | Lokale Commits zum Remote Repository übertragen |
| Pull | Änderungen aus einem Remote Repository abrufen und integrieren |
| Clone | Eine vorhandene Repository-Kopie erstellen |

## Grundlegende Git-Befehle

Die folgenden Befehle gehören zu den wichtigsten Git-Kommandos:

- `git init`  
  Erstellt ein neues lokales Git-Repository.

- `git clone <repository-url>`  
  Erstellt eine lokale Kopie eines vorhandenen Remote-Repositories.

- `git status`  
  Zeigt an, welche Dateien verändert wurden und welchen Status sie haben.

- `git add <datei>`  
  Fügt eine neue oder geänderte Datei zur Staging Area hinzu.

- `git commit -m "Nachricht"`  
  Speichert die vorgemerkten Änderungen als neuen Commit im lokalen Repository.

- `git push`  
  Überträgt lokale Commits in das Remote-Repository.

- `git pull`  
  Lädt Änderungen aus dem Remote-Repository und integriert sie in den aktuellen Branch.

### Branches und ihre Nutzung

Ein Branch ist ein separater Entwicklungszweig innerhalb eines Git-Repositories. Branches ermöglichen es, unabhängig vom Haupt-Branch (`main`) an neuen Funktionen oder Änderungen zu arbeiten. Dadurch können mehrere Teammitglieder gleichzeitig entwickeln, ohne sich gegenseitig zu beeinflussen.

Wichtige Befehle für die Arbeit mit Branches:

- `git branch` – Zeigt alle lokalen Branches an.
- `git switch -c feature-name` – Erstellt einen neuen Branch und wechselt direkt dorthin.
- `git switch main` – Wechselt zurück zum Haupt-Branch.
- `git push -u origin feature-name` – Überträgt den neuen Branch zum Remote-Repository.

**Typischer Workflow:**

1. Den aktuellen Stand des `main`-Branches mit `git pull` abrufen.
2. Einen neuen Branch für die geplante Änderung erstellen.
3. Änderungen durchführen und mit `git add` und `git commit` speichern.
4. Den Branch mit `git push` zu GitHub übertragen.
5. Einen Pull Request erstellen, um die Änderungen überprüfen und anschließend zusammenführen zu lassen.

### Merge

Beim Merge werden Änderungen aus verschiedenen Branches zusammengeführt. Beispielsweise kann eine fertig entwickelte Funktion aus einem Feature-Branch in den `main`-Branch übernommen werden.

Ein Merge kann lokal mit `git merge <branch-name>` oder direkt über einen Pull Request auf GitHub durchgeführt werden.

In unserem Projekt verwenden wir Pull Requests. Dadurch können Änderungen vor dem Zusammenführen von einem anderen Teammitglied überprüft werden. Nach erfolgreichem Review wird der Branch in den Haupt-Branch gemerged.

### Umgang mit Merge-Konflikten

Ein Merge-Konflikt entsteht, wenn Git Änderungen aus zwei Branches nicht automatisch zusammenführen kann. Dies passiert beispielsweise, wenn zwei Teammitglieder dieselbe Zeile einer Datei unterschiedlich bearbeiten.

**So kann ein Merge-Konflikt gelöst werden:**

1. Mit `git status` prüfen, welche Dateien betroffen sind.
2. Die betroffenen Dateien öffnen und die widersprüchlichen Änderungen vergleichen.
3. Entscheiden, welche Änderungen übernommen werden sollen, und die Konfliktmarkierungen entfernen.
4. Die korrigierten Dateien mit `git add` zur Staging Area hinzufügen.
5. Den Merge mit `git commit` abschließen, sofern Git nicht bereits einen anderen Abschlussschritt vorgibt.

Merge-Konflikte lassen sich reduzieren, indem Teammitglieder regelmäßig Änderungen abrufen, in eigenen Branches arbeiten und Änderungen frühzeitig über Pull Requests zusammenführen.

##  Local Repository vs. Remote Repository
Ein **Local Repository** befindet sich auf dem eigenen Rechner. Änderungen können dort bearbeitet, zur Staging Area hinzugefügt und anschließend mit einem Commit gespeichert werden. Dafür ist keine dauerhafte Internetverbindung notwendig.

Ein **Remote Repository** liegt auf einem entfernten Server, beispielsweise bei GitHub. Es dient dazu, den aktuellen Projektstand mit anderen Teammitgliedern zu teilen und gemeinsam am Projekt zu arbeiten.

Die wichtigsten Vorgänge zwischen beiden Repositorys sind:

- `git clone`: Erstellt eine lokale Kopie eines Remote-Repositories.
- `git push`: Überträgt lokale Commits zum Remote-Repository.
- `git pull`: Ruft Änderungen aus dem Remote-Repository ab und integriert sie in den lokalen Branch.

### Git mit IntelliJ/PyCharm

IntelliJ IDEA und PyCharm bieten eine grafische Git-Integration. Dadurch können viele typische Git-Aufgaben direkt über die Entwicklungsumgebung ausgeführt werden.

Zum Beispiel können:

- Remote-Repositories geklont werden,
- Änderungen an Dateien angezeigt werden,
- Commits erstellt werden,
- Branches angelegt und gewechselt werden,
- Änderungen mit `push` zu GitHub übertragen werden,
- neue Änderungen mit `pull` aus dem Remote-Repository geladen werden.

Die eigentliche Arbeit an den Dateien findet dabei im lokalen Repository statt. GitHub dient als Remote-Repository für den Austausch und die Zusammenarbeit im Team.

## Plattformen und Tools

Für die Arbeit mit Git gibt es verschiedene Plattformen und Werkzeuge, welche die Versionsverwaltung und Zusammenarbeit erleichtern.

- **GitHub:** Eine Plattform zum Speichern und gemeinsamen Bearbeiten von Git-Repositories. GitHub ermöglicht unter anderem die Verwaltung von Branches, Pull Requests, Code Reviews und Issues.
- **GitLab:** Eine Alternative zu GitHub mit ähnlichen Funktionen zur Zusammenarbeit und Versionsverwaltung. Zusätzlich bietet GitLab integrierte Möglichkeiten für CI/CD.
- **Git Bash:** Eine Kommandozeilenumgebung, mit der Git-Befehle insbesondere unter Windows ausgeführt werden können.
- **GitHub Desktop:** Eine grafische Benutzeroberfläche, über die typische Git-Aktionen wie Commits, Branch-Wechsel und Push/Pull ohne Kommandozeile durchgeführt werden können.
- **IntelliJ IDEA / PyCharm:** Entwicklungsumgebungen mit integrierter Git-Unterstützung. Sie ermöglichen beispielsweise das Erstellen von Commits, die Verwaltung von Branches und das Synchronisieren mit Remote-Repositories.

Für unser Projekt **CityFeedback** verwenden wir GitHub als zentrale Plattform zur Versionsverwaltung. Die Entwicklung erfolgt in eigenen Branches. Änderungen werden anschließend über Pull Requests überprüft und in den `main`-Branch integriert.

---------------------------------------------------------------------------------------------------------------------------------------------------------------
# Übung 2 – CI/CD

## Grundlagen und Nutzen von CI/CD

**Continuous Integration (CI)** bedeutet, dass Änderungen am Quellcode regelmäßig in ein gemeinsames Repository integriert und automatisch überprüft werden. Beispielsweise kann bei jedem Push oder Pull Request ein automatischer Build gestartet werden. Dadurch lassen sich Integrationsprobleme frühzeitig erkennen.

**Continuous Deployment (CD)** geht einen Schritt weiter. Erfolgreich geprüfte Änderungen können automatisch auf einer Hosting-Plattform bereitgestellt werden, sodass die aktuelle Version der Anwendung verfügbar ist.

### Nutzen für CityFeedback

Für unser Projekt CityFeedback bietet CI/CD folgende Vorteile:

- **Frühzeitige Fehlererkennung:** Probleme beim Zusammenführen von Änderungen können schneller erkannt werden.
- **Einfachere Zusammenarbeit:** Änderungen der Teammitglieder werden über GitHub und Pull Requests nachvollziehbar integriert.
- **Automatisierung:** Wiederkehrende Schritte wie das Bauen der Anwendung müssen nicht jedes Mal manuell ausgeführt werden.
- **Nachvollziehbarkeit:** GitHub Actions dokumentiert die Ergebnisse der Pipeline.
- **Spätere Erweiterbarkeit:** Die Pipeline kann zukünftig um zusätzliche Qualitätssicherungsmaßnahmen und ein automatisches Deployment erweitert werden.

Wir verwenden GitHub Actions zur Ausführung unserer CI-Pipeline. Neben dem automatischen Maven-Build werden seit Übung 4 auch die vorhandenen JUnit-Tests automatisch ausgeführt. Ein automatisches Deployment ist für eine spätere Projektphase vorgesehen.

## Verwendete CI/CD-Plattform

Für die Continuous-Integration-Pipeline verwenden wir **GitHub Actions**.

Die Wahl fiel auf GitHub Actions, da sich unser Repository bereits auf GitHub befindet und die CI-Pipeline dadurch direkt in die bestehende Entwicklungsumgebung integriert werden kann. Ein zusätzlicher externer CI-Server muss dadurch nicht eingerichtet oder verwaltet werden.

Die Konfiguration der Pipeline befindet sich im Repository unter:

`.github/workflows/ci.yml`

Status: ![Java CI](https://github.com/janniswa/moderneSoftwareentwicklung/actions/workflows/ci.yml/badge.svg)

## Aktueller Ablauf der CI-Pipeline

Für die automatisierte Continuous Integration verwenden wir GitHub Actions in Verbindung mit Java 17 und Maven.

Die Pipeline wird automatisch gestartet, wenn Änderungen in das Repository gepusht werden oder ein Pull Request erstellt beziehungsweise aktualisiert wird.

Der Ablauf besteht aus folgenden Schritten:

1. **Workflow starten:** GitHub Actions erkennt einen Push oder Pull Request und startet automatisch die CI-Pipeline.
2. **Repository auschecken:** Der aktuelle Quellcode wird mit `actions/checkout` geladen.
3. **Java einrichten:** Die Entwicklungsumgebung wird mit Java 17 vorbereitet.
4. **Maven-Build und Tests ausführen:** Maven kompiliert den Java-Code im Projektordner cityfeedback und führt anschließend die vorhandenen JUnit-Tests automatisch aus.
5. **Ergebnis anzeigen:** GitHub Actions zeigt an, ob die Pipeline erfolgreich durchgelaufen ist.

Der Maven-Build wird mit folgendem Befehl ausgeführt:

`mvn -B clean verify`

Seit Übung 4 werden die vorhandenen JUnit-Tests beim Maven-Build automatisch ausgeführt. Hierfür verwenden wir den Befehl `mvn -B clean verify`.

Die erfolgreiche Ausführung wurde über GitHub Actions überprüft. Dabei wurden alle 30 JUnit-Tests erfolgreich abgeschlossen (0 Fehler, 0 fehlgeschlagene Tests, 0 übersprungene Tests). Der Workflow endete mit `BUILD SUCCESS`.

Damit werden sowohl der Maven-Build als auch die automatisierten Tests über die CI-Pipeline ausgeführt. Die weitere Implementierung der CityFeedback-Anwendung erfolgt im weiteren Projektverlauf.

## Geplante Erweiterungen der CI-Pipeline

Im weiteren Projektverlauf soll die Pipeline schrittweise erweitert werden.

Geplant sind insbesondere:

- Erweiterung der bestehenden automatisierten JUnit-Tests bei neuen Funktionen,
- gegebenenfalls zusätzliche Qualitätssicherungsmaßnahmen wie Linting oder Code-Coverage-Auswertungen,
- langfristig die Verknüpfung der CI-Pipeline mit einem automatisierten Deployment.

Ein automatisches Deployment ist zum aktuellen Zeitpunkt noch nicht umgesetzt. Das geplante Deployment-Konzept wird im folgenden Abschnitt beschrieben.

## Geplantes Deployment-Konzept

Für die spätere Bereitstellung von CityFeedback wird aktuell ein cloudbasiertes Deployment in Betracht gezogen.

Als mögliche Plattform wird derzeit **Render** betrachtet. Die Anwendung soll weiterhin über GitHub verwaltet und der bestehende GitHub-Actions-Workflow für die Continuous Integration genutzt werden.

Ein möglicher zukünftiger Deployment-Ablauf könnte wie folgt aussehen:

1. Änderungen werden zunächst in einem eigenen Git-Branch entwickelt.
2. Die Änderungen werden über einen Pull Request in das Repository eingebracht.
3. GitHub Actions führt die konfigurierte CI-Pipeline aus.
4. Nach erfolgreicher Prüfung wird der Pull Request in den `main`-Branch gemerged.
5. Änderungen am `main`-Branch könnten anschließend ein automatisches Deployment auf Render auslösen.
6. Render stellt die aktuelle Version der CityFeedback-Anwendung als Webanwendung bereit.
7. Für die persistente Speicherung der Anwendungsdaten könnte eine PostgreSQL-Datenbank verwendet werden.

Der geplante Ablauf lässt sich vereinfacht folgendermaßen darstellen:

`Entwicklung → GitHub Branch → Pull Request → GitHub Actions → main → Render → CityFeedback → PostgreSQL`

### Vorteile

Die Verwendung von Render bietet für das Projekt mehrere mögliche Vorteile:

- direkte Anbindung an ein GitHub-Repository,
- Unterstützung automatischer Deployments,
- geeignet für die Bereitstellung von Webanwendungen,
- Möglichkeit, eine PostgreSQL-Datenbank für die persistente Speicherung einzusetzen,
- überschaubare Infrastruktur für ein Hochschulprojekt.

### Nachteile und offene Punkte

Gleichzeitig müssen einige Aspekte berücksichtigt werden:

- Abhängigkeit von einem externen Cloud-Anbieter,
- die konkrete Deployment-Konfiguration hängt vom später eingesetzten Technologie-Stack ab,
- Kosten, Skalierbarkeit und Plattformbedingungen müssten bei einer langfristigen Nutzung erneut bewertet werden.

### Vorläufige Entscheidung

Das beschriebene Deployment mit **Render und PostgreSQL stellt aktuell lediglich eine mögliche Lösung dar und ist noch keine endgültige Technologieentscheidung**.

Im weiteren Projektverlauf soll geprüft werden, ob diese Variante zum tatsächlich verwendeten Technologie-Stack und zu den Anforderungen von CityFeedback passt. Bei Bedarf kann die Deployment-Plattform entsprechend angepasst werden.

---------------------------------------------------------------------------------------------------------------------------------------------------------------
# Übung 3 – Systemarchitektur

## 01 Event Storming

Die Event-Storming-Session dient dazu, die wichtigsten Abläufe im Projekt sichtbar zu machen. Dabei wurden folgende Events identifiziert und den notwendigen Interaktionen bzw. Triggern zugeordnet:

### 1. UserRegistered
Dieses Event wird ausgelöst, wenn sich ein neuer Bürger erfolgreich bei CityFeedback registriert hat. Der Benutzer wird im System angelegt und kann anschließend die Funktionen der Anwendung nutzen.

### 2. UserLoggedIn
Dieses Event wird ausgelöst, wenn sich ein Benutzer erfolgreich im System anmeldet. Der Benutzer erhält Zugriff auf die für seine Rolle verfügbaren Funktionen.

### 3. ComplaintCreated
Dieses Event wird ausgelöst, wenn ein Bürger eine neue Beschwerde erstellt und diese erfolgreich im System gespeichert wurde. Die Beschwerde kann anschließend von der Verwaltung eingesehen und bearbeitet werden.

### 4. CommentAdded
Dieses Event wird ausgelöst, wenn ein Verwaltungsmitarbeiter einen Kommentar zu einer bestehenden Beschwerde hinzufügt. Dadurch können Details zur Schließung oder weiteren Bearbeitung festgehalten werden. Der Bürger kann die Kommentare anschließend einsehen.

### 5. ComplaintStatusChanged
Dieses Event wird ausgelöst, wenn sich der Bearbeitungsstatus einer Beschwerde ändert. Dies kann beispielsweise der Wechsel von „Offen“ (`OPEN`) zu „In Bearbeitung“ (`IN_PROGRESS`) sein. Das Event dokumentiert den aktuellen Fortschritt der Bearbeitung, ohne dass die Beschwerde bereits abgeschlossen sein muss.

### 6. ComplaintResolved
Dieses Event wird ausgelöst, wenn die Verwaltung eine Beschwerde erfolgreich bearbeitet und das Anliegen des Bürgers als gelöst betrachtet. Damit ist der Bearbeitungsprozess der Beschwerde abgeschlossen. Das Event kennzeichnet den erfolgreichen Abschluss und kann beispielsweise dazu genutzt werden, den Bürger über die Lösung seines Anliegens zu informieren.

Die Events zeigen den Lebenszyklus einer Beschwerde von der Erstellung bis zur Lösung:

[Abbildung: Event Storming Eventübersicht](docs/exercise-03/01-event-stroming/Event-Storming_Events.png)

Im weiteren Verlauf haben wir die Events den fachlichen Verantwortungsbereichen zugeordnet. Dabei wurde deutlich, dass die Benutzerverwaltung zum Identity Context gehört, während die Erstellung und Bearbeitung von Beschwerden einschließlich der Kommentare dem Complaint Management Context zugeordnet wird.

Das entstandene Event-Storming-Diagramm veranschaulicht die wichtigsten Abläufe und bildet die Grundlage für unser Domänenmodell sowie die Identifikation der Bounded Contexts.

[Abbildung: Event Storming Prozess](docs/exercise-03/01-event-stroming/Event-Storming_Prozess.png)

## 02 Domänenmodell

Das Domänenmodell für CityFeedback wurde als UML-Klassendiagramm
mit PlantUML erstellt.

Es umfasst die Entities User, Complaint und Comment sowie die
Enums UserRole und ComplaintStatus.

Das Diagramm stellt die Attribute, Methoden, Beziehungen und
Kardinalitäten der wichtigsten Domänenobjekte dar.

- [UML-Klassendiagramm](docs/exercise-03/02-domain-model/DomainModel.png)
- [PlantUML-Quelldatei](docs/exercise-03/02-domain-model/domain-model.puml)


## 03 Bounded Contexts

Auf Grundlage des erstellten Domänenmodells wird CityFeedback in zwei Bounded Contexts unterteilt. Dadurch werden die fachlichen Verantwortlichkeiten klar voneinander abgegrenzt und die Komplexität der Anwendung reduziert. Die Aufteilung orientiert sich an den im Domänenmodell definierten Entitäten, Aggregates und deren Beziehungen.

### Identity Context

Der Identity Context ist für die Verwaltung der Benutzer zuständig. Die zentrale Entity und gleichzeitig der Aggregate Root ist User. Ein Benutzer besitzt Attribute wie eine ID, einen Namen, eine E-Mail-Adresse, einen Passwort-Hash und eine Benutzerrolle. Die Rollen werden durch das Enum UserRole mit den Ausprägungen CITIZEN und EMPLOYEE festgelegt. Der Context ist für die Registrierung und Anmeldung sowie die Verwaltung der Benutzerrollen verantwortlich.

### Complaint Management Context

Der Complaint Management Context bildet den zentralen fachlichen Bereich von CityFeedback. Die Entity Complaint ist gleichzeitig der Aggregate Root und verwaltet die wesentlichen Informationen einer Beschwerde. Dazu gehören unter anderem Titel, Beschreibung, Kategorie, Status und Erstellungszeitpunkt. Die Entity Comment ist dem Complaint Aggregate untergeordnet und wird direkt einer Beschwerde zugeordnet. Dadurch liegen sowohl die Verwaltung der Beschwerden als auch die zugehörigen Kommentare und Statusänderungen vollständig in diesem Context. Der Beschwerdestatus wird durch das Enum ComplaintStatus mit den Werten OPEN, IN_PROGRESS und RESOLVED abgebildet.

### Beziehungen zwischen den Bounded Contexts

Der Identity Context stellt die Benutzerinformationen und Rollen bereit, die im Complaint Management Context benötigt werden. So kann beispielsweise geprüft werden, ob ein Benutzer als Bürger eine Beschwerde erstellen oder als Mitarbeiter einen Kommentar verfassen darf. Die beiden Contexts besitzen damit klar getrennte Verantwortlichkeiten, arbeiten bei der Zuordnung von Benutzern zu Beschwerden und Kommentaren jedoch zusammen.

### Darstellung der Bounded Contexts

Die folgende Abbildung zeigt die Aufteilung von CityFeedback in den Identity Context und den Complaint Management Context sowie deren fachliche Beziehungen. Die Zuordnung der Kommentare zum Complaint Management Context entspricht dabei der Struktur des erstellten Domänenmodells.

[Abbildung: Bounded Contexts](docs/exercise-03/03-bounded-context/Bounded_Contexts.png)

## 04 Entitäten und Aggregate

Für CityFeedback wurden zwei zentrale Aggregate definiert:

- User Aggregate mit User als Aggregate Root
- Complaint Aggregate mit Complaint als Aggregate Root und
  Comment als untergeordneter Entity

Die detaillierte Dokumentation beschreibt die Attribute,
Methoden, Beziehungen, fachlichen Regeln und
Konsistenzgrenzen der Aggregate.

[Dokumentation: Entities und Aggregates](docs/exercise-03/04-entities-aggregates/entities-aggregates.md)


## 05 Domain Services und Repositories

### 05.1 Services (Anwendungsservices)

Für CityFeedback werden zwei Anwendungsservices vorgesehen,
die die Abläufe zwischen den Domänenobjekten und Repositories
koordinieren.

Die eigentlichen fachlichen Regeln werden möglichst direkt
in den Aggregates umgesetzt. Ein zusätzlicher Domain Service
ist für die bisherigen Anwendungsfälle nicht erforderlich.

#### AuthenticationService (Identity Context)

Der AuthenticationService gehört zum Identity Context und
ist für die Registrierung und Anmeldung von Benutzern zuständig.

- `register(name, email, password, role)` – Registriert einen neuen Benutzer und speichert dessen Passwort ausschließlich als sicheren Hash.
- `login(email, password)` – Überprüft die Anmeldedaten.

#### ComplaintService (Complaint Management Context)

Der ComplaintService gehört zum Complaint Management Context
und koordiniert die Erstellung und Bearbeitung von Beschwerden.

- `createComplaint(userId, title, description, category)` – Erstellt und speichert eine neue Beschwerde.
- `getComplaintById(id)` – Ruft eine Beschwerde anhand ihrer ID ab.
- `getComplaintsByUserId(userId)` – Ruft die Beschwerden eines Benutzers ab.
- `changeStatus(complaintId, newStatus)` – Ändert den Bearbeitungsstatus einer Beschwerde.
- `resolveComplaint(complaintId)` – Markiert eine Beschwerde als erledigt.
- `addComment(complaintId, employeeId, text)` – Fügt einer bestehenden Beschwerde einen Kommentar eines Verwaltungsmitarbeiters hinzu.

Der ComplaintService prüft die erforderlichen Berechtigungen,
lädt die betreffende Beschwerde über das ComplaintRepository,
ruft die entsprechenden Methoden der Aggregate Root
`Complaint` auf und speichert anschließend die Änderungen.

Die fachlichen Methoden `changeStatus()`, `resolve()` und
`addComment()` bleiben dabei innerhalb des Complaint Aggregates.


### 05.2 Repositories

Repositories übernehmen die Speicherung und Abfrage der Domänenobjekte.

#### UserRepository (Identity Context)
Das UserRepository gehört zum Identity Context und verwaltet die Benutzer.

- save(user) – Speichert einen Benutzer.
- findById(id) – Sucht einen Benutzer anhand seiner ID.
- findByEmail(email) – Sucht einen Benutzer anhand seiner E-Mail-Adresse.

#### ComplaintRepository (Complaint Management Context)
Das ComplaintRepository gehört zum Complaint Management Context und verwaltet die Beschwerden.

- save(complaint) – Speichert eine Beschwerde.
- findById(id) – Sucht eine Beschwerde anhand ihrer ID.
- findAll() – Ruft alle Beschwerden ab.
- findByUserId(userId) – Ruft die Beschwerden eines Benutzers ab.

Ein separates CommentRepository ist nicht erforderlich, da Kommentare als untergeordnete Entities zum Complaint-Aggregate gehören und gemeinsam mit der Beschwerde verwaltet werden.

## 06  Implementierungsstrategie

### 06.1 Geplante Projektstruktur
Die Anwendung wird mit Java und Maven umgesetzt. Die beiden Bounded Contexts Identity und Complaint Management werden jeweils in drei Bereiche unterteilt:

- domain: Entities, Enums, Domain Events und Repository-Schnittstellen.
- application: Services zur Koordination der Anwendungsfälle.
- infrastructure: Technische Implementierungen, beispielsweise für die Datenspeicherung.

Vorgeschlagene Package-Struktur:


```text
cityfeedback/
├── identity/
│   ├── domain/
│   ├── application/
│   └── infrastructure/
│
└── complaint/
    ├── domain/
    ├── application/
    └── infrastructure/
```


### 06.2 Beispiel einer Domain-Klasse

Die Klasse Complaint bildet den Aggregate Root des Complaint-Aggregates. Sie verwaltet die Beschwerdedaten und die zugehörigen Kommentare.

Beispielhafte Java-Implementierung:

```java
public class Complaint {

    private final String id;
    private final String citizenId;
    private final String title;
    private final String description;
    private final String category;
    private ComplaintStatus status;
    private final LocalDateTime createdAt;

    private final List<Comment> comments = new ArrayList<>();

    public Complaint(String id, String citizenId,
                     String title, String description,
                     String category) {

        if (title == null || title.trim().length() < 3) {
            throw new IllegalArgumentException(
                "Titel muss mindestens 3 Zeichen enthalten.");
        }

        if (description == null || description.trim().length() < 10) {
            throw new IllegalArgumentException(
                "Beschreibung muss mindestens 10 Zeichen enthalten.");
        }

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException(
                "Kategorie muss angegeben werden.");
        }

        this.id = id;
        this.citizenId = citizenId;
        this.title = title.trim();
        this.description = description.trim();
        this.category = category;
        this.status = ComplaintStatus.OPEN;
        this.createdAt = LocalDateTime.now();
    }

    public void changeStatus(ComplaintStatus newStatus) {
        this.status = newStatus;
    }

    public void resolve() {
        this.status = ComplaintStatus.RESOLVED;
    }

    public void addComment(Comment comment) {
        this.comments.add(comment);
    }
}
```

Das Beispiel zeigt, dass die Validierung direkt bei der Erstellung erfolgt und Statusänderungen sowie Kommentare über Methoden des Complaint-Aggregates verwaltet werden.

### 06.3 Testbarkeit und Modularität

Für die Umsetzung werden Maven als Build-Tool und JUnit 5 als Testframework verwendet. Die Entwicklung erfolgt nach dem Test-Driven-Development-Prinzip: Zuerst werden Tests geschrieben, anschließend wird die passende Implementierung erstellt und abschließend refaktorisiert. Durch die Trennung der fachlichen Logik von technischen Komponenten können die einzelnen Bereiche unabhängig getestet werden. GitHub Actions führt die automatisierten Tests bei jedem Push und Pull Request aus.


### 06.4 Geplante Implementierungsreihenfolge

Die Implementierung von CityFeedback erfolgt schrittweise auf
Grundlage der definierten Domain Events und Bounded Contexts.

Wir beginnen mit der zentralen Domänenlogik und erweitern
anschließend die Anwendung um weitere Funktionen.

1. **ComplaintCreated – Beschwerde erstellen**
   - Complaint-Entity mit Validierung implementieren.
   - Titel, Beschreibung und Kategorie überprüfen.
   - Automatisierte JUnit-Tests erstellen.
   - Neue Beschwerden erhalten den Status OPEN.

2. **UserRegistered und UserLoggedIn – Benutzerverwaltung**
   - User-Entity und UserRole implementieren.
   - Registrierung und Anmeldung vorbereiten.
   - Passwörter ausschließlich als sichere Hashes speichern.
   - Benutzerrollen bei der Anmeldung berücksichtigen.

3. **ComplaintStatusChanged – Statusänderung**
   - Die Methode changeStatus() implementieren.
   - Gültige Statuswerte und Statuswechsel überprüfen.
   - Berechtigungen für Verwaltungsmitarbeiter berücksichtigen.
   - Passende Unit-Tests erstellen.

4. **CommentAdded – Kommentare hinzufügen**
   - Comment-Entity implementieren.
   - Kommentare über Complaint.addComment() hinzufügen.
   - Sicherstellen, dass nur Verwaltungsmitarbeiter
     Kommentare erstellen dürfen.
   - Die Kommentarfunktion mit Unit-Tests absichern.

5. **ComplaintResolved – Beschwerde abschließen**
   - Die Methode resolve() implementieren.
   - Den Status auf RESOLVED setzen.
   - Den fachlichen Abschluss einer Beschwerde abbilden.
   - Den Abschluss mit Unit-Tests überprüfen.

Die Implementierung erfolgt nach dem TDD-Prinzip:
Zuerst werden Tests geschrieben, anschließend wird die
Domänenlogik implementiert und danach bei Bedarf refaktorisiert.

Die Aggregate Roots User und Complaint bilden die Grundlage.
Repositories und Anwendungsservices werden schrittweise ergänzt,
um die fachlichen Abläufe miteinander zu verbinden.

Die Benutzeroberfläche wird in einer späteren Projektphase
entwickelt.

### 06.5 Zusammenfassung

Die gewählte Architektur trennt die fachlichen Verantwortlichkeiten und ermöglicht eine modulare Entwicklung. Das Complaint-Aggregate bildet den Kern der Anwendung. Durch Java, Maven, JUnit 5 und die CI-Pipeline soll CityFeedback wartbar, testbar und erweiterbar bleiben.

---------------------------------------------------------------------------------------------------------------------------------------------------------------
# Übung 4 –  Advanced Java, Test-Driven Design (TDD) und LLM-gestütztes Entwickeln

## 01 LLM Review der Implementierungsstrategie

Für das Review unserer Implementierungsstrategie aus Übung 3 haben wir Claude die beiden Bounded Contexts Identity und Complaint Management sowie das geplante Complaint-Aggregate vorgestellt.
Claude schlug fünf Verbesserungen zu Factory-Methode, Validierung, Domain Events, Testbarkeit und Entwicklungsreihenfolge vor, die wir kritisch bewertet haben. 

Als wichtigste Domain Events priorisieren wir `ComplaintCreated` (Beschwerde erstellt) und `ComplaintStatusChanged` (Beschwerdestatus geändert), weil sie den zentralen Ablauf unserer Anwendung abbilden.
Auf Basis des Reviews setzen wir zunächst `ComplaintCreated` testgetrieben um, prüfen anschließend die Statuswechsel und ergänzen Benutzerverwaltung sowie Kommentare schrittweise.

Übernommen haben wir die statische Factory-Methode `Complaint.create()`, die Validierung im Aggregate, das `ComplaintCreated`-Event als Java-Record sowie JUnit-Tests vor der eigentlichen Implementierung.
Zusätzliche Value Objects, Fakes und eine komplexe Event-Veröffentlichung haben wir wegen des geringen Mehrwerts für den aktuellen Projektumfang zunächst zurückgestellt.

Folgenden Prompt haben wir verwendet

> Wir entwickeln im Rahmen unseres Projekts „CityFeedback“ eine Anwendung, mit der Bürger Beschwerden einreichen und Mitarbeiter der Stadt diese bearbeiten können.
> Unsere bisherige Architektur basiert auf zwei Bounded Contexts:
> - Identity Context: Verwaltung von Benutzern und Rollen.
> - Complaint Management Context: Verwaltung von Beschwerden und deren Status.
> 
> Das Aggregate Root im Complaint Management Context ist Complaint. Eine Beschwerde besitzt folgende Attribute: ID, CitizenId, Titel, Beschreibung, Kategorie, Status und Erstellungsdatum. Der initiale Status ist OPEN.
> Bei der Erstellung einer Beschwerde soll das Domain Event ComplaintCreated entstehen. Die Eingaben Titel, Beschreibung und Kategorie müssen validiert werden.
> Wir möchten die Anwendung mit Java entwickeln und JUnit 5 für Tests verwenden. Dabei wollen wir testgetrieben vorgehen (TDD).
> Bitte überprüfe unsere bisherige Implementierungsstrategie kritisch und mache mindestens drei konkrete Verbesserungsvorschläge. Berücksichtige dabei insbesondere:
> 1. Aufbau und Verantwortlichkeiten des Complaint-Aggregates
> 2. Validierung der Eingaben
> 3. Erstellung und Behandlung des Domain Events
> 4. Testbarkeit und sinnvolle JUnit-Tests
> 5. Eine geeignete Reihenfolge der Implementierung
> Begründe deine Vorschläge und erkläre jeweils, welche Vor- und Nachteile sie haben. Berücksichtige, dass wir zunächst nur die Beschwerdeerstellung umsetzen und die Lösung nicht unnötig komplex gestalten möchten.

Als Antwort erhielten wir 5 Verbesserungsvorschläge [vollständige Antwort siehe hier](docs/exercise-04/01-llm-analyse/01_Claude_Analyse.pdf)

### Kritische Bewertung der fünf Claude-Vorschläge

| Claude-Vorschlag | Bewertung und Entscheidung | Begründung |
|---|---|---|
| **1. Factory & Value Objects** | Teilweise übernehmen | Eine einfache Factory-Methode zur Erstellung einer Beschwerde ist sinnvoll. Auf zusätzliche Value Objects und einen aufwendigen Aufbau verzichten wir, da diese für die aktuelle Funktionalität keinen ausreichenden Mehrwert bieten. |
| **2. Domänenvalidierung** | Übernehmen, aber einfach halten | Die wichtigsten Eingaben wie Titel, Beschreibung und Kategorie werden direkt bei der Erstellung geprüft. Eine aufwendige Validierungslogik oder das gleichzeitige Sammeln mehrerer Fehler ist für unser Projekt nicht notwendig. |
| **3. Domain Events** | Vereinfachte Umsetzung | Das Event `ComplaintCreated` wird bei erfolgreicher Erstellung berücksichtigt. Auf eine komplexe Event-Veröffentlichung oder ein eigenes Event-System verzichten wir, da zunächst nur die Entstehung des Events gezeigt werden soll. |
| **4. TDD & Fakes** | TDD übernehmen, Fakes zunächst weglassen | Wir schreiben unsere JUnit-Tests vor der Implementierung und prüfen gültige sowie ungültige Eingaben. Auf Fakes verzichten wir zunächst, da wir bei der Beschwerdeerstellung keine aufwendigen Abhängigkeiten simulieren müssen. |
| **5. Inside-out-Entwicklung** | Übernehmen | Wir beginnen mit der Domänenlogik und den zugehörigen Tests. Danach ergänzen wir den Application Service. Eine frühzeitige Umsetzung der Infrastruktur ist nicht notwendig. |


## 02 Testfälle mit LLM

### Bewertung der Testfälle mit LLM

Für die Entwicklung der ersten Domänenlogik haben wir Claude verwendet, um geeignete JUnit-5-Testfälle für die Erstellung einer Beschwerde zu erarbeiten.
Dabei haben wir Happy-Path-, Edge-Case- und Negativtests für die Pflichtfelder, Mindestlängen, den initialen Status, das Erstellungsdatum und das Domain Event `ComplaintCreated` erstellen lassen.

Die vorgeschlagenen Testfälle haben wir einzeln bewertet und größtenteils übernommen, auf einen separaten Test für das Ausbleiben eines Events bei ungültigen Eingaben haben wir zunächst verzichtet, da dieser in unserer aktuellen Implementierung keinen eigenständigen Mehrwert bietet.

Zusätzlich haben wir den regulären Ausdruck `(?s)^.*\S.*$` für die Kategorievalidierung geprüft, der normale Texte akzeptiert und Eingaben aus gewöhnlichen Leerzeichen ablehnt.
Bei der Überprüfung zeigte sich jedoch, dass bestimmte Unicode-Leerzeichen wie `U+2003` ohne zusätzliche Regex-Optionen fälschlicherweise akzeptiert werden. Deshalb haben wir uns gegen eine Regex-Implementierung entschieden, da `isBlank()`, `strip()` und einfache Längenvergleiche für unsere Anforderungen verständlicher und zuverlässiger sind. 

Anschließend haben wir die ausgewählten Tests vor der Implementierung der Beschwerdeerstellung geschrieben und im weiteren Verlauf erweitert, sodass zuletzt alle 30 JUnit-Tests erfolgreich mit `mvn test` ausgeführt wurden.

| Nr. | Testfall | Testart | Bewertung | Entscheidung und Begründung |
|---|---|---|---|---|
| 1 | `erstelltBeschwerde_mitGueltigenEingaben` | Happy Path | Sehr sinnvoll | Übernehmen. Prüft die grundlegende erfolgreiche Erstellung einer Beschwerde. |
| 2 | `neueBeschwerde_hatStatusOpen` | Happy Path | Sehr sinnvoll | Übernehmen. Stellt sicher, dass neue Beschwerden automatisch den Status `OPEN` erhalten. |
| 3 | `neueBeschwerde_setztErstellungsdatumAutomatisch` | Happy Path | Sinnvoll | Übernehmen. Prüft, ob das Erstellungsdatum automatisch gesetzt wird. |
| 4 | `erfolgreicheErstellung_erzeugtComplaintCreatedEvent` | Happy Path | Sehr sinnvoll | Übernehmen. Prüft, ob bei erfolgreicher Erstellung das Domain Event `ComplaintCreated` entsteht. |
| 5 | `titel_mitGenau3Zeichen_istGueltig` | Edge Case | Sehr sinnvoll | Übernehmen. Prüft die untere Grenze der erlaubten Titellänge. |
| 6 | `beschreibung_mitGenau10Zeichen_istGueltig` | Edge Case | Sehr sinnvoll | Übernehmen. Prüft die untere Grenze der erlaubten Beschreibungslänge. |
| 7 | `kategorie_mitEinemZeichen_istGueltig` | Edge Case | Sinnvoll | Übernehmen. Da keine feste Kategorienliste oder Mindestlänge definiert ist, reicht ein nicht leerer Wert. |
| 8 | `titel_mitNurLeerzeichenAberLaenge3_istUngueltig` | Edge Case | Sehr sinnvoll | Übernehmen. Verhindert, dass ein Titel trotz ausreichender Länge akzeptiert wird, obwohl er nur aus Leerzeichen besteht. |
| 9 | `beschreibung_mitNurLeerzeichenAberLaenge10_istUngueltig` | Edge Case | Sehr sinnvoll | Übernehmen. Prüft dieselbe Problematik für die Beschreibung. |
| 10 | `titel_mitZuWenigZeichen_wirdAbgelehnt` | Negative Test | Sehr sinnvoll | Übernehmen. Prüft, ob Titel unterhalb der Mindestlänge abgelehnt werden. |
| 11 | `titel_istNullLeerOderBlank_wirdAbgelehnt` | Negative Test | Sehr sinnvoll | Übernehmen. Die verschiedenen Eingaben (`null`, leer, Leerzeichen) werden mit einem parametrisierten Test geprüft. |
| 12 | `beschreibung_mitZuWenigZeichen_wirdAbgelehnt` | Negative Test | Sehr sinnvoll | Übernehmen. Prüft, ob Beschreibungen unterhalb der Mindestlänge abgelehnt werden. |
| 13 | `beschreibung_istNullLeerOderBlank_wirdAbgelehnt` | Negative Test | Sehr sinnvoll | Übernehmen. Die verschiedenen ungültigen Eingaben werden parametrisiert getestet. |
| 14 | `kategorie_istNullLeerOderBlank_wirdAbgelehnt` | Negative Test | Sehr sinnvoll | Übernehmen. Prüft die Pflichtangabe der Kategorie. Eine Prüfung auf bestimmte Kategorien entfällt, da keine Kategorienliste existiert. |
| 15 | `ungueltigeEingabe_erzeugtKeinEvent` | Negative Test | Teilweise redundant | Zunächst weglassen. Bei einer fehlgeschlagenen Erstellung entsteht kein gültiges Complaint-Objekt. Ein separater Test wäre erst bei einer eigenständigen Event-Verarbeitung sinnvoll. |
| **16 🆕** | `buergerId_istNull_wirdAbgelehnt` | Negative Test | Sinnvoll | Im weiteren Verlauf ergänzt. Prüft, ob eine Beschwerde ohne Bürger-ID abgelehnt wird. |
| **17 🆕** | `buergerId_istBlank_wirdAbgelehnt` | Negative Test | Sinnvoll | Im weiteren Verlauf ergänzt. Prüft, ob eine Bürger-ID, die nur aus Leerzeichen besteht, abgelehnt wird. |
| **18 🆕** | `titel_mitLeerzeichenUndZuWenigZeichen_wirdAbgelehnt` | Edge Case | Sehr sinnvoll | Im weiteren Verlauf ergänzt. Prüft, ob die Mindestlänge auch nach dem Entfernen führender und abschließender Leerzeichen eingehalten wird. |
| **19 🆕** | `beschreibung_mitLeerzeichenUndZuWenigZeichen_wirdAbgelehnt` | Edge Case | Sehr sinnvoll | Im weiteren Verlauf ergänzt. Prüft dieselbe Problematik für die Beschreibung. |
| **20 🆕** | `offeneBeschwerde_kannInBearbeitungGenommenWerden` | Happy Path | Sehr sinnvoll | Im weiteren Verlauf ergänzt. Prüft den erlaubten Statusübergang von `OPEN` zu `IN_PROGRESS`. |
| **21 🆕** | `offeneBeschwerde_kannDirektGeloestWerden` | Happy Path | Sehr sinnvoll | Im weiteren Verlauf ergänzt. Prüft den erlaubten Statusübergang von `OPEN` zu `RESOLVED`. |
| **22 🆕** | `beschwerdeInBearbeitung_kannGeloestWerden` | Happy Path | Sehr sinnvoll | Im weiteren Verlauf ergänzt. Prüft den erlaubten Statusübergang von `IN_PROGRESS` zu `RESOLVED`. |
| **23 🆕** | `geloesteBeschwerde_kannNichtErneutGeloestWerden` | Negative Test | Sehr sinnvoll | Im weiteren Verlauf ergänzt. Stellt sicher, dass eine bereits gelöste Beschwerde nicht erneut gelöst werden kann. |
| **24 🆕** | `neueBeschwerde_hatEineID` | Happy Path | Sinnvoll | Im weiteren Verlauf ergänzt. Prüft, ob bei der Erstellung automatisch eine ID vergeben wird. |
| **25 🆕** | `zweiBeschwerden_habenUnterschiedlicheIDs` | Edge Case | Sehr sinnvoll | Im weiteren Verlauf ergänzt. Stellt sicher, dass die automatisch generierten IDs eindeutig sind. |


## 03 Implementierung Domänenlogik

Für die Implementierung unserer Domänenlogik haben wir zunächst JUnit-5-Tests geschrieben und anschließend die zugehörigen Java-Klassen entwickelt, um den TDD-Ansatz anzuwenden.

Beim LLM-gestützten Pair-Programming nutzten wir die Strukturvorschläge von Claude und verglichen diese ergänzend mit einem von ChatGPT vorgeschlagenen Codeansatz zur Eingabevalidierung. Dabei betrachteten wir sowohl eine einfache Implementierung als auch umfangreichere Varianten mit zusätzlichen Value Objects, einer injizierten `Clock` und einer separaten Event-Verarbeitung.

Wir entschieden uns für die schlanke Variante mit einer privaten Konstruktor-Methode und der statischen Factory-Methode `Complaint.create()`, da sie für unseren aktuellen Projektumfang übersichtlicher und leichter wartbar ist.
Die Methode `validateText()` überprüft die Bürger-ID, den Titel, die Beschreibung und die Kategorie auf gültige Eingaben und die jeweiligen Mindestlängen.
Mit `strip()` werden führende und abschließende Leerzeichen entfernt, bevor die validierten Werte gespeichert werden.
Nach erfolgreicher Validierung erzeugt die Anwendung automatisch eine eindeutige UUID, setzt den initialen Status auf `OPEN` und speichert den Erstellungszeitpunkt.

Für die verschiedenen Bearbeitungszustände verwenden wir das Java-Enum `ComplaintStatus`, während das Domain Event `ComplaintCreated` als unveränderlicher Java-Record implementiert wurde.
Die Event-Verwaltung verwendet mit `List<ComplaintCreated>` Generics und mit `List.of()` eine unveränderliche Liste, wodurch die gespeicherten Event-Einträge nicht von außen verändert werden können.
Auf Streams und `Optional` haben wir bewusst verzichtet, da sie für diese einfache Domänenlogik keinen zusätzlichen Nutzen bieten.
Lambdas verwenden wir bereits in unseren JUnit-Tests.

Bei einem anschließenden Code-Review wurden Verbesserungsmöglichkeiten bei der Validierung der Bürger-ID, der Behandlung von Leerzeichen und den Statusübergängen erkannt.
Diese haben wir in der Refactoring-Phase berücksichtigt und die Tests entsprechend erweitert, sodass laut unserem gespeicherten Maven-Testbericht zuletzt alle 30 JUnit-Tests erfolgreich ausgeführt wurden.


## 04 Test Erweiterung und Refaktorisierung

Nach der ersten erfolgreichen Implementierung haben wir die vier Java-Dateien (`Complaint.java`, `ComplaintStatus.java`, `ComplaintCreated.java` und `ComplaintTest.java`) erneut an Claude übergeben, um eine kritische Code-Review durchführen zu lassen. Claude identifizierte dabei unter anderem fehlende Validierungen für die Bürger-ID, ungeschützte Statusübergänge und eine mögliche Umgehung der Mindestlängen durch zusätzliche Leerzeichen.

Diese Verbesserungsvorschläge haben wir bewertet und die für unser Projekt sinnvollen Änderungen übernommen. Die Bürger-ID wird nun ebenfalls validiert und führende sowie abschließende Leerzeichen werden vor der Speicherung entfernt. Außerdem wurden die Statusänderungen durch konkrete Methoden abgesichert: Eine offene Beschwerde kann in Bearbeitung genommen oder direkt gelöst werden, während eine bereits gelöste Beschwerde nicht erneut verändert werden kann.

Zusätzlich haben wir die Klasse `ComplaintCreated` in einen Java-Record umgewandelt, da das Event ausschließlich unveränderliche Daten enthält. Die Tests wurden um die neuen Validierungen und Statusübergänge erweitert. Außerdem haben wir die Teststruktur durch `assertAll()` verbessert und zusätzliche Tests für die automatische Vergabe eindeutiger Beschwerde-IDs ergänzt.

Auf Vorschläge wie die Einführung eines `Clock`-Objekts, zusätzlicher Value Objects oder einer komplexeren Event-Architektur haben wir bewusst verzichtet, da diese für den aktuellen Umfang des Projekts keinen ausreichenden Mehrwert bieten würden.

Nach den Änderungen haben wir die Tests erneut mit `mvn test` ausgeführt. Insgesamt wurden nun 30 Tests erfolgreich ausgeführt, ohne Fehler oder fehlgeschlagene Tests. Damit konnten wir die ursprüngliche Implementierung gezielt verbessern und die wichtigsten fachlichen Anforderungen durch automatisierte Tests absichern.


## 05 Modularität und Testbarkeit via CI/CD sicherstellen

Unsere Anwendung CityFeedback wurde in Übung 3 in die beiden Bounded Contexts Identity und Complaint Management unterteilt.
In Übung 4 haben wir zunächst den zentralen Bereich Complaint Management implementiert, während Identity weiterhin Bestandteil der geplanten Architektur ist.

Der implementierte Code befindet sich im Paket `cityfeedback.complaint.domain` und besteht aus den Klassen `Complaint`, `ComplaintStatus` und dem Domain Event `ComplaintCreated`. Die Klasse `Complaint` dient als Aggregate Root und kapselt die fachlichen Regeln für die Erstellung und Statusänderung einer Beschwerde.
Die Validierungen werden direkt in der Domäne durchgeführt, sodass ungültige Eingaben frühzeitig abgefangen werden.

Zwischen den Bounded Contexts bestehen derzeit keine direkten Codeabhängigkeiten, da Beschwerden ihren Ersteller lediglich über die `citizenId` referenzieren.
Die Domänenlogik ist unabhängig von Datenbanken und Webframeworks und kann deshalb mit JUnit 5 getestet werden.
Repository-Interfaces und Application Services sind für den späteren Ausbau vorgesehen.

Für die automatische Testausführung verwenden wir GitHub Actions mit Java 17 und Maven, wobei der Befehl `mvn -B clean verify` bei Pushes und Pull Requests den Build und die Tests startet.
Die zuvor deaktivierte Testausführung wurde für Übung 4 aktiviert, damit Codeänderungen automatisch überprüft werden.
Der erfolgreiche GitHub-Actions-Durchlauf bestätigt, dass alle 30 JUnit-Tests ohne Fehler ausgeführt wurden und der Maven-Build erfolgreich abgeschlossen wurde.


## 06 Kritische Reflexion

Durch den Einsatz von Test-Driven Development (TDD) haben wir gelernt, die Anforderungen an unsere Domänenlogik bereits vor der Implementierung in Form von JUnit-Tests zu formulieren.
Dadurch konnten wir frühzeitig überprüfen, ob die Erstellung einer Beschwerde, die Eingabevalidierung und die Statusübergänge wie erwartet funktionieren.
Eine Herausforderung war es, auch sinnvolle Grenzfälle und ungültige Eingaben zu berücksichtigen, anstatt ausschließlich erfolgreiche Abläufe zu testen.

Domain-Driven Design (DDD) half uns dabei, die fachlichen Verantwortlichkeiten unserer Anwendung zu strukturieren und die zentrale Geschäftslogik im Complaint-Aggregate zu kapseln.
Besonders hilfreich war die Trennung der geplanten Bounded Contexts Identity und Complaint Management, da dadurch die Zuständigkeiten der einzelnen Bereiche klarer wurden.
Gleichzeitig erforderte DDD zusätzliche Überlegungen zur Modellierung von Entities, Aggregates und Domain Events, obwohl unser Projekt vergleichsweise klein ist. 

Der Einsatz von Claude und ChatGPT unterstützte uns vor allem bei der Entwicklung von Testfällen, der Bewertung unserer Implementierungsstrategie und der Suche nach Verbesserungsmöglichkeiten im Java-Code.
Besonders nützlich waren die Vorschläge zur Eingabevalidierung, zur Factory-Methode `Complaint.create()` und zur Verwendung eines Java-Records für das Domain Event `ComplaintCreated`.
Allerdings haben wir nicht alle LLM-Vorschläge übernommen, da beispielsweise zusätzliche Value Objects oder eine komplexere Event-Verarbeitung für unseren aktuellen Projektumfang unnötig gewesen wären.
Auch bei der Regex-Validierung zeigte sich, dass ein zunächst sinnvoll erscheinender Vorschlag Schwächen bei bestimmten Unicode-Leerzeichen aufweisen kann.
Eine wesentliche Grenze von LLMs besteht darin, dass sie fehlerhaften, unnötig komplizierten oder nicht zu unserer Architektur passenden Code erzeugen können. Deshalb haben wir Vorschläge kritisch bewertet, ihre Funktionsweise nachvollzogen und die relevanten Anforderungen durch eigene JUnit-Tests überprüft, anstatt generierten Code ungeprüft zu übernehmen.

Unserer Erfahrung nach eignen sich LLMs besonders gut für Testideen, die Erklärung von Java-Techniken und einfache Refactoring-Vorschläge, während fachliche Architekturentscheidungen und die endgültige Bewertung der Codequalität weiterhin von uns selbst getroffen werden müssen.

Insgesamt hat die Kombination aus TDD, DDD und LLM-Unterstützung unsere Entwicklung strukturierter und nachvollziehbarer gemacht, was auch durch die erfolgreiche automatische Ausführung aller 30 JUnit-Tests in unserer GitHub-Actions-Pipeline bestätigt wurde.
---------------------------------------------------------------------------------------------------------------------------------------------------------------
# Übung 5 –  Software- und Architekturmetriken für Codequalität und Architekturopmierung

## 01 Überblick und Anwendung einfacher Metriken

### 1.1 Verwendetes Werkzeug

Für die Analyse der Codequalität wurde die VS-Code-Erweiterung **Java Metrics** verwendet. Untersucht wurden die drei Java-Dateien des Complaint Managements:

- `Complaint.java`
- `ComplaintCreated.java`
- `ComplaintStatus.java`

Dabei wurden die Lines of Code (LOC) sowie verschiedene Halstead-Metriken ermittelt. Die Anzahl der Methoden und Parameter wurde zusätzlich manuell erfasst.

### 1.2 Ergebnisse der Metrikanalyse

| Metrik | Complaint.java | ComplaintCreated.java | ComplaintStatus.java |
|---|---:|---:|---:|
| Lines of Code inkl. Kommentare | 95 | 19 | 6 |
| Lines of Code exkl. Kommentare | 95 | 19 | 6 |
| Halstead Length | 372 | 49 | 13 |
| Halstead Vocabulary | 77 | 24 | 11 |
| Halstead Volume | 2.331,245 | 224,663 | 44,973 |
| Halstead Difficulty | 23,375 | 7,143 | 2 |

Für die Datei `Complaint.java` wurden zusätzlich folgende Werte manuell ermittelt:

| Merkmal | Anzahl |
|---|---:|
| Methoden (ohne Konstruktor) | 12 |
| Konstruktoren | 1 |
| Parameter insgesamt | 12 |


#### Detaillierte Parameteranzahl pro Methode

Ergänzend wurde die Anzahl der Parameter pro Methode in der Klasse `Complaint.java` untersucht.

| Methode / Konstruktor | Parameteranzahl |
|---|---:|
| Complaint() (Konstruktor) | 5 |
| create() | 4 |
| validateText() | 3 |
| startProcessing() | 0 |
| resolve() | 0 |
| getId() | 0 |
| getCitizenId() | 0 |
| getTitle() | 0 |
| getDescription() | 0 |
| getCategory() | 0 |
| getStatus() | 0 |
| getCreatedAt() | 0 |
| getDomainEvents() | 0 |
| **Gesamt (inkl. Konstruktor)** | **12** |

Die meisten Methoden benötigen keine Parameter. Lediglich der Konstruktor sowie die Methoden create() und validateText() weisen mehrere Parameter auf.

Da diese Parameter für die Erstellung und Validierung einer Beschwerde benötigt werden, ist ihre Anzahl für den aktuellen Projektumfang nachvollziehbar.
Eine zusätzliche Umstrukturierung ist momentan nicht erforderlich. Die Analyse bezieht sich auf die ursprüngliche Domänenlogik aus Übung 4.


### 1.3 Interpretation der Ergebnisse

Die Messwerte zeigen, dass die Datei `Complaint.java` mit 95 Codezeilen den größten Umfang und die höchsten Halstead-Werte aufweist. Sie enthält den größten Teil der Geschäftslogik, darunter die Erstellung und Validierung von Beschwerden sowie die Verwaltung der Statusänderungen.

Die Datei `ComplaintCreated.java` umfasst 19 Codezeilen. Sie enthält die Definition des Domain Events und zwei Validierungsprüfungen.

Die Datei `ComplaintStatus.java` ist mit sechs Codezeilen die kleinste der untersuchten Dateien. Sie definiert die drei möglichen Beschwerdestatus `OPEN`, `IN_PROGRESS` und `RESOLVED`.

Insgesamt konzentrieren sich Umfang und strukturelle Komplexität auf `Complaint.java`. Die beiden anderen Dateien weisen deutlich niedrigere Messwerte auf.

### 1.4 LLM-gestützte Bewertung und Verbesserungsvorschläge

Anschließend wurde Claude zur Bewertung der Messergebnisse und zur Identifikation möglicher Verbesserungen herangezogen. Dabei wurden folgende Vorschläge betrachtet:

**1. Validierungslogik weiter vereinfachen**

Die Validierung der Eingaben erfolgt bereits zentral über die Methode `validateText()`. Dadurch wird redundanter Code vermieden und die Mindestlängenprüfung einheitlich umgesetzt.

Bewertung: Die bestehende Umsetzung ist sinnvoll. Eine weitere Aufteilung würde die Struktur möglicherweise unnötig komplizieren. Der Vorschlag wurde daher nicht umgesetzt.

**2. Zeitverwaltung testbarer gestalten**

Der Erstellungszeitpunkt wird aktuell direkt über `LocalDateTime.now()` gesetzt. Eine alternative Möglichkeit wäre die Verwendung einer injizierbaren `Clock`, wodurch sich Zeitpunkte in Tests gezielter kontrollieren ließen.

Bewertung: Diese Verbesserung könnte die Testbarkeit erhöhen. Für den aktuellen Projektumfang ist sie jedoch nicht zwingend notwendig, da die vorhandenen Tests bereits überprüfen, ob der Erstellungszeitpunkt korrekt gesetzt wird. Der Vorschlag wurde zunächst nicht umgesetzt.

**3. Statusänderungen klarer strukturieren**

Die Statusänderungen werden über die Methoden `startProcessing()` und `resolve()` umgesetzt. Ungültige Zustandsübergänge werden durch entsprechende Prüfungen verhindert.

Bewertung: Die bestehende Umsetzung ist bereits gut nachvollziehbar. Eine zusätzliche Datei zur Statusverwaltung wäre für den aktuellen Projektumfang überdimensioniert. Der Vorschlag wurde daher nicht umgesetzt.

### 1.5 Fazit

Die Metrikanalyse zeigt, dass sich der größte Umfang und die höchste strukturelle Komplexität auf die Datei `Complaint.java` konzentrieren. Die beiden anderen Dateien sind deutlich kleiner und erfüllen klar abgegrenzte Aufgaben.

Die LLM-Vorschläge wurden kritisch geprüft und hinsichtlich ihres tatsächlichen Nutzens bewertet. Dabei wurde festgestellt, dass die vorhandene Implementierung bereits eine sinnvolle Struktur aufweist. Größere strukturelle Änderungen sind zum aktuellen Zeitpunkt nicht erforderlich.

Es wurden deshalb im Rahmen dieser Analyse keine Änderungen am Quellcode vorgenommen. Die Ergebnisse dienen als Ausgangspunkt für die weitere Untersuchung der Testabdeckung und der technischen Schulden.

## 02 Test Coverage erweitern und Code Coverage verbessern

### 2.1 Einrichtung und erste Messung

Zur Messung der Testabdeckung wurde das Maven-Plugin **JaCoCo** in die `pom.xml` eingebunden. Das Plugin erstellt während der Testausführung einen Coverage-Bericht, der über `target/site/jacoco/index.html` im Browser geöffnet werden kann.

Bei der ersten Messung ergaben sich folgende Werte:

| Metrik | Testabdeckung |
|---|---:|
| Instruction Coverage | 94 % |
| Branch Coverage | 81 % |

Damit wurde das angestrebte Ziel von mindestens 80 % bereits erreicht. Bei der genaueren Betrachtung der einzelnen Dateien fiel jedoch auf, dass `Complaint.java` und `ComplaintStatus.java` bereits vollständig abgedeckt waren, während `ComplaintCreated.java` lediglich 61 % Instruction Coverage und 50 % Branch Coverage erreichte.

### 2.2 Analyse und zusätzliche Testfälle mit LLM

Zur Verbesserung der Testabdeckung wurde ein LLM zur Analyse der noch nicht abgedeckten Stellen herangezogen. Dabei wurde festgestellt, dass insbesondere die Validierungen in `ComplaintCreated.java` noch nicht vollständig durch negative Tests überprüft wurden.

Das LLM schlug drei zusätzliche Testfälle vor:

1. Die Beschwerde-ID (`complaintId`) ist `null`.
2. Die Beschwerde-ID besteht nur aus Leerzeichen.
3. Der Ereigniszeitpunkt (`occurredAt`) ist `null`.

Diese Fälle überprüfen, ob bei ungültigen Eingaben jeweils eine `IllegalArgumentException` ausgelöst wird.

### 2.3 Umsetzung der zusätzlichen Tests

Die drei vorgeschlagenen Testfälle wurden mit JUnit 5 umgesetzt. Dafür wurde eine neue Testdatei namens `ComplaintCreatedTest.java` angelegt.

Die Entscheidung für eine separate Testdatei erfolgte bewusst: `ComplaintTest.java` enthält die Tests für `Complaint.java`, während `ComplaintCreatedTest.java` gezielt die Validierungen von `ComplaintCreated.java` überprüft. Dadurch bleiben die Tests thematisch getrennt und übersichtlich. Technisch wäre es ebenfalls möglich gewesen, alle Tests in der bestehenden Testdatei unterzubringen. Die Aufteilung wurde jedoch zugunsten einer besseren Struktur und Wartbarkeit gewählt.

Anschließend wurden die Tests mit dem Befehl `mvn clean verify` ausgeführt. Der Build wurde erfolgreich abgeschlossen.

### 2.4 Abschließende Messung und Ergebnis

Nach der Ergänzung der drei Testfälle wurde der JaCoCo-Bericht erneut erstellt und ausgewertet. Die abschließende Messung ergab folgende Werte:

| Datei | Instruction Coverage | Branch Coverage |
|---|---:|---:|
| `ComplaintCreated.java` | 100 % | 100 % |
| `Complaint.java` | 100 % | 100 % |
| `ComplaintStatus.java` | 100 % | n/a |
| **Gesamt** | **100 %** | **100 %** |

Durch die zusätzlichen Tests konnten sämtliche zuvor nicht abgedeckten Stellen erreicht werden. Sowohl die Instruction Coverage als auch die Branch Coverage liegen nun bei 100 %.

### 2.5 Fazit

Die Verwendung von JaCoCo ermöglichte es, bisher nicht getestete Stellen gezielt zu identifizieren. Die vom LLM vorgeschlagenen zusätzlichen Testfälle waren sinnvoll und konnten erfolgreich umgesetzt werden. Besonders hilfreich war dabei die getrennte Betrachtung der einzelnen Dateien, wodurch die fehlende Testabdeckung in `ComplaintCreated.java` schnell lokalisiert werden konnte. Das angestrebte Ziel von mindestens 80 % wurde deutlich übertroffen. Die abschließende Testabdeckung beträgt sowohl bei den Instruktionen als auch bei den Verzweigungen 100 %.


#### Erneute Coverage-Analyse nach der Frontend-Erweiterung

Durch die Erweiterung der Anwendung um einen Beschwerdespeicher, einen BeschwerdeService und einen HTTP-Server wurde eine erneute Messung der Testabdeckung
mit JaCoCo durchgeführt. Zunächst wurden zwölf zusätzliche JUnit-Tests für den Beschwerdespeicher und den BeschwerdeService ergänzt.
Die Instruction Coverage der bisherigen Domänenlogik sowie dieser beiden Komponenten betrug weiterhin 100 %.
Da der neue HTTP-Server zunächst nur manuell getestet wurde, sank die gesamte Testabdeckung auf 39,72 %.
Zur Verbesserung der Testbarkeit wurde der HTTP-Server refaktorisiert, sodass er innerhalb automatisierter JUnit-Tests gestartet und beendet werden kann.
Anschließend wurden mithilfe eines LLM zehn zusätzliche HTTP-Integrationstests entwickelt. Diese prüfen unter anderem das Erstellen und Abrufen von Beschwerden,
ungültige Eingaben, nicht erlaubte HTTP-Methoden, die Verarbeitung von Sonderzeichen sowie die Bereitstellung der HTML-Oberfläche.

#### Ergebnisse der erneuten Coverage-Messung

| Metrik | Vor den HTTP-Tests | Nach den HTTP-Tests |
|---|---:|---:|
| Instruction Coverage | 39,72 % | 90,11 % |
| Branch Coverage | 35,71 % | 82,14 % |
| Line Coverage | 42,07 % | 89,76 % |

#### Instruction Coverage pro Klasse

| Klasse | Testabdeckung |
|---|---:|
| Complaint | 100 % |
| ComplaintCreated | 100 % |
| ComplaintStatus | 100 % |
| BeschwerdeSpeicher | 100 % |
| BeschwerdeService | 100 % |
| BeschwerdeServer | 83,67 % |
| **Gesamtabdeckung** | **90,11 %** |

Die Instruction Coverage konnte durch die zusätzlichen
HTTP-Tests um 50,39 Prozentpunkte gesteigert werden.

Damit wurde der angestrebte Zielwert von 80 %
übertroffen. Die automatisierte CI-Pipeline wurde
erfolgreich ausgeführt.

Der Einsatz des LLM unterstützte insbesondere die
Identifikation geeigneter Testfälle und die Verbesserung
der Testbarkeit des HTTP-Servers. Die generierten Tests
wurden anhand der tatsächlichen Testergebnisse überprüft.

Die Coverage-Messung erfolgte mit JaCoCo über den
Maven-Befehl `mvn clean verify` in GitHub Codespaces.

Die angegebenen Coverage-Werte beziehen sich auf den
Java-Code. Die HTML-, CSS- und JavaScript-Komponenten
wurden zusätzlich manuell im Browser getestet.


## 03 Technical Debt und Regelverletzungen mit LLM analysieren

### 3.1 Vorgehensweise

Zur Untersuchung der technischen Schulden wurden die drei vorhandenen Produktionsdateien `Complaint.java`, `ComplaintCreated.java` und `ComplaintStatus.java` manuell analysiert. Zusätzlich wurde ein LLM eingesetzt, um mögliche Code-Duplikate, unnötige Komplexität, Wartungsprobleme und Verbesserungsmöglichkeiten zu identifizieren.

Die Analyse konzentrierte sich auf die Lesbarkeit, Wartbarkeit und Struktur der vorhandenen Implementierung.

### 3.2 Ergebnisse der Codeanalyse

Bei der Untersuchung wurden folgende Auffälligkeiten festgestellt:

| Datei | Beobachtung | Schweregrad |
|---|---|---|
| `Complaint.java` | Mindestlängen für Eingabefelder sind direkt als Zahlenwerte in der `create()`-Methode angegeben. | Niedrig |
| `Complaint.java` | Durch die direkte Verwendung von `LocalDateTime.now()` ist der Erstellungszeitpunkt bei Tests nicht gezielt steuerbar. | Niedrig |
| `ComplaintCreated.java` | Die Validierungen sind übersichtlich und vollständig voneinander getrennt. | Keine relevante Auffälligkeit |
| `ComplaintStatus.java` | Das Enum ist übersichtlich und enthält keine unnötige Komplexität. | Keine relevante Auffälligkeit |

Größere Code-Duplikate oder offensichtliche strukturelle Probleme konnten nicht festgestellt werden. Insbesondere die zentrale Validierungsmethode `validateText()` in `Complaint.java` trägt dazu bei, wiederholte Validierungslogik zu vermeiden.

### 3.3 LLM-gestützte Verbesserungsvorschläge

Das LLM schlug folgende Verbesserungen vor:

1. **Konstanten für Mindestlängen:** Die Mindestlängen für Titel und Beschreibung könnten als Konstanten definiert werden. Dadurch würden die Zahlenwerte in der `create()`-Methode verständlicher und Änderungen einfacher.
2. **Abstraktion der Zeitquelle:** Durch die Verwendung einer `Clock` könnte der Erstellungszeitpunkt kontrollierter gesetzt werden. Dies würde insbesondere zeitabhängige Tests erleichtern.
3. **Bestehende Validierungslogik beibehalten:** Die zentrale Validierungsmethode und die Prüfungen der Statusübergänge sind bereits sinnvoll umgesetzt. Zusätzliche Abstraktionen würden momentan keinen ausreichenden Mehrwert bieten.

### 3.4 Bewertung und Umgang mit Technical Debt

Die gefundenen Auffälligkeiten wurden insgesamt als geringfügig eingestuft. Es wurden keine kritischen technischen Schulden festgestellt, die die aktuelle Funktionalität oder Wartbarkeit wesentlich beeinträchtigen.

Als einfache Verbesserung wurde die Definition von Konstanten für die Mindestlängen in `Complaint.java` empfohlen. Die Abstraktion der Zeitquelle mittels `Clock` wurde dagegen als optionale Erweiterung bewertet, da sie für den aktuellen Projektumfang nicht zwingend erforderlich ist.

Die vorgeschlagenen Änderungen wurden im Rahmen dieser Analyse zunächst dokumentiert, aber noch nicht im Quellcode umgesetzt.

### 3.5 Fazit

Die Analyse zeigt, dass die vorhandenen Produktionsdateien bereits eine übersichtliche und gut wartbare Struktur besitzen. Größere Code-Duplikate oder schwerwiegende Regelverstöße wurden nicht festgestellt. Die LLM-Vorschläge halfen dabei, kleinere Verbesserungsmöglichkeiten zu erkennen und hinsichtlich ihres tatsächlichen Nutzens zu bewerten. Dabei wurde bewusst auf zusätzliche Abstraktionen verzichtet, wenn diese die Komplexität unnötig erhöhen würden.


#### Ergänzende werkzeuggestützte Analyse

Nach der Erweiterung der Anwendung wurde eine zusätzliche automatisierte Analyse der technischen Schulden durchgeführt.
Anstelle von SonarQube wurden PMD, CPD und das Maven Versions Plugin verwendet. Diese Werkzeuge lassen sich direkt über Maven in GitHub Codespaces ausführen und
erfordern keine zusätzliche lokale Installation.

#### Ergebnisse der automatisierten Analyse

| Werkzeug | Untersuchungsbereich | Ergebnis |
|---|---|---|
| PMD 7.7.0 | Regelverletzungen | 0 gemeldete Regelverletzungen |
| CPD 7.7.0 | Code-Duplizierungen | 0 erkannte Duplikate |
| Maven Versions Plugin | Veraltete Abhängigkeiten | 1 mögliche Aktualisierung |

Bei der Duplikationsanalyse wurden sieben Java-Dateien mit einem Schwellenwert von 50 Tokens untersucht.

Das Maven Versions Plugin meldete eine mögliche Aktualisierung von JUnit 5.11.4 auf 6.2.0-M1. Da es sich bei der vorgeschlagenen Version um eine Vorabversion handelt und die bestehenden Tests erfolgreich ausgeführt werden, wurde bewusst auf eine Aktualisierung verzichtet.
Die Ergebnisse zeigen, dass innerhalb der verwendeten Analyseregeln keine weiteren Regelverletzungen oder Code-Duplizierungen festgestellt wurden.

#### Bewertung und Reduzierung technischer Schulden

| Auffälligkeit | Schweregrad | Maßnahme | Status |
|---|---|---|---|
| Generierte Maven-Dateien im Repository | Mittel | target-Ordner aus der Git-Verwaltung entfernt und in .gitignore aufgenommen | Behoben |
| Eingeschränkte Testbarkeit des HTTP-Servers | Mittel | Serverstart in eine separate Methode ausgelagert | Behoben |
| Fehlende automatisierte HTTP-Tests | Mittel | Zehn zusätzliche Integrationstests implementiert | Behoben |
| Neuere JUnit-Version verfügbar | Niedrig | Bestehende Version bewusst beibehalten | Zurückgestellt |
| Manuelle JSON-Erzeugung | Niedrig | Für den aktuellen Projektumfang akzeptiert | Offen |

Durch die Bereinigung des Git-Repositorys werden automatisch generierte Build-Dateien nicht mehr versioniert. Dadurch werden unnötige Änderungen und mögliche Merge-Konflikte vermieden. Das Refactoring des HTTP-Servers verbessert dessen Testbarkeit. Die zusätzlichen automatisierten Tests erhöhten die gesamte Instruction Coverage von 39,72 % auf 90,11 %.

#### Kritische Bewertung des LLM-Einsatzes

ChatGPT unterstützte die Auswahl geeigneter Analysewerkzeuge, die Interpretation der Ergebnisse sowie die Priorisierung technischer Schulden.
Die Empfehlungen zur Bereinigung des Git-Repositorys und zur Verbesserung der Testbarkeit des HTTP-Servers wurden umgesetzt.
Eine Aktualisierung der JUnit-Abhängigkeit wurde bewusst nicht vorgenommen. Auch auf eine zusätzliche JSON-Bibliothek wurde aufgrund des derzeit geringen
Projektumfangs verzichtet. Die Ergebnisse der Analysewerkzeuge wurden kritisch bewertet. Das Fehlen gemeldeter Regelverletzungen bedeutet nicht, dass die Anwendung vollständig frei von technischen Schulden ist. Für den aktuellen Entwicklungsstand wurde ein angemessenes Verhältnis zwischen Codequalität, Wartbarkeit und Entwicklungsaufwand angestrebt.


## 04 Frontend-Entwicklung und Erweiterung der Anwendung


### Frontend-Entwicklung und Erweiterung der Anwendung

#### Umsetzung

Im Rahmen dieser Aufgabe wurde eine einfache Weboberfläche für CityFeedback mit HTML, CSS und JavaScript entwickelt.
Die Benutzeroberfläche ermöglicht das Einreichen von Beschwerden sowie die Anzeige bereits gespeicherter Beschwerden und ihres Bearbeitungsstatus.
Für die Anbindung an das bestehende Java-Backend wurden folgende Komponenten ergänzt:

- ComplaintRepository: Schnittstelle zur Speicherung und zum Abrufen von Beschwerden.
- BeschwerdeSpeicher: In-Memory-Implementierung des Repository-Interfaces.
- BeschwerdeService: Erstellung, Speicherung und Abfrage von Beschwerden.
- BeschwerdeServer: HTTP-Server zur Kommunikation zwischen Frontend und Backend.

Die bestehende Domänenlogik aus Übung 4 wurde wiederverwendet. Die Speicherung erfolgt weiterhin im Arbeitsspeicher, sodass keine persistente Datenbank
benötigt wird.

#### HTTP-Schnittstellen

| Methode | Endpunkt | Funktion |
|---|---|---|
| GET | / | Benutzeroberfläche anzeigen |
| GET | /api/beschwerden | Beschwerden abrufen |
| POST | /api/beschwerden | Beschwerde erstellen |

#### Tests

Für den Beschwerdespeicher und den BeschwerdeService wurden insgesamt zwölf zusätzliche JUnit-Tests erstellt. Die automatisierten Builds in GitHub Actions waren erfolgreich. Die Benutzeroberfläche wurde anschließend mithilfe von GitHub Codespaces im Browser gestartet und manuell getestet.

| Testfall | Erwartetes Ergebnis | Ergebnis |
|---|---|---|
| Beschwerde erstellen | Beschwerde wird gespeichert und angezeigt | Bestanden |
| Seite neu laden | Gespeicherte Beschwerde bleibt sichtbar | Bestanden |
| Ungültige Eingaben | Absenden wird verhindert | Bestanden |
| Mehrere Beschwerden | Alle Beschwerden werden angezeigt | Bestanden |

Alle vier manuellen UI-Tests wurden erfolgreich durchgeführt.

#### LLM-Einsatz

ChatGPT wurde zur Unterstützung bei der Entwicklung des Frontends und der Backend-Anbindung eingesetzt. Das LLM lieferte Vorschläge zur Architektur, zur Implementierung der HTTP-Schnittstelle, zur Gestaltung der Benutzeroberfläche sowie zur Erstellung zusätzlicher Testfälle. Die Umsetzung erfolgte schrittweise, wobei nach jeder Änderung die CI-Pipeline überprüft wurde. Die tatsächliche Funktionalität der Benutzeroberfläche wurde zusätzlich manuell im Browser getestet.

#### Aktuelle Einschränkungen

Die Anwendung verwendet einen Demo-Benutzer und einen In-Memory-Speicher. Eine vollständige Benutzerverwaltung, persistente Speicherung und die Änderung des
Bearbeitungsstatus über die Benutzeroberfläche sind noch nicht implementiert.

#### Screenshots

**Beschwerdeformular**

![Beschwerdeformular](docs/uebung5/BeschwerdeStart.png)

**Beschwerdeübersicht**

![Beschwerdeübersicht](docs/uebung5/BeschwerdeTests.png)


## 05 Reflexion zum Einsatz von Metriken und LLM

Durch die Untersuchung der Softwaremetriken habe ich gelernt, wie Kennzahlen wie Lines of Code und Halstead-Metriken dabei helfen können, die Struktur und Komplexität von Quellcode besser einzuschätzen. Die Testabdeckung mit JaCoCo zeigte zunächst 94 % Instruction Coverage und 81 % Branch Coverage. Mithilfe des LLM konnten wir fehlende Testfälle in `ComplaintCreated.java` identifizieren und ergänzen. Dadurch erreichten wir schließlich eine vollständige Testabdeckung von 100 %. Auch bei der Analyse der Technical Debt war das LLM hilfreich, da es mögliche Verbesserungen wie die Verwendung von Konstanten und einer abstrahierten Zeitquelle vorschlug. Diese Vorschläge haben wir kritisch bewertet und nicht alle übernommen, um unnötige Komplexität zu vermeiden. Insgesamt hat mir der Einsatz von Metriken und LLM gezeigt, dass KI die Codequalität verbessern kann, die Ergebnisse aber weiterhin selbst überprüft und bewertet werden müssen.

Bei der Entwicklung des Frontends hat uns der Einsatz von ChatGPT besonders bei der schrittweisen Implementierung und der Anbindung an das bestehende Java-Backend unterstützt. Dadurch konnte ich auch ohne lokale Entwicklungsumgebung eine funktionierende Webanwendung über GitHub und GitHub Codespaces erstellen.
Die erneute Coverage-Analyse zeigte, dass durch die Erweiterung des Backends die gesamte Testabdeckung zunächst deutlich gesunken war. Mithilfe zusätzlicher HTTP-Integrationstests konnte sie anschließend auf 90,11 % erhöht werden. Dadurch wurde mir deutlich, wie hilfreich Softwaremetriken bei der Identifikation von Schwachstellen sind. Gleichzeitig zeigte sich, dass LLM-generierter Code nicht ungeprüft übernommen werden sollte. Beispielsweise mussten die Validierungsregeln und Statusbezeichnungen zwischen Frontend und Backend nachträglich angepasst werden. Auch ein erfolgreicher CI-Build ersetzt keine manuellen Tests der Benutzeroberfläche. Insgesamt hat der LLM-Einsatz die Entwicklung erleichtert, während automatisierte Tests, Metriken und manuelle Überprüfungen zur Qualitätssicherung beigetragen haben.


# Übung 6 - Projektweiterentwicklung und Aspect Oriented Programming (AOP) 
## 01 Backend-Weiterentwicklung

### 1. Ziel der Aufgabe

Ziel dieser Aufgabe war es, die Backend-Funktionalität von CityFeedback weiterzuentwickeln. Dazu sollten Domain-Events implementiert, die Repository-Anbindung genutzt, Events verarbeitet und der Service-Layer erweitert werden. Außerdem sollten die umgesetzten Funktionen durch Unit-Tests überprüft werden.

### 2. Implementierung der Domain-Events

Für die Kommunikation wichtiger Ereignisse innerhalb der Fachlogik wurden Domain-Events eingeführt.

Dazu wurde die Datei `DomainEvent.java` erstellt. Sie enthält ein gemeinsames Interface, das als Grundlage für die verschiedenen Domain-Events dient.

Es wurden zwei konkrete Events implementiert:

- **ComplaintCreated:** Wird erzeugt, wenn eine neue Beschwerde erstellt wird. Das Event enthält die Beschwerde-ID und den Zeitpunkt des Ereignisses.
- **ComplaintStatusChanged:** Wird erzeugt, wenn sich der Status einer Beschwerde ändert. Das Event enthält die Beschwerde-ID, den alten Status, den neuen Status und den Ereigniszeitpunkt.

Die Datei `Complaint.java` wurde erweitert, sodass sie diese Events bei der Erstellung einer Beschwerde und bei Statusänderungen erzeugt. Die erzeugten Events werden zunächst in einer Liste gesammelt. Über `getDomainEvents()` können sie abgerufen werden. Die Methode `clearDomainEvents()` ermöglicht es, bereits verarbeitete Events zu entfernen.

### 3. Event-Handling

Für die Verarbeitung der Domain-Events wurde im Application-Bereich das Interface `DomainEventHandler.java` erstellt.

Die konkrete Verarbeitung übernimmt die Datei `LoggingDomainEventHandler.java`. Sie erkennt die beiden implementierten Event-Typen und gibt eine entsprechende Meldung in der Konsole aus.

Dadurch werden die Ereignisse nicht nur innerhalb des Domain-Modells erzeugt, sondern auch vom Application-Bereich verarbeitet.

### 4. Erweiterung des Service-Layers

Die Datei `BeschwerdeService.java` wurde erweitert.

Der Service erhält nun neben dem `ComplaintRepository` auch einen `DomainEventHandler` über den Konstruktor.

Folgende Funktionen sind vorhanden:

- Neue Beschwerden erstellen und im Repository speichern.
- Alle gespeicherten Beschwerden abrufen.
- Eine bestimmte Beschwerde anhand ihrer ID suchen.
- Eine Beschwerde in Bearbeitung nehmen.
- Eine Beschwerde lösen.
- Die bei den Vorgängen erzeugten Domain-Events verarbeiten.

Nach einer Änderung wird die Beschwerde gespeichert und anschließend werden die gesammelten Events an den Event-Handler weitergegeben. Nach erfolgreicher Verarbeitung werden die Events aus der Liste entfernt.

Die Repository-Anbindung erfolgt weiterhin über das Interface `ComplaintRepository`. Als konkrete Implementierung wird `BeschwerdeSpeicher` verwendet. Dabei handelt es sich um einen In-Memory-Speicher, sodass die Daten während der Laufzeit verfügbar sind, aber nicht dauerhaft in einer Datenbank gespeichert werden.

### 5. Anpassung der Server-Anbindung

In der Datei `BeschwerdeServer.java` wurde die Erstellung des Service angepasst.

Beim Start des Servers werden nun ein `BeschwerdeSpeicher` und ein `LoggingDomainEventHandler` an den `BeschwerdeService` übergeben. Dadurch sind Repository und Event-Verarbeitung miteinander verbunden.

### 6. Unit-Tests

Die bestehenden Tests wurden erweitert und neue Tests hinzugefügt.

Unter anderem werden folgende Funktionen überprüft:

- Erstellung und Speicherung einer Beschwerde.
- Abruf aller Beschwerden und Suche anhand der ID.
- Behandlung ungültiger Eingaben.
- Änderung des Beschwerdestatus.
- Erzeugung des Events `ComplaintCreated`.
- Erzeugung des Events `ComplaintStatusChanged` bei Statusänderungen.
- Verarbeitung der Events durch den Service.
- Ausgabe der Events durch den `LoggingDomainEventHandler`.
- Verhalten bei einem unbekannten Event.

Die bereits vorhandenen Tests für den `BeschwerdeSpeicher` wurden beibehalten.

### 7. Testergebnisse und Testabdeckung

Nach der Implementierung wurden die Tests mit folgendem Maven-Befehl ausgeführt:

`mvn clean verify`

Der Build wurde erfolgreich abgeschlossen.

Der JaCoCo-Bericht zeigt für den Application-Bereich folgende Ergebnisse:

| Datei | Instruction Coverage | Branch Coverage |
|---|---:|---:|
| `BeschwerdeService` | 90 % | 100 % |
| `LoggingDomainEventHandler` | 100 % | 100 % |
| **Gesamt Application** | **92 %** | **100 %** |

Der `LoggingDomainEventHandler` ist vollständig durch Tests abgedeckt. Beim `BeschwerdeService` sind ebenfalls alle Verzweigungen getestet. Die verbleibende Lücke bei der Instruction Coverage betrifft nicht vollständig ausgeführte Anweisungen.

### 8. Fazit

Die Backend-Weiterentwicklung wurde erfolgreich umgesetzt. Die beiden Domain-Events ermöglichen es, wichtige Vorgänge wie die Erstellung und Statusänderung einer Beschwerde zu erfassen. Durch den Event-Handler werden diese Ereignisse verarbeitet und protokolliert.

Der Service-Layer verbindet nun die Fachlogik mit dem Repository und der Event-Verarbeitung. Die erweiterten Unit-Tests überprüfen die zentralen Funktionen. Der erfolgreiche Maven-Build und die JaCoCo-Ergebnisse bestätigen, dass die implementierten Funktionen erfolgreich getestet werden konnten.

## 02 – Frontend-Weiterentwicklung

Im Rahmen dieser Aufgabe wurde die bestehende Benutzeroberfläche von CityFeedback erweitert, um beide zentralen Geschäftsprozesse (`ComplaintCreated` und `ComplaintStatusChanged`) über das Frontend abzubilden.

**Durchgeführte Erweiterungen:**

- Erweiterung der HTTP-API um den Endpunkt `/api/beschwerden/status`.
- Integration der bestehenden Backend-Methoden zur Statusänderung.
- Dynamische Anzeige der Buttons „In Bearbeitung nehmen“ und „Als erledigt markieren“.
- Automatische Aktualisierung der Beschwerdeübersicht nach einer Statusänderung.
- Verständliche Fehlermeldungen bei fehlgeschlagenen Anfragen.
- Deaktivierung der Buttons während der Verarbeitung, um Mehrfachanfragen zu vermeiden.
- Beibehaltung der bestehenden Eingabevalidierung und Benutzeroberfläche.

**Tests und Qualitätssicherung:**

Die Anwendung wurde erfolgreich über GitHub Codespaces gestartet und manuell getestet. Das Erstellen von Beschwerden, die Statusänderungen, die Eingabevalidierung sowie die Aktualisierung der Beschwerdeübersicht funktionierten wie vorgesehen. Die automatisierte CI-Pipeline wurde ebenfalls erfolgreich ausgeführt.

**LLM-Einsatz:**

ChatGPT wurde zur Analyse des bestehenden Frontends, zur Erweiterung der HTTP-Schnittstelle und zur Implementierung der Statusänderung in JavaScript eingesetzt. Die vorgeschlagenen Änderungen wurden schrittweise übernommen und durch praktische Funktionstests überprüft.

**Ergebnis:**

Beide zentralen Geschäftsprozesse sind nun über die Benutzeroberfläche bedienbar. Die bestehende DDD-Struktur und AOP-Integration bleiben erhalten. Auf eine separate rollenbasierte Mitarbeiteroberfläche wurde im Rahmen des reduzierten Projektumfangs zunächst verzichtet.

## 03 Aspect Oriented Programming

### 03a – AOP-Kernkonzepte

Aspect Oriented Programming (AOP) ist ein Programmierparadigma, das die Trennung von fachlicher Geschäftslogik und übergreifenden technischen Funktionalitäten ermöglicht. Dadurch wird das Prinzip der Separation of Concerns unterstützt und die Wartbarkeit des Quellcodes verbessert.

- **Cross-cutting Concerns:** Querschnittsbelange, die mehrere Bereiche einer Anwendung betreffen, beispielsweise Logging, Sicherheitsprüfungen oder Performance-Monitoring.
- **Join Points:** Konkrete Ausführungspunkte innerhalb eines Programms, beispielsweise die Ausführung einer Service-Methode.
- **Pointcuts:** Regeln, die festlegen, an welchen Join Points ein Aspekt angewendet wird.
- **Advice:** Der auszuführende Code eines Aspekts. Before Advice wird vor einer Methode ausgeführt, After Advice danach und Around Advice umschließt die Methodenausführung. AfterThrowing Advice wird beim Auftreten einer Ausnahme ausgeführt.
- **Weaving:** Der Prozess, bei dem Aspekte mit dem eigentlichen Programmcode verbunden werden. Während AspectJ beispielsweise Bytecode verändern kann, verwendet Spring AOP zur Laufzeit Proxy-Objekte.

### 03b – AOP-Projektanalyse

Im CityFeedback-Projekt wurden verschiedene potenzielle Querschnittsbelange identifiziert. Besonders relevant sind das Logging von Methodenaufrufen, die Protokollierung von Fehlern, die Überprüfung von Benutzerberechtigungen und die Messung von Ausführungszeiten.

Wiederholende Funktionalitäten würden insbesondere bei der Protokollierung innerhalb des `BeschwerdeService` entstehen. Ohne AOP müssten entsprechende Logging-Anweisungen in mehreren Service-Methoden ergänzt werden. Dies würde die Geschäftslogik mit technischen Aufgaben vermischen und die Wartbarkeit erschweren.

Aus diesem Grund wurde Logging als erster AOP-Anwendungsfall ausgewählt. Der implementierte `LoggingAspect` protokolliert Service-Aufrufe mithilfe von `@Before` und auftretende Ausnahmen mithilfe von `@AfterThrowing`. Dadurch können beispielsweise das Erstellen einer Beschwerde und die Änderung ihres Bearbeitungsstatus zentral überwacht werden.

Weitere mögliche Anwendungsfälle sind Sicherheitsprüfungen für unterschiedliche Benutzerrollen, Performance-Monitoring und Transaktionsmanagement bei einer späteren Datenbankintegration. Aufgrund des begrenzten Projektumfangs wurde auf deren Implementierung zunächst verzichtet.

Die Verwendung von AOP unterstützt die bestehende DDD-Struktur, indem technische Querschnittsbelange von der fachlichen Domänenlogik getrennt werden. Ein möglicher Nachteil besteht darin, dass zusätzliche Programmausführungen nicht unmittelbar im Service-Code sichtbar sind und dadurch die Fehlersuche erschwert werden kann.

**Quelle:** Modulskript VFHMSE – Kapitel 8: Aspect Oriented Programming.

### 03c AOP Integration

#### 1. Ziel der Aufgabe

Ziel dieser Aufgabe war die Implementierung eines AOP-Aspects (Aspect-Oriented Programming), um wiederkehrende Funktionalität außerhalb der eigentlichen Geschäftslogik umzusetzen.

Als Beispiel wurde ein `LoggingAspect` implementiert. Dieser protokolliert Methodenaufrufe im Service-Layer und erfasst auftretende Fehler.

#### 2. Einbindung von Spring AOP

Da das bestehende Projekt bisher keine AOP-Bibliotheken verwendet hat, wurden in der Datei `pom.xml` zusätzliche Abhängigkeiten ergänzt:

- `spring-context`
- `spring-aop`
- `aspectjweaver`

Dadurch konnten Spring AOP und die AspectJ-Annotationen verwendet werden.

#### 3. Spring-Konfiguration

Die Datei `AopConfig.java` wurde neu erstellt.

Sie enthält die Spring-Konfiguration für die Anwendung. Mit `@Configuration` wird die Datei als Konfigurationsdatei gekennzeichnet.

Die Annotation `@EnableAspectJAutoProxy` aktiviert die AOP-Unterstützung. Über `@Bean` werden das Repository, der Domain-Event-Handler und der `BeschwerdeService` von Spring verwaltet.

Dadurch wird der Service nicht mehr direkt mit `new` im Server erstellt, sondern über den Spring-Kontext bezogen. So können die Methodenaufrufe durch den AOP-Proxy abgefangen werden.

#### 4. Implementierung des LoggingAspect

Die Datei `LoggingAspect.java` wurde neu erstellt.

Der Aspect verwendet folgende Annotationen:

- `@Aspect`: Kennzeichnet die Datei als Aspect.
- `@Component`: Registriert den Aspect bei Spring.
- `@Before`: Führt eine Protokollierung vor dem Aufruf einer Service-Methode aus.
- `@AfterThrowing`: Führt eine Protokollierung aus, wenn eine Service-Methode eine Exception auslöst.

Der Pointcut ist auf alle Methoden des `BeschwerdeService` ausgerichtet.

Bei einem normalen Methodenaufruf wird der Methodenname in der Konsole ausgegeben. Tritt während der Ausführung ein Fehler auf, werden der Methodenname und die Fehlermeldung protokolliert.

#### 5. Anpassung der Server-Anbindung

Die Datei `BeschwerdeServer.java` wurde angepasst.

Der Spring-Kontext wird beim Start der Anwendung mit `AnnotationConfigApplicationContext` erstellt. Anschließend wird der `BeschwerdeService` aus dem Spring-Kontext abgerufen.

Mit `registerShutdownHook()` wird sichergestellt, dass der Spring-Kontext beim Beenden der Anwendung automatisch geschlossen wird.

Der bisherige HTTP-Server konnte beibehalten werden.

#### 6. Durchführung und Ergebnisse der Tests

Die Implementierung wurde zunächst mit `mvn test` und anschließend durch einen manuellen Funktionstest überprüft.

**Test 1: Normale Methodenaufrufe**

Beim Aufrufen der Benutzeroberfläche und beim Erstellen einer Beschwerde erschienen unter anderem folgende Meldungen:

- `AOP-Logging: Methode wird aufgerufen: alleBeschwerden`
- `AOP-Logging: Methode wird aufgerufen: beschwerdeErstellen`

Damit wurde nachgewiesen, dass `@Before` korrekt ausgeführt wird.

**Test 2: Fehlerbehandlung**

Für den Test wurde direkt über den Service eine Beschwerde mit einem leeren Titel erstellt. Dadurch wurde eine `IllegalArgumentException` ausgelöst.

Die Konsole zeigte folgende Meldung:

`AOP-Logging: FEHLER in Methode beschwerdeErstellen: java.lang.IllegalArgumentException: Titel darf nicht leer sein.`

Damit wurde auch die Funktion von `@AfterThrowing` erfolgreich überprüft.

**Ergebnis:** Beide Advice-Arten funktionieren wie vorgesehen. Die normale Backend-Funktionalität und das bisherige Domain-Event-Handling blieben erhalten.

#### 7. Verwendung von LLM bei der Implementierung

Bei der Umsetzung wurde Claude unterstützend eingesetzt:

- Unterstützung bei der Auswahl einer geeigneten AOP-Technologie für das bestehende Java-Projekt.
- Hilfe bei der Einbindung der notwendigen Spring- und AspectJ-Abhängigkeiten.
- Unterstützung bei der Erstellung der Spring-Konfiguration in `AopConfig.java`.
- Vorschläge zur Implementierung des `LoggingAspect` mit `@Before` und `@AfterThrowing`.
- Hilfe bei der Fehlersuche, insbesondere bei der Aktivierung des Spring-AOP-Proxys und beim Testen der Fehlerprotokollierung.
- Unterstützung bei der Behebung von Warnungen in Visual Studio Code.

Die vorgeschlagenen Änderungen wurden schrittweise übernommen und durch Maven-Builds sowie manuelle Tests überprüft.

#### 8. Fazit

Der `LoggingAspect` wurde erfolgreich implementiert und in die bestehende Anwendung integriert.

Durch den Einsatz von AOP kann die Protokollierung unabhängig von der eigentlichen Geschäftslogik umgesetzt werden. Die Methodenaufrufe und auftretenden Fehler werden zentral erfasst, ohne dass dafür zusätzlicher Logging-Code in die einzelnen Methoden des `BeschwerdeService` eingebaut werden muss.

Die manuellen Tests haben bestätigt, dass sowohl `@Before` als auch `@AfterThrowing` korrekt funktionieren.

### 05 – LLM-Einsatz für AOP und Reflexion

**Identifikation von Cross-cutting Concerns**

Im Rahmen der Weiterentwicklung von CityFeedback wurden die Large Language Models Claude und ChatGPT als unterstützende Werkzeuge eingesetzt. Mithilfe von ChatGPT wurden potenzielle Querschnittsbelange wie Logging, Fehlerprotokollierung, Sicherheitsprüfungen und Performance-Monitoring analysiert. Aufgrund der aktuellen Projektgröße wurde Logging als sinnvollster Anwendungsfall für die AOP-Integration ausgewählt.

**Entwicklung von Aspekten**

Claude unterstützte die Auswahl einer geeigneten AOP-Technologie sowie die Integration von Spring AOP und AspectJ-Abhängigkeiten in das bestehende Java-Projekt. Darüber hinaus wurde das LLM zur Entwicklung der Spring-Konfiguration und des `LoggingAspect` verwendet. Mithilfe der Advice-Typen `@Before` und `@AfterThrowing` können Methodenaufrufe und auftretende Ausnahmen zentral protokolliert werden, ohne die fachliche Geschäftslogik um zusätzliche Logging-Anweisungen erweitern zu müssen.

**Optimierung der Implementierung**

Claude unterstützte ebenfalls die Fehlersuche, die Überprüfung der Fehlerprotokollierung und die Behebung von Entwicklungsumgebungswarnungen. Ergänzend wurde ChatGPT zur Weiterentwicklung des Frontends und zur Implementierung einer HTTP-Schnittstelle für Statusänderungen eingesetzt. Dabei wurde darauf geachtet, die bestehende Service-Struktur und AOP-Integration beizubehalten. Die vorgenommenen Änderungen wurden durch erfolgreiche CI-Durchläufe und manuelle Funktionstests überprüft.

**Kritische Reflexion und Erkenntnisse**

Der Einsatz von LLMs erleichterte insbesondere die Einarbeitung in AOP und reduzierte den Aufwand bei der Implementierung. Technische Zusammenhänge konnten schneller verstanden und mögliche Lösungsansätze gezielt betrachtet werden.

Eine Herausforderung besteht darin, dass LLM-generierter Code nicht automatisch mit der bestehenden Projektarchitektur kompatibel ist. Insbesondere bei Spring AOP müssen die Konfiguration, die Pointcuts und die Verwendung von Proxy-Objekten korrekt aufeinander abgestimmt sein. Zudem sollte bei der Protokollierung darauf geachtet werden, keine sensiblen Benutzerdaten offenzulegen.

Für zukünftige Entwicklungen nehmen wir mit, dass möglichst konkrete Prompts unter Berücksichtigung der vorhandenen Projektstruktur hilfreich sind. Generierte Vorschläge sollten kritisch hinterfragt, nachvollzogen und durch Tests überprüft werden. LLMs stellen somit eine wertvolle Unterstützung für die Softwareentwicklung dar, ersetzen jedoch weder das eigene technische Verständnis noch die Verantwortung für die Qualität des Quellcodes.

# Übung 7: Funktionale Programmierkonzepte in der Projektentwicklung 

## 01: Analyse des eigenen Codes

### 1. Ziel der Analyse

Im Rahmen dieser Aufgabe wurde der bestehende Java-Code des Projekts CityFeedback auf Möglichkeiten zur Anwendung funktionaler Programmierkonzepte untersucht.

Dabei wurden drei Stellen identifiziert, an denen insbesondere die Stream API, funktionale Interfaces und Method References eingesetzt werden können. Ziel der geplanten Überarbeitungen ist es, den Code übersichtlicher und deklarativer zu gestalten und den manuellen Verwaltungsaufwand zu reduzieren.

### 2. Identifizierte Stelle 1: Verarbeitung von Domain-Events

**Datei:** `BeschwerdeService.java`

#### Aktueller Code

In der Methode `verarbeiteEvents()` werden die Domain-Events aktuell mit einer klassischen for-Schleife verarbeitet:

```java
for (var event : complaint.getDomainEvents()) {
    eventHandler.handle(event);
}
```

#### Geplante Überarbeitung

Die Schleife soll durch die `forEach()`-Methode und eine Method Reference ersetzt werden:

```java
complaint.getDomainEvents()
        .forEach(eventHandler::handle);
```

#### Erwartete Verbesserungen

- Kürzerer und übersichtlicherer Code.
- Verwendung einer Method Reference (`eventHandler::handle`).
- Nutzung des funktionalen Interfaces `Consumer` durch `forEach()`.
- Deklarative Beschreibung der Event-Verarbeitung.

### 3. Identifizierte Stelle 2: Abruf aller Beschwerden

**Datei:** `BeschwerdeSpeicher.java`

#### Aktueller Code

Die Methode `findAll()` erstellt momentan eine neue Liste aus allen gespeicherten Beschwerden:

```java
@Override
public List<Complaint> findAll() {
    return new ArrayList<>(beschwerden.values());
}
```

#### Geplante Überarbeitung

Die Erstellung der Liste soll mithilfe der Stream API erfolgen:

```java
@Override
public List<Complaint> findAll() {
    return beschwerden.values().stream().toList();
}
```

#### Erwartete Verbesserungen

- Anwendung der Stream API zur Verarbeitung der gespeicherten Beschwerden.
- Deklarative Umwandlung der Sammlung in eine Liste.
- Kompaktere Implementierung.
- Die zurückgegebene Liste ist unveränderlich, wodurch unbeabsichtigte Änderungen durch aufrufende Stellen verhindert werden.

Dabei ist zu beachten, dass sich die Rückgabeliste gegenüber der bisherigen veränderbaren `ArrayList` anders verhält.

### 4. Identifizierte Stelle 3: Verarbeitung der Formulardaten

**Datei:** `BeschwerdeServer.java`

#### Aktueller Code

In der Methode `leseFormular()` werden die einzelnen Formulareinträge aktuell mit einer for-Schleife verarbeitet und in einer Map gespeichert:

```java
for (String eintrag : text.split("&")) {

    String[] teil = eintrag.split("=", 2);

    String schluessel = URLDecoder.decode(
            teil[0], StandardCharsets.UTF_8);

    String wert = URLDecoder.decode(
            teil.length > 1 ? teil[1] : "",
            StandardCharsets.UTF_8);

    felder.put(schluessel, wert);
}
```

#### Geplante Überarbeitung

Die Verarbeitung soll mithilfe der Stream API und `Collectors.toMap()` umgesetzt werden:

```java
Map<String, String> felder = Arrays.stream(text.split("&"))
        .map(eintrag -> eintrag.split("=", 2))
        .collect(Collectors.toMap(
                teil -> URLDecoder.decode(
                        teil[0], StandardCharsets.UTF_8),
                teil -> URLDecoder.decode(
                        teil.length > 1 ? teil[1] : "",
                        StandardCharsets.UTF_8),
                (alterWert, neuerWert) -> neuerWert
        ));
```

#### Erwartete Verbesserungen

- Nutzung der Stream API zur Verarbeitung der Formulareinträge.
- Deklarative Transformation der einzelnen Einträge.
- Verwendung von `Collectors.toMap()` zur Erstellung der Ergebnis-Map.
- Weniger manueller Verwaltungsaufwand durch den Wegfall der Schleife.

Der Merge-Parameter stellt sicher, dass bei mehrfach vorkommenden Schlüsseln weiterhin der zuletzt gelesene Wert übernommen wird.

### 5. Zusammenfassung

Bei der Analyse des CityFeedback-Projekts wurden drei geeignete Stellen für die Anwendung funktionaler Programmierkonzepte gefunden:

1. Verarbeitung von Domain-Events im `BeschwerdeService.java` mithilfe von `forEach()` und einer Method Reference.
2. Abruf der Beschwerden im `BeschwerdeSpeicher.java` mithilfe der Stream API.
3. Verarbeitung der Formulardaten im `BeschwerdeServer.java` mithilfe von Streams und `Collectors.toMap()`.

Die geplanten Änderungen sollen die Lesbarkeit verbessern, den Code kompakter gestalten und funktionale Konzepte stärker in das bestehende Java-Projekt integrieren.

Die tatsächliche Umsetzung und Überprüfung durch Tests erfolgt im Rahmen von Aufgabe 2.

## 02: Implementierung funktionaler Konzepte

### 1. Ziel

In dieser Aufgabe wurden funktionale Programmierkonzepte in das bestehende Java-Projekt CityFeedback integriert. Ziel war es, vorhandenen Code deklarativer, kompakter und besser lesbar zu gestalten.

Die Änderungen wurden mit JUnit-Tests überprüft.

### 2. Umgesetzte Änderungen

#### 2.1 Method Reference und forEach – BeschwerdeService.java

**Vorher:**
```java
for (var event : complaint.getDomainEvents()) {
    eventHandler.handle(event);
}
```

**Nachher:**
```java
complaint.getDomainEvents()
        .forEach(eventHandler::handle);
```

Die klassische for-Schleife wurde durch `forEach()` und eine Methodenreferenz ersetzt. Dadurch wird die Verarbeitung der Domain Events kürzer und deklarativer.

Die Methodenreferenz `eventHandler::handle` übergibt jedes Event direkt an die entsprechende Methode.

#### 2.2 Stream API – BeschwerdeSpeicher.java

**Vorher:**
```java
return new ArrayList<>(beschwerden.values());
```

**Nachher:**
```java
return beschwerden.values().stream().toList();
```

Die Werte der Map werden nun mithilfe der Stream API in eine Liste umgewandelt.

Dadurch wird der Code kompakter. Außerdem entfällt der zusätzliche Import von `ArrayList`.

Zu beachten ist, dass `toList()` eine nicht veränderbare Liste zurückgibt.

#### 2.3 Stream API und Collectors – BeschwerdeServer.java

**Vorher:**
```java
Map<String, String> felder = new HashMap<>();

for (String eintrag : text.split("&")) {
    String[] teil = eintrag.split("=", 2);

    String schluessel = URLDecoder.decode(
            teil[0], StandardCharsets.UTF_8);

    String wert = URLDecoder.decode(
            teil.length > 1 ? teil[1] : "",
            StandardCharsets.UTF_8);

    felder.put(schluessel, wert);
}
```

**Nachher:**
```java
return Arrays.stream(text.split("&"))
        .map(eintrag -> eintrag.split("=", 2))
        .collect(Collectors.toMap(
                teil -> URLDecoder.decode(
                        teil[0], StandardCharsets.UTF_8),
                teil -> URLDecoder.decode(
                        teil.length > 1 ? teil[1] : "",
                        StandardCharsets.UTF_8),
                (alterWert, neuerWert) -> neuerWert
        ));
```

Die Verarbeitung der Formulardaten wurde auf die Stream API umgestellt.

- `Arrays.stream()` erzeugt einen Stream aus den Formulareinträgen.
- `map()` zerlegt die Einträge in Schlüssel und Werte.
- `Collectors.toMap()` erstellt daraus die Map.

Die Merge-Funktion stellt sicher, dass bei mehrfach vorkommenden Schlüsseln weiterhin der letzte Wert übernommen wird.

#### 2.4 Funktionale Schnittstelle – DomainEventHandler.java

Die Schnittstelle wurde mit der Annotation `@FunctionalInterface` gekennzeichnet.

```java
@FunctionalInterface
public interface DomainEventHandler {

    void handle(DomainEvent event);
}
```

Die Annotation kennzeichnet die Schnittstelle ausdrücklich als funktionale Schnittstelle. Sie besitzt genau eine abstrakte Methode und kann deshalb mit Lambda-Ausdrücken und Methodenreferenzen verwendet werden.

Der Compiler überprüft außerdem, ob die Bedingungen für eine funktionale Schnittstelle erfüllt sind.

#### 2.5 Optional – BeschwerdeService.java und BeschwerdeSpeicher.java

`Optional<Complaint>` wurde bereits in der bestehenden Implementierung verwendet und im Rahmen dieser Aufgabe beibehalten.

Beispiel aus `BeschwerdeSpeicher.java`:

```java
@Override
public Optional<Complaint> findById(String id) {
    if (id == null) {
        return Optional.empty();
    }

    return Optional.ofNullable(beschwerden.get(id));
}
```

Auch im `BeschwerdeService.java` wird `Optional<Complaint>` bei der Suche nach Beschwerden verwendet.

Dadurch können möglicherweise nicht vorhandene Beschwerden behandelt werden, ohne direkt mit `null` arbeiten zu müssen.

### 3. Tests und Ergebnis

Nach den Änderungen wurden die Tests mit folgendem Maven-Befehl ausgeführt:

```bash
mvn test
```

Alle Tests wurden erfolgreich ausgeführt.

Damit konnten die funktionalen Programmierkonzepte erfolgreich in das CityFeedback-Projekt integriert werden.

### 4. Fazit

Durch die Verwendung der Stream API, von Methodenreferenzen und funktionalen Schnittstellen konnte der bestehende Code an mehreren Stellen kompakter und deklarativer gestaltet werden.

Die bereits vorhandene Verwendung von `Optional` unterstützt zusätzlich einen sicheren Umgang mit möglicherweise fehlenden Werten.

Die Änderungen wurden schrittweise vorgenommen und nach jeder Anpassung durch Tests überprüft.

## 03: Collection Processing

Im Rahmen dieser Aufgabe wurde die bestehende Klasse `BeschwerdeService.java` um zwei Methoden zur funktionalen Verarbeitung von Beschwerden erweitert.
Dabei wurden drei funktionale Collection-Operationen umgesetzt:
- Gruppierung von Daten
- Aggregation / Reduktion
- Filtering mit mehreren Kriterien

### 1. Gruppierung und Aggregation nach Beschwerdestatus

Die Methode `beschwerdenNachStatusZaehlen()` gruppiert alle gespeicherten Beschwerden anhand ihres Bearbeitungsstatus und ermittelt die Anzahl der Beschwerden pro Status.

```java
public Map<ComplaintStatus, Long> beschwerdenNachStatusZaehlen() {
    return repository.findAll().stream()
            .collect(Collectors.groupingBy(
                    Complaint::getStatus,
                    Collectors.counting()
            ));
}
```

Hierbei werden folgende funktionale Konzepte verwendet:

- Stream API zur Verarbeitung der Beschwerden
- Method Reference (`Complaint::getStatus`)
- `Collectors.groupingBy()` zur Gruppierung
- `Collectors.counting()` zur Aggregation

Dadurch kann auf explizite Schleifen und manuelle Zählvariablen verzichtet werden. Die Methode eignet sich beispielsweise als Grundlage für eine Beschwerdestatistik der Stadtverwaltung.

### 2. Filtering mit mehreren Kriterien

Die Methode `beschwerdenFiltern()` ermöglicht die gezielte Filterung von Beschwerden nach Status und Kategorie.

```java
public List<Complaint> beschwerdenFiltern(
        ComplaintStatus status, String kategorie) {

    return repository.findAll().stream()
            .filter(beschwerde -> beschwerde.getStatus() == status)
            .filter(beschwerde -> beschwerde.getCategory().equals(kategorie))
            .toList();
}
```

Mithilfe von Lambda-Ausdrücken und der Stream-Operation `filter()` werden beide Kriterien nacheinander überprüft. Die Implementierung ist kompakt, verständlich und kann bei Bedarf um weitere Filterkriterien erweitert werden.

### 3. Tests und Qualitätssicherung

Zur Überprüfung der neuen Methoden wurden vier zusätzliche JUnit-Tests in `BeschwerdeServiceTest.java` implementiert.

| Testfall | Erwartetes Ergebnis |
| --- | --- |
| Gruppierung und Aggregation | Korrekte Anzahl pro Status |
| Filtering nach Status und Kategorie | Nur passende Beschwerden |
| Leerer Beschwerdespeicher | Leere Map |
| Filtering ohne Treffer | Leere Liste |

Die Tests berücksichtigen sowohl reguläre Anwendungsfälle als auch Randfälle. Die automatisierte Überprüfung erfolgte über die bestehende GitHub-Actions-CI-Pipeline mit folgendem Maven-Befehl:

```bash
mvn -B clean verify
```

Ein zunächst aufgetretener Kompilierungsfehler in der Testklasse wurde mithilfe der CI-Fehlermeldungen identifiziert und behoben. Der anschließende CI-Durchlauf (#108) war erfolgreich.

### 4. Integration in die bestehende Architektur

Die neuen Methoden wurden in den bestehenden Application Service integriert. Die DDD-Struktur und die vorhandene Repository-Anbindung bleiben unverändert. Für die Implementierung waren keine zusätzlichen Bibliotheken oder Änderungen am Frontend erforderlich.

### 5. LLM-Einsatz

ChatGPT wurde zur Auswahl geeigneter funktionaler Collection-Operationen, zur Unterstützung bei der Implementierung und zur Erstellung der JUnit-Tests eingesetzt. Zusätzlich unterstützte das LLM die Analyse und Behebung des Kompilierungsfehlers anhand der CI-Protokolle. Die abschließende technische Überprüfung erfolgte durch die automatisierte CI-Pipeline.

### Fazit

Durch den Einsatz funktionaler Programmierkonzepte konnten drei Collection-Operationen mit zwei übersichtlichen Methoden umgesetzt werden. Die bestehende Architektur wurde beibehalten und die neuen Funktionen durch automatisierte Tests abgesichert.

## 04: Reflexion

### Vorteile und Nachteile der funktionalen Programmierung

Im Rahmen der siebten Übung haben wir verschiedene funktionale Programmierkonzepte in unserem Projekt CityFeedback angewendet. Durch den Einsatz der Java Stream API, Lambda-Ausdrücke, Method References und funktionaler Interfaces konnten wir bestehende Implementierungen vereinfachen und neue Funktionen ergänzen. Ein wesentlicher Vorteil besteht darin, dass explizite Schleifen und manuelle Zwischenvariablen reduziert werden können. Allerdings können komplexe Stream-Operationen insbesondere für unerfahrene Entwickler zunächst schwer verständlich sein. Zudem führt funktionale Programmierung nicht automatisch zu einer besseren Performance.

### Eingesetzte Technologien und LLM-Unterstützung

Für die Umsetzung verwendeten wir Java 17, die Java Stream API, Collectors, Optional und JUnit. ChatGPT unterstützte uns bei der Identifikation geeigneter funktionaler Ansätze, der Implementierung neuer Methoden sowie der Erstellung von Testfällen. Die vorgeschlagenen Lösungen wurden an unsere bestehende Projektstruktur angepasst und mithilfe automatisierter Tests überprüft. Dadurch konnten wir den Entwicklungsaufwand reduzieren, ohne zusätzliche Bibliotheken einzubinden.

### Auswirkungen auf Codequalität und Lesbarkeit

Insbesondere die Gruppierung und Aggregation von Beschwerden nach ihrem Bearbeitungsstatus sowie die Filterung nach Status und Kategorie konnten kompakt umgesetzt werden. Die verwendeten Stream-Operationen verdeutlichen, welche Ergebnisse erzielt werden sollen, ohne jeden einzelnen Verarbeitungsschritt imperativ beschreiben zu müssen. Die bestehende DDD-Struktur blieb unverändert. Durch die Integration in den vorhandenen Application Service bleiben die Verantwortlichkeiten klar getrennt.

### Herausforderungen bei der Umsetzung

Eine Herausforderung bestand darin, die funktionalen Konzepte sinnvoll in den bestehenden Code zu integrieren. Außerdem trat beim Einfügen der neuen JUnit-Tests ein Kompilierungsfehler durch falsch positionierte geschweifte Klammern auf. Dieser wurde durch unsere GitHub-Actions-CI-Pipeline automatisch erkannt. Mithilfe der Fehlermeldungen und der Unterstützung von ChatGPT konnte der Fehler identifiziert und behoben werden. Der anschließende CI-Durchlauf war erfolgreich. Dieses Beispiel verdeutlicht die Bedeutung automatisierter Qualitätssicherung.

### Lessons Learned

Wir haben gelernt, dass funktionale Programmierkonzepte eine sinnvolle Ergänzung zur objektorientierten Programmierung darstellen. Besonders bei der Verarbeitung von Collections bieten Streams und Lambda-Ausdrücke Vorteile hinsichtlich der Lesbarkeit und Erweiterbarkeit. Gleichzeitig sollte ihr Einsatz bewusst erfolgen, um unnötige Komplexität zu vermeiden. Der Einsatz eines LLM kann die Entwicklung beschleunigen, ersetzt jedoch weder das eigene Verständnis noch automatisierte Tests. Für zukünftige Projekte möchten wir funktionale Konzepte gezielt dort einsetzen, wo sie einen konkreten Mehrwert für die Codequalität und Wartbarkeit bieten.
