package fr.solent.kata;

import fr.solent.kata.domain.*;
import fr.solent.kata.io.InputParser;
import org.junit.jupiter.api.Test;
import java.nio.file.Path;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class IntegrationTest {
    @Test void sampleFromStatement() throws Exception {
        // Test bout-en-bout avec le fichier fourni dans l'énoncé.
        var scenario = new InputParser().parse(Path.of("input.txt"));
        List<String> outs = new ArrayList<>();
        for (int i = 0; i < scenario.starts().size(); i++) {
            Mower mower = new Mower(scenario.starts().get(i), scenario.grid());
            for (Command c : scenario.commands().get(i)) mower.execute(c);
            outs.add(mower.position().toString());
        }
        assertEquals(List.of("1 3 N", "5 1 E"), outs);
    }
}
