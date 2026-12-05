package cityfeedback.complaint.application;

import cityfeedback.complaint.domain.ComplaintCreated;
import cityfeedback.complaint.domain.ComplaintStatusChanged;
import cityfeedback.complaint.domain.DomainEvent;

public class LoggingDomainEventHandler implements DomainEventHandler {

    @Override
    public void handle(DomainEvent event) {

        if (event instanceof ComplaintCreated created) {

            System.out.println(
                    "Event: Beschwerde erstellt. ID: "
                    + created.complaintId()
            );

        } else if (event instanceof ComplaintStatusChanged changed) {

            System.out.println(
                    "Event: Beschwerdestatus geändert. ID: "
                    + changed.complaintId()
                    + ", Alter Status: " + changed.oldStatus()
                    + ", Neuer Status: " + changed.newStatus()
            );
        }
    }
}