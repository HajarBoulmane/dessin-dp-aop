package net.hajar;

import java.io.IOException;
import net.hajar.command.*;
import net.hajar.factory.FigureFactory;
import net.hajar.model.*;
import net.hajar.observer.Parametrage;
import net.hajar.strategy.*;

public class Main {
    public static void main(String[] args) {
        Dessin dessin = new Dessin();
        Figure cercle = FigureFactory.creer("cercle", 0, 0, 5);
        Figure rectangle = FigureFactory.creer("rectangle", 2, 3, 4, 6);

        GroupeFigures groupe = new GroupeFigures("G1");
        GroupeFigures sousGroupe = new GroupeFigures("G2");
        sousGroupe.ajouter(FigureFactory.creer("cercle", 1, 1, 2));
        groupe.ajouter(rectangle);
        groupe.ajouter(sousGroupe);

        essayer(() -> {
            dessin.ajouter(cercle);
            dessin.ajouter(groupe);
        });

        System.out.println("--- Dessin ---");
        essayer(dessin::afficher);

        System.out.println("--- Nouveau parametrage ---");
        Parametrage.getInstance().modifier(3, 10, 20);
        essayer(dessin::afficher);

        System.out.println("--- Strategies ---");
        essayer(() -> System.out.println(dessin.traiter()));
        dessin.setStrategy(new PerimetreTotalStrategy());
        essayer(() -> System.out.println(dessin.traiter()));
        dessin.setStrategy(new PlusGrandeFigureStrategy());
        essayer(() -> System.out.println(dessin.traiter()));

        System.out.println("--- Commande et annulation ---");
        Historique historique = new Historique();
        essayer(() -> {
            historique.executer(new AjouterFigureCommande(dessin,
                    FigureFactory.creer("rectangle", 0, 0, 10, 10)));
            System.out.println("Apres ajout : " + dessin.getFigures().size() + " elements");
            historique.annuler();
            System.out.println("Apres annulation : " + dessin.getFigures().size() + " elements");
        });

        System.out.println("--- Serialisation ---");
        essayer(() -> {
            try {
                dessin.serialiser("dessin.bin");
                int n = Dessin.charger("dessin.bin").getFigures().size();
                System.out.println("Dessin relu : " + n + " elements");
            } catch (IOException | ClassNotFoundException e) {
                throw new IllegalStateException(e);
            }
        });
    }

    private static void essayer(Runnable action) {
        try {
            action.run();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}