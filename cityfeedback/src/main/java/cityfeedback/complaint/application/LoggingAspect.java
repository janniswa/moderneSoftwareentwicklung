
package cityfeedback.complaint.application;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* cityfeedback.complaint.application.BeschwerdeService.*(..))")
    public void loggeMethodenaufruf(JoinPoint joinPoint) {
        System.out.println(
                "AOP-Logging: Methode wird aufgerufen: "
                + joinPoint.getSignature().getName()
        );
    }

    @AfterThrowing(
            pointcut = "execution(* cityfeedback.complaint.application.BeschwerdeService.*(..))",
            throwing = "fehler"
    )
    public void loggeFehler(
            JoinPoint joinPoint,
            Throwable fehler
    ) {
        System.out.println(
                "AOP-Logging: FEHLER in Methode "
                + joinPoint.getSignature().getName()
                + ": " + fehler
        );
    }
}
