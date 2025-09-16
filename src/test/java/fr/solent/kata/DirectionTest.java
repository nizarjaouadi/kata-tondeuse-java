package fr.solent.kata;

import fr.solent.kata.domain.Direction;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DirectionTest {
    @Test void leftAndRightCycle() {
        // Vérifie les rotations élémentaires et le cycle complet sur 4 tours à gauche.
        assertEquals(Direction.W, Direction.N.turnLeft());
        assertEquals(Direction.E, Direction.N.turnRight());
        assertEquals(Direction.N, Direction.N.turnLeft().turnLeft().turnLeft().turnLeft());
    }
}
