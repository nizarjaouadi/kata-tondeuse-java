package fr.solent.kata;

import fr.solent.kata.domain.*;
import fr.solent.kata.io.InputParser;
import java.nio.file.*;
import java.util.*;

public final class App {
    public static void main(String[] args) throws Exception {
        // Vérifie la présence du chemin de fichier en argument.
        if (args.length == 0) {
            System.err.println("Usage: java -jar kata-tondeuse.jar <input-file>");
            System.exit(1);
        }

        // Parse le fichier d'entrée pour construire le scénario (grille + tondeuses + commandes).
        InputParser parser = new InputParser();
        var scenario = parser.parse(Path.of(args[0]));

        // Pour chaque tondeuse, on exécute séquentiellement ses commandes
        // et on collecte la position finale sous forme "x y D".
        List<String> outputs = new ArrayList<>();
        for (int i = 0; i < scenario.starts().size(); i++) {
            Mower mower = new Mower(scenario.starts().get(i), scenario.grid());
            for (Command c : scenario.commands().get(i)) mower.execute(c);
            outputs.add(mower.position().toString());
        }

        // Affiche les résultats finaux, une ligne par tondeuse.
        outputs.forEach(System.out::println);
    }
}

