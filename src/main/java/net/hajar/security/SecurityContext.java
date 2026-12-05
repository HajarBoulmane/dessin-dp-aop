package net.hajar.security;

import java.util.Map;
import java.util.Set;

public final class SecurityContext {
    private static class Compte {
        final String motDePasse;
        final Set<String> roles;

        Compte(String motDePasse, Set<String> roles) {
            this.motDePasse = motDePasse;
            this.roles = roles;
        }
    }

    // comptes de demonstration
    private static final Map<String, Compte> COMPTES = Map.of(
            "admin", new Compte("1234", Set.of("ADMIN", "USER")),
            "user", new Compte("1234", Set.of("USER")));

    private static Set<String> roles = Set.of();

    private SecurityContext() {}

    public static boolean login(String username, String motDePasse) {
        Compte c = COMPTES.get(username);
        boolean ok = c != null && c.motDePasse.equals(motDePasse);
        roles = ok ? c.roles : Set.of();
        return ok;
    }

    public static void logout() { roles = Set.of(); }

    public static boolean hasRole(String role) { return roles.contains(role); }
}