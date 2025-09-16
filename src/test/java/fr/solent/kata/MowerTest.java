package fr.solent.kata;

import fr.solent.kata.domain.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MowerTest {
    @Test void avanceEtBordsRespectes() {
        // Grille 1x1 : permet de tester les bornes hautes/droites.
        Grid g = new Grid(1, 1);
        Mower m = new Mower(new Position(0, 0, Direction.N), g);

        // Avance 2 fois vers le Nord : bloqué en (0,1).
        m.execute(Command.A);
        m.execute(Command.A);
        assertEquals("0 1 N", m.position().toString());

        // Tourne à droite (Est), avance 2 fois : bloque en (1,1).
        m.execute(Command.D);
        m.execute(Command.A);
        m.execute(Command.A);
        assertEquals("1 1 E", m.position().toString());
    }
}
