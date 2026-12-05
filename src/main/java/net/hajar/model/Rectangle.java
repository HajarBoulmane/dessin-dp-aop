package net.hajar.model;

public class Rectangle extends FigureSimple {
    private final Point coin;   // coin superieur gauche
    private final int largeur;
    private final int hauteur;

    public Rectangle(Point coin, int largeur, int hauteur) {
        if (coin == null || largeur <= 0 || hauteur <= 0)
            throw new IllegalArgumentException("Rectangle invalide");
        this.coin = coin;
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public double surface() { return largeur * hauteur; }

    @Override
    public double perimetre() { return 2 * (largeur + hauteur); }

    @Override
    public String dessiner() {
        return "Rectangle coin=" + coin + " L=" + largeur + " H=" + hauteur + style();
    }
}