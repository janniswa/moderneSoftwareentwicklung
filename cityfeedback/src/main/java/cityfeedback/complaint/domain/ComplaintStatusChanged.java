package cityfeedback.complaint.domain;

import java.time.LocalDateTime;

public record ComplaintStatusChanged(
        String complaintId,
        ComplaintStatus oldStatus,
        ComplaintStatus newStatus,
        LocalDateTime occurredAt
) implements DomainEvent {

    public ComplaintStatusChanged {
        if (complaintId == null || complaintId.isBlank()) {
            throw new IllegalArgumentException(
                    "Die Beschwerde-ID darf nicht leer sein."
            );
        }

        if (oldStatus == null || newStatus == null) {
            throw new IllegalArgumentException(
                    "Der Beschwerdestatus darf nicht null sein."
            );
        }

        if (occurredAt == null) {
            throw new IllegalArgumentException(
                    "Der Ereigniszeitpunkt darf nicht null sein."
            );
        }
    }
}