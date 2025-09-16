package fr.solent.kata.domain;

// Modélise une tondeuse. L'état (Position) est mutable, la Grid est partagée/readonly.
public final class Mower {
    private Position pos;
    private final Grid grid;

    public Mower(Position start, Grid grid) { this.pos = start; this.grid = grid; }

    public Position position() { return pos; }

    // Applique une commande unitaire.
    public void execute(Command c) {
        switch (c) {
            // G/D changent l'orientation uniquement (immutabilité via Position.with()).
            case G -> pos = pos.with(pos.dir().turnLeft());
            case D -> pos = pos.with(pos.dir().turnRight());
            // A tente d'avancer d'une case.
            case A -> moveForward();
        }
    }

    // Avance d'une case selon l'orientation courante, si on reste dans la grille.
    private void moveForward() {
        int x = pos.x(), y = pos.y();
        // Calcule la position candidate.
        switch (pos.dir()) {
            case N -> y += 1; case E -> x += 1; case S -> y -= 1; case W -> x -= 1;
        }
        // N’avance que si la nouvelle case est valide.
        if (grid.contains(x, y)) pos = pos.with(x, y);
    }
}
