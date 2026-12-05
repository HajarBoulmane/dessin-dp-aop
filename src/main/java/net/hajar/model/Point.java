package net.hajar.model;

import java.io.Serializable;

public class Point implements Serializable {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() { return "(" + x + ", " + y + ")"; }
}