
package cityfeedback.complaint.application;

import cityfeedback.complaint.domain.repository.ComplaintRepository;
import cityfeedback.complaint.infrastructure.BeschwerdeSpeicher;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
@ComponentScan(basePackages = "cityfeedback.complaint")
public class AopConfig {

    @Bean
    public ComplaintRepository complaintRepository() {
        return new BeschwerdeSpeicher();
    }

    @Bean
    public DomainEventHandler domainEventHandler() {
        return new LoggingDomainEventHandler();
    }

    @Bean
    public BeschwerdeService beschwerdeService(
            ComplaintRepository repository,
            DomainEventHandler eventHandler) {

        return new BeschwerdeService(repository, eventHandler);
    }
}
