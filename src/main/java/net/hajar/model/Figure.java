package net.hajar.model;

import java.io.Serializable;

// Composant du pattern Composite
public abstract class Figure implements Serializable {
    public abstract double surface();
    public abstract double perimetre();
    public abstract String dessiner();
}