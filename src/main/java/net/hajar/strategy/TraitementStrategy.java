package net.hajar.strategy;

import java.util.List;
import net.hajar.model.Figure;

public interface TraitementStrategy {
    String traiter(List<Figure> figures);
}