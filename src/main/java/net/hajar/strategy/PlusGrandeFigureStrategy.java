package net.hajar.strategy;

import java.util.Comparator;
import java.util.List;
import net.hajar.model.Figure;

public class PlusGrandeFigureStrategy implements TraitementStrategy {
    @Override
    public String traiter(List<Figure> figures) {
        return figures.stream()
                .max(Comparator.comparingDouble(Figure::surface))
                .map(f -> "Plus grande figure : " + f.dessiner())
                .orElse("Dessin vide");
    }
}