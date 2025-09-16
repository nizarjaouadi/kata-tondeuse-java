package fr.solent.kata.domain;

// Décrit les limites max inclusives de la pelouse.
public final class Grid {
    private final int maxX; private final int maxY;

    public Grid(int maxX, int maxY) {
        // Défense : refuse une taille négative.
        if (maxX < 0 || maxY < 0) throw new IllegalArgumentException("Negative size");
        this.maxX = maxX; this.maxY = maxY;
    }

    // Vérifie si (x,y) est dans la grille [0..maxX] x [0..maxY].
    public boolean contains(int x, int y) { return x >= 0 && y >= 0 && x <= maxX && y <= maxY; }
}
