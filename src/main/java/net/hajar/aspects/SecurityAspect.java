package net.hajar.aspects;

import net.hajar.security.SecurityContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
@DeclarePrecedence("net.hajar.aspects.SecurityAspect, net.hajar.aspects.LogAspect")
public class SecurityAspect {
    @Around("execution(@net.hajar.aspects.SecuredBy * *(..)) && @annotation(secured)")
    public Object controler(ProceedingJoinPoint pjp, SecuredBy secured) throws Throwable {
        for (String role : secured.roles())
            if (SecurityContext.hasRole(role)) return pjp.proceed();
        throw new SecurityException("Acces refuse : " + pjp.getSignature().toShortString());
    }
}