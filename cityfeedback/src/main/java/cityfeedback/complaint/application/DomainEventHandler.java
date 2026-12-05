package cityfeedback.complaint.application;

import cityfeedback.complaint.domain.DomainEvent;

public interface DomainEventHandler {

    void handle(DomainEvent event);
}