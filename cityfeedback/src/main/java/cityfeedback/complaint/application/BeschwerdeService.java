
package cityfeedback.complaint.application;

import cityfeedback.complaint.domain.Complaint;
import cityfeedback.complaint.domain.ComplaintStatus;
import cityfeedback.complaint.domain.repository.ComplaintRepository;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class BeschwerdeService {

    private final ComplaintRepository repository;
    private final DomainEventHandler eventHandler;

    public BeschwerdeService(
            ComplaintRepository repository,
            DomainEventHandler eventHandler) {

        this.repository = Objects.requireNonNull(repository);
        this.eventHandler = Objects.requireNonNull(eventHandler);
    }

    // Neue Beschwerde erstellen, speichern und Events verarbeiten
    public Complaint beschwerdeErstellen(
            String buergerId,
            String titel,
            String beschreibung,
            String kategorie) {

        Complaint beschwerde = Complaint.create(
                buergerId, titel, beschreibung, kategorie
        );

        repository.save(beschwerde);
        verarbeiteEvents(beschwerde);

        return beschwerde;
    }

    // Alle gespeicherten Beschwerden abrufen
    public List<Complaint> alleBeschwerden() {
        return repository.findAll();
    }

    // Beschwerden nach Status gruppieren und zählen
    public Map<ComplaintStatus, Long> beschwerdenNachStatusZaehlen() {
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(
                        Complaint::getStatus,
                        Collectors.counting()
                ));
    }

    // Beschwerden nach Status und Kategorie filtern
    public List<Complaint> beschwerdenFiltern(
            ComplaintStatus status, String kategorie) {

        return repository.findAll().stream()
                .filter(beschwerde -> beschwerde.getStatus() == status)
                .filter(beschwerde -> beschwerde.getCategory().equals(kategorie))
                .toList();
    }

    // Eine bestimmte Beschwerde suchen
    public Optional<Complaint> beschwerdeFinden(String id) {
        return repository.findById(id);
    }

    // Beschwerde in Bearbeitung nehmen
    public void beschwerdeInBearbeitungNehmen(String id) {

        Complaint beschwerde = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Beschwerde wurde nicht gefunden."
                        )
                );

        beschwerde.startProcessing();
        repository.save(beschwerde);
        verarbeiteEvents(beschwerde);
    }

    // Beschwerde lösen
    public void beschwerdeLoesen(String id) {

        Complaint beschwerde = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Beschwerde wurde nicht gefunden."
                        )
                );

        beschwerde.resolve();
        repository.save(beschwerde);
        verarbeiteEvents(beschwerde);
    }

    // Domain-Events verarbeiten
    private void verarbeiteEvents(Complaint complaint) {
        complaint.getDomainEvents()
            .forEach(eventHandler::handle);

        complaint.clearDomainEvents();
    }
}
