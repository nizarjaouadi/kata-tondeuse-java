package fr.solent.kata.io;

import fr.solent.kata.domain.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public final class InputParser {
    // "record" pour transporter le scénario complet (grille + départs + suites de commandes).
    public static record Scenario(Grid grid, List<Position> starts, List<List<Command>> commands) {}

    public Scenario parse(Path path) throws IOException {
        // Lit toutes les lignes, trim + filtre les vides pour être tolérant aux blancs.
        List<String> lines = Files.readAllLines(path).stream()
                .map(String::trim).filter(s -> !s.isEmpty()).toList();
        if (lines.isEmpty()) throw new IllegalArgumentException("Empty input");

        // 1ère ligne : dimensions max de la grille.
        String[] gridTokens = lines.get(0).split("\\s+");
        Grid grid = new Grid(Integer.parseInt(gridTokens[0]), Integer.parseInt(gridTokens[1]));

        // Prépare les structures de sortie.
        List<Position> starts = new ArrayList<>();
        List<List<Command>> commands = new ArrayList<>();

        // Ensuite, les lignes vont par paires : (position initiale) / (suite commandes)
        for (int i = 1; i < lines.size(); i += 2) {
            // Position initiale "x y D".
            String[] t = lines.get(i).split("\\s+");
            Position start = new Position(
                    Integer.parseInt(t[0]),
                    Integer.parseInt(t[1]),
                    Direction.valueOf(t[2]) // map "N/E/S/W" -> Direction
            );
            starts.add(start);

            // Ligne commandes : chaîne de caractères -> liste d'Enum Command.
            String instr = lines.get(i + 1);
            List<Command> cmds = instr.chars()
                    .mapToObj(c -> Command.valueOf(String.valueOf((char) c)))
                    .toList();
            commands.add(cmds);
        }
        return new Scenario(grid, starts, commands);
    }
}
