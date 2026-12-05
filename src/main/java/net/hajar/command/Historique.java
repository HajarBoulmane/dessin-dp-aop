package net.hajar.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class Historique {
    private final Deque<Commande> pile = new ArrayDeque<>();

    public void executer(Commande c) {
        c.executer();
        pile.push(c);   // empilee seulement si l'execution a reussi
    }

    public void annuler() {
        if (pile.isEmpty()) return;
        pile.peek().annuler();
        pile.pop();
    }
}