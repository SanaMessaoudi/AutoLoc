package tn.esprit.autoloc.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long debut = System.currentTimeMillis();

        try {
            // Exécution de la méthode interceptée
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            log.info("[PERFORMANCE] Méthode {} exécutée en {} ms", methodName, duree);
            if (duree > SEUIL_MS) {
                log.warn("[PERFORMANCE] ATTENTION : la méthode {} est lente ({} ms > {} ms)",
                        methodName, duree, SEUIL_MS);
            }
        }
    }
}