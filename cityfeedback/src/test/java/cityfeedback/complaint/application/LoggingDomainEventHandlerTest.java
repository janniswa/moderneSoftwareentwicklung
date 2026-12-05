
package cityfeedback.complaint.application;

import cityfeedback.complaint.domain.ComplaintCreated;
import cityfeedback.complaint.domain.ComplaintStatus;
import cityfeedback.complaint.domain.ComplaintStatusChanged;
import cityfeedback.complaint.domain.DomainEvent;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class LoggingDomainEventHandlerTest {

    private final ByteArrayOutputStream ausgabe =
            new ByteArrayOutputStream();

    private final PrintStream standardAusgabe = System.out;

    private LoggingDomainEventHandler handler;

    @BeforeEach
    void vorbereiten() {
        System.setOut(new PrintStream(ausgabe));
        handler = new LoggingDomainEventHandler();
    }

    @AfterEach
    void aufraeumen() {
        System.setOut(standardAusgabe);
    }

    @Test
    void complaintCreatedEventWirdProtokolliert() {
        DomainEvent event = new ComplaintCreated(
                "beschwerde-1",
                LocalDateTime.now()
        );

        handler.handle(event);

        assertTrue(ausgabe.toString().contains(
                "Beschwerde erstellt"
        ));
        assertTrue(ausgabe.toString().contains(
                "beschwerde-1"
        ));
    }

    @Test
    void complaintStatusChangedEventWirdProtokolliert() {
        DomainEvent event = new ComplaintStatusChanged(
                "beschwerde-2",
                ComplaintStatus.OPEN,
                ComplaintStatus.IN_PROGRESS,
                LocalDateTime.now()
        );

        handler.handle(event);

        assertTrue(ausgabe.toString().contains(
                "Beschwerdestatus geändert"
        ));
        assertTrue(ausgabe.toString().contains(
                "OPEN"
        ));
        assertTrue(ausgabe.toString().contains(
                "IN_PROGRESS"
        ));
    }

    @Test
    void unbekanntesEventErzeugtKeineAusgabe() {
        DomainEvent event = new DomainEvent() {};

        handler.handle(event);

        assertTrue(ausgabe.toString().isEmpty());
    }
}
