package net.hajar.model;

import java.io.IOException;
import java.io.ObjectInputStream;
import net.hajar.observer.Parametrage;
import net.hajar.observer.ParametrageObserver;

// Feuille du Composite : possede les attributs graphiques et observe le Parametrage
public abstract class FigureSimple extends Figure implements ParametrageObserver {
    protected int epaisseur;
    protected int couleurContour;
    protected int couleurRemplissage;

    protected FigureSimple() {
        Parametrage p = Parametrage.getInstance();
        actualiser(p);
        p.abonner(this);
    }

    @Override
    public void actualiser(Parametrage p) {
        epaisseur = p.getEpaisseur();
        couleurContour = p.getCouleurContour();
        couleurRemplissage = p.getCouleurRemplissage();
    }

    // apres deserialisation, la figure doit se reabonner
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        Parametrage.getInstance().abonner(this);
    }

    public int getEpaisseur() { return epaisseur; }
    public int getCouleurContour() { return couleurContour; }
    public int getCouleurRemplissage() { return couleurRemplissage; }

    protected String style() {
        return " [epaisseur=" + epaisseur + ", contour=" + couleurContour
                + ", remplissage=" + couleurRemplissage + "]";
    }
}