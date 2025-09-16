package fr.solent.kata.domain;

// Enum simple pour représenter l'orientation cardinale.
public enum Direction {
    N, E, S, W;

    // Tourne à gauche (90°) à partir de la direction courante.
    public Direction turnLeft() {
        // switch expression (Java 14+) : lisible et exhaustif.
        return switch (this) {
            case N -> W; case W -> S; case S -> E; case E -> N;
        };
    }

    // Tourne à droite (90°).
    public Direction turnRight() {
        return switch (this) {
            case N -> E; case E -> S; case S -> W; case W -> N;
        };
    }
}
