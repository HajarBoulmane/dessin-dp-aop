package net.hajar.strategy;

import java.util.List;
import java.util.Locale;
import net.hajar.model.Figure;

public class SurfaceTotaleStrategy implements TraitementStrategy {
    @Override
    public String traiter(List<Figure> figures) {
        double total = figures.stream().mapToDouble(Figure::surface).sum();
        return String.format(Locale.US, "Surface totale : %.2f", total);
    }
}