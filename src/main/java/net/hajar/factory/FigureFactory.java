package net.hajar.factory;

import net.hajar.model.*;

// Factory : centralise la creation des figures
public final class FigureFactory {
    private FigureFactory() {}

    public static Figure creer(String type, int x, int y, int... dimensions) {
        Point p = new Point(x, y);
        switch (type.toLowerCase()) {
            case "cercle":
                return new Cercle(p, dimensions[0]);
            case "rectangle":
                return new Rectangle(p, dimensions[0], dimensions[1]);
            default:
                throw new IllegalArgumentException("Type inconnu : " + type);
        }
    }
}