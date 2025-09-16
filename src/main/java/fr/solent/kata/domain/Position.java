package fr.solent.kata.domain;

import java.util.Objects;

// Représente une position + orientation. Classe immuable (champs finals).
public final class Position {
    private final int x; private final int y; private final Direction dir;

    public Position(int x, int y, Direction dir) {
        this.x = x;
        this.y = y;
        // Sécurise contre un dir null.
        this.dir = Objects.requireNonNull(dir);
    }

    // Getters compacts (Java style "records-like").
    public int x() { return x; }
    public int y() { return y; }
    public Direction dir() { return dir; }

    // Méthodes "with" pour produire une nouvelle Position (immutabilité).
    public Position with(int newX, int newY) { return new Position(newX, newY, dir); }
    public Position with(Direction newDir) { return new Position(x, y, newDir); }

    // Format demandé par l'énoncé : "x y D".
    @Override public String toString() { return x + " " + y + " " + dir; }
}
