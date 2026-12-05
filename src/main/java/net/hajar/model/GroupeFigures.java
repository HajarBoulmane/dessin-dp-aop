package net.hajar.model;

import java.util.ArrayList;
import java.util.List;

// Composite : un groupe contient des figures et d'autres groupes
public class GroupeFigures extends Figure {
    private final String nom;
    private final List<Figure> figures = new ArrayList<>();

    public GroupeFigures(String nom) { this.nom = nom; }

    public void ajouter(Figure f) {
        if (f == this || (f instanceof GroupeFigures && ((GroupeFigures) f).contient(this)))
            throw new IllegalArgumentException("Cycle interdit dans les groupes");
        figures.add(f);
    }

    public void supprimer(Figure f) { figures.remove(f); }

    private boolean contient(Figure cible) {
        return figures.stream().anyMatch(
                f -> f == cible
                        || (f instanceof GroupeFigures && ((GroupeFigures) f).contient(cible)));
    }

    @Override
    public double surface() { return figures.stream().mapToDouble(Figure::surface).sum(); }

    @Override
    public double perimetre() { return figures.stream().mapToDouble(Figure::perimetre).sum(); }

    @Override
    public String dessiner() {
        StringBuilder sb = new StringBuilder("Groupe " + nom);
        for (Figure f : figures)
            sb.append("\n  ").append(f.dessiner().replace("\n", "\n  "));
        return sb.toString();
    }
}