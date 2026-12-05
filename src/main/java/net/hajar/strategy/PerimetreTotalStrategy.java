package net.hajar.strategy;

import java.util.List;
import java.util.Locale;
import net.hajar.model.Figure;

public class PerimetreTotalStrategy implements TraitementStrategy {
    @Override
    public String traiter(List<Figure> figures) {
        double total = figures.stream().mapToDouble(Figure::perimetre).sum();
        return String.format(Locale.US, "Perimetre total : %.2f", total);
    }
}