package net.hajar.model;

import java.awt.*;

public class Cercle extends FigureSimple {
    private final Point centre;
    private final int rayon;

    public Cercle(Point centre, int rayon) {
        if (centre == null || rayon <= 0) throw new IllegalArgumentException("Cercle invalide");
        this.centre = centre;
        this.rayon = rayon;
    }

    @Override
    public double surface() { return Math.PI * rayon * rayon; }

    @Override
    public double perimetre() { return 2 * Math.PI * rayon; }

    @Override
    public String dessiner() {
        return "Cercle centre=" + centre + " R=" + rayon + style();
    }
}