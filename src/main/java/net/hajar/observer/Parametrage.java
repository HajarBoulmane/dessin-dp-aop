package net.hajar.observer;

import java.util.ArrayList;
import java.util.List;

// Singleton (instance unique) et sujet du pattern Observer
public class Parametrage {
    private static final Parametrage INSTANCE = new Parametrage();
    private final List<ParametrageObserver> observers = new ArrayList<>();
    private int epaisseur = 1;
    private int couleurContour = 0;
    private int couleurRemplissage = 255;

    private Parametrage() {}

    public static Parametrage getInstance() { return INSTANCE; }

    public void abonner(ParametrageObserver o) { observers.add(o); }
    public void desabonner(ParametrageObserver o) { observers.remove(o); }

    public void modifier(int epaisseur, int couleurContour, int couleurRemplissage) {
        this.epaisseur = epaisseur;
        this.couleurContour = couleurContour;
        this.couleurRemplissage = couleurRemplissage;
        observers.forEach(o -> o.actualiser(this));
    }

    public int getEpaisseur() { return epaisseur; }
    public int getCouleurContour() { return couleurContour; }
    public int getCouleurRemplissage() { return couleurRemplissage; }
}