package cityfeedback.complaint.application;

import cityfeedback.complaint.domain.DomainEvent;

@FunctionalInterface
public interface DomainEventHandler {

    void handle(DomainEvent event);
}