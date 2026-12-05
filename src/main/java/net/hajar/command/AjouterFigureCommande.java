package net.hajar.command;

import net.hajar.model.Dessin;
import net.hajar.model.Figure;

public class AjouterFigureCommande implements Commande {
    private final Dessin dessin;
    private final Figure figure;

    public AjouterFigureCommande(Dessin dessin, Figure figure) {
        this.dessin = dessin;
        this.figure = figure;
    }

    @Override
    public void executer() { dessin.ajouter(figure); }

    @Override
    public void annuler() { dessin.supprimer(figure); }
}