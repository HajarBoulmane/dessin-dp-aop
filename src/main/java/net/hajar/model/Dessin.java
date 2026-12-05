package net.hajar.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import net.hajar.aspects.SecuredBy;
import net.hajar.strategy.SurfaceTotaleStrategy;
import net.hajar.strategy.TraitementStrategy;

public class Dessin implements Serializable {
    private final List<Figure> figures = new ArrayList<>();
    private transient TraitementStrategy strategy = new SurfaceTotaleStrategy();

    public void setStrategy(TraitementStrategy strategy) { this.strategy = strategy; }

    @SecuredBy(roles = {"ADMIN"})
    public void ajouter(Figure f) { figures.add(f); }

    @SecuredBy(roles = {"ADMIN"})
    public void supprimer(Figure f) { figures.remove(f); }

    @SecuredBy(roles = {"ADMIN", "USER"})
    public void afficher() { figures.forEach(f -> System.out.println(f.dessiner())); }

    @SecuredBy(roles = {"ADMIN", "USER"})
    public String traiter() { return strategy.traiter(getFigures()); }

    @SecuredBy(roles = {"ADMIN"})
    public void serialiser(String fichier) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fichier))) {
            out.writeObject(this);
        }
    }

    public static Dessin charger(String fichier) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fichier))) {
            return (Dessin) in.readObject();
        }
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        strategy = new SurfaceTotaleStrategy();
    }

    public List<Figure> getFigures() { return List.copyOf(figures); }
}