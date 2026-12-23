package cityfeedback.complaint.application;

import cityfeedback.complaint.domain.Complaint;
import cityfeedback.complaint.domain.ComplaintStatus;
import cityfeedback.complaint.domain.DomainEvent;
import cityfeedback.complaint.infrastructure.BeschwerdeSpeicher;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BeschwerdeServiceTest {

    private BeschwerdeSpeicher speicher;
    private BeschwerdeService service;

    @BeforeEach
    void vorbereiten() {
        speicher = new BeschwerdeSpeicher();
        service = new BeschwerdeService(
                speicher,
                event -> { }
        );
    }

    @Test
    void beschwerdeWirdErstelltUndGespeichert() {
        Complaint beschwerde = service.beschwerdeErstellen(
                "buerger-1",
                "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        assertNotNull(beschwerde.getId());
        assertEquals("Defekte Straßenlaterne", beschwerde.getTitle());
        assertTrue(speicher.findById(beschwerde.getId()).isPresent());
    }

    @Test
    void alleBeschwerdenWerdenZurueckgegeben() {
        service.beschwerdeErstellen(
                "buerger-1",
                "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        service.beschwerdeErstellen(
                "buerger-2",
                "Schlagloch auf der Straße",
                "Auf der Hauptstraße befindet sich ein Schlagloch.",
                "Verkehr"
        );

        assertEquals(2, service.alleBeschwerden().size());
    }

    @Test
    void bestehendeBeschwerdeWirdGefunden() {
        Complaint beschwerde = service.beschwerdeErstellen(
                "buerger-1",
                "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        assertTrue(service.beschwerdeFinden(
                beschwerde.getId()).isPresent());
    }

    @Test
    void unbekannteBeschwerdeWirdNichtGefunden() {
        assertTrue(service.beschwerdeFinden(
                "unbekannte-id").isEmpty());
    }

    @Test
    void ungueltigerTitelWirdAbgelehnt() {
        assertThrows(IllegalArgumentException.class,
                () -> service.beschwerdeErstellen(
                        "buerger-1",
                        "",
                        "Die Straßenlaterne funktioniert nicht.",
                        "Beleuchtung"
                ));

        assertTrue(service.alleBeschwerden().isEmpty());
    }

    @Test
    void repositoryDarfNichtNullSein() {
        assertThrows(NullPointerException.class,
                () -> new BeschwerdeService(null, event -> { }));
    }

    @Test
    void beschwerdeKannInBearbeitungGenommenWerden() {
        Complaint beschwerde = service.beschwerdeErstellen(
                "buerger-1",
                "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        service.beschwerdeInBearbeitungNehmen(beschwerde.getId());

        assertEquals(
                ComplaintStatus.IN_PROGRESS,
                beschwerde.getStatus()
        );
    }

    @Test
    void beschwerdeKannGeloestWerden() {
        Complaint beschwerde = service.beschwerdeErstellen(
                "buerger-1",
                "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        service.beschwerdeLoesen(beschwerde.getId());

        assertEquals(
                ComplaintStatus.RESOLVED,
                beschwerde.getStatus()
        );
    }

    @Test
    void erstellenEinerBeschwerdeVerarbeitetComplaintCreatedEvent() {

        List<DomainEvent> verarbeiteteEvents = new ArrayList<>();

        BeschwerdeService testService = new BeschwerdeService(
                speicher,
                verarbeiteteEvents::add
        );

        testService.beschwerdeErstellen(
                "buerger-1",
                "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        assertEquals(1, verarbeiteteEvents.size());
        assertInstanceOf(
                cityfeedback.complaint.domain.ComplaintCreated.class,
                verarbeiteteEvents.get(0)
        );
    }

    @Test
    void statusAenderungVerarbeitetComplaintStatusChangedEvent() {

        List<DomainEvent> verarbeiteteEvents = new ArrayList<>();

        BeschwerdeService testService = new BeschwerdeService(
                speicher,
                verarbeiteteEvents::add
        );

        Complaint beschwerde = testService.beschwerdeErstellen(
                "buerger-1",
                "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        // Erstellungs-Event aus der Liste entfernen
        verarbeiteteEvents.clear();

        testService.beschwerdeInBearbeitungNehmen(beschwerde.getId());

        assertEquals(1, verarbeiteteEvents.size());
        assertInstanceOf(
                cityfeedback.complaint.domain.ComplaintStatusChanged.class,
                verarbeiteteEvents.get(0)
        );
    }

    @Test
    void loesenEinerBeschwerdeVerarbeitetStatusChangedEvent() {

        List<DomainEvent> verarbeiteteEvents = new ArrayList<>();

        BeschwerdeService testService = new BeschwerdeService(
                speicher,
                verarbeiteteEvents::add
        );

        Complaint beschwerde = testService.beschwerdeErstellen(
                "buerger-1",
                "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        verarbeiteteEvents.clear();

        testService.beschwerdeLoesen(beschwerde.getId());

        assertEquals(1, verarbeiteteEvents.size());
        assertInstanceOf(
                cityfeedback.complaint.domain.ComplaintStatusChanged.class,
                verarbeiteteEvents.get(0)
        );
    }

    // Übung 7 – Aufgabe 3: Collection Processing

    @Test
    void beschwerdenWerdenNachStatusGruppiertUndGezaehlt() {
        service.beschwerdeErstellen(
                "buerger-1", "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        service.beschwerdeErstellen(
                "buerger-2", "Defekte Ampel",
                "Die Ampel funktioniert nicht.",
                "Verkehr"
        );

        Complaint beschwerde = service.beschwerdeErstellen(
                "buerger-3", "Schlagloch",
                "Auf der Straße befindet sich ein Schlagloch.",
                "Verkehr"
        );

        service.beschwerdeInBearbeitungNehmen(beschwerde.getId());

        Map<ComplaintStatus, Long> ergebnis =
                service.beschwerdenNachStatusZaehlen();

        assertEquals(Map.of(
                ComplaintStatus.OPEN, 2L,
                ComplaintStatus.IN_PROGRESS, 1L
        ), ergebnis);
    }

    @Test
    void beschwerdenWerdenNachStatusUndKategorieGefiltert() {
        Complaint passendeBeschwerde = service.beschwerdeErstellen(
                "buerger-1", "Defekte Straßenlaterne",
                "Die Straßenlaterne funktioniert nicht.",
                "Beleuchtung"
        );

        service.beschwerdeErstellen(
                "buerger-2", "Schlagloch",
                "Auf der Straße befindet sich ein Schlagloch.",
                "Verkehr"
        );

        Complaint andereBeschwerde = service.beschwerdeErstellen(
                "buerger-3", "Defekte Parkbeleuchtung",
                "Die Beleuchtung im Park ist ausgefallen.",
                "Beleuchtung"
        );

        service.beschwerdeInBearbeitungNehmen(
                andereBeschwerde.getId()
        );

        List<Complaint> ergebnis = service.beschwerdenFiltern(
                ComplaintStatus.OPEN, "Beleuchtung"
        );

        assertEquals(1, ergebnis.size());
        assertEquals(passendeBeschwerde.getId(),
                ergebnis.get(0).getId());
    }

    @Test
    void statusstatistikIstBeiLeeremSpeicherLeer() {
        assertTrue(
                service.beschwerdenNachStatusZaehlen().isEmpty()
        );
    }

    @Test
    void filterungOhneTrefferLiefertLeereListe() {
        service.beschwerdeErstellen(
                "buerger-1", "Schlagloch",
                "Auf der Straße befindet sich ein Schlagloch.",
                "Verkehr"
        );

        assertTrue(service.beschwerdenFiltern(
                ComplaintStatus.OPEN, "Beleuchtung"
        ).isEmpty());
    }
}
