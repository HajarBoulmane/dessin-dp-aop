package net.hajar.aspects;

import java.io.IOException;
import java.util.logging.*;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
public class LogAspect {
    private static final Logger LOGGER = Logger.getLogger("journal");

    static {
        try {
            FileHandler fichier = new FileHandler("journal.log");
            fichier.setFormatter(new Formatter() {
                @Override
                public String format(LogRecord r) { return r.getMessage() + System.lineSeparator(); }
            });
            LOGGER.addHandler(fichier);
            LOGGER.setUseParentHandlers(false);
        } catch (IOException e) {
            LOGGER.warning("Fichier journal indisponible : " + e.getMessage());
        }
    }

    // toutes les methodes de l'application, sauf les aspects eux-memes
    @Pointcut("execution(* net.hajar..*(..)) && !within(net.hajar.aspects..*) && !within(net.hajar..*Test)")
    public void application() {}

    @Around("application()")
    public Object journaliser(ProceedingJoinPoint pjp) throws Throwable {
        String methode = pjp.getSignature().toShortString();
        LOGGER.info("[DEBUT] " + methode);
        long t0 = System.nanoTime();
        try {
            return pjp.proceed();
        } finally {
            LOGGER.info("[FIN]   " + methode + " : " + (System.nanoTime() - t0) / 1000 + " us");
        }
    }
}