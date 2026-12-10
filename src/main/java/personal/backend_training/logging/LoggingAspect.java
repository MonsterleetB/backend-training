package personal.backend_training.logging;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(public * personal.backend_training.services.*.*(..)) && !within(LoggingAspect)")
    private void publicMethodsFromServicesPackage() {
    }

    @Around(value = "publicMethodsFromServicesPackage()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String methodName = joinPoint.getSignature().getName();
        logger.debug(">> {}() - {}", methodName, Arrays.toString(args));

        long startTime = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            long elapsedTime = System.currentTimeMillis() - startTime;
            logger.debug("<< {}() - {}ms - {}", methodName, elapsedTime, result);
            return result;
        } catch (Throwable t) {
            long elapsedTime = System.currentTimeMillis() - startTime;
            logger.debug("<< {}() - failed at {}ms - {}", methodName, elapsedTime, t.getMessage());
            throw t;
        }



    }

//    @Before(value = "publicMethodsFromControllersPackage()")
//    public void logBefore(JoinPoint joinPoint) {
//        Object[] args = joinPoint.getArgs();
//        String methodName = joinPoint.getSignature().getName();
//        logger.debug(">> {}() - {}", methodName, Arrays.toString(args));
//    }
//
//    @AfterReturning(value = "publicMethodsFromControllersPackage()", returning = "result")
//    public void logAfter(JoinPoint joinPoint, Object result) {
//        String methodName = joinPoint.getSignature().getName();
//        logger.debug("<< {}() - {}", methodName, result);
//    }

}
