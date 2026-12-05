package net.hajar.aspects;

import java.util.Scanner;
import net.hajar.security.SecurityContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
public class AuthenticationAspect {
    @Around("execution(public static void net.hajar.Main.main(..))")
    public Object authentifier(ProceedingJoinPoint pjp) throws Throwable {
        Scanner sc = new Scanner(System.in);
        for (int essai = 1; essai <= 3; essai++) {
            System.out.print("Username : ");
            if (!sc.hasNextLine()) break;
            String username = sc.nextLine().trim();
            System.out.print("Mot de passe : ");
            if (!sc.hasNextLine()) break;
            if (SecurityContext.login(username, sc.nextLine().trim()))
                return pjp.proceed();
            System.out.println("Identifiants incorrects");
        }
        System.out.println("Acces a l'application refuse");
        return null;
    }
}