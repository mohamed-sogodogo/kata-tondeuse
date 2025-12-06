package com.tondeuse.infrastructure.io;

import com.tondeuse.domain.model.Command;
import com.tondeuse.domain.model.Lawn;
import com.tondeuse.domain.model.Mower;
import com.tondeuse.domain.model.MowerProgram;
import com.tondeuse.domain.model.Orientation;
import com.tondeuse.domain.model.Position;

import java.util.ArrayList;
import java.util.List;

/**
 * Transforme les lignes du fichier d'entrée en objets métier :
 * - une pelouse
 * - une liste de programmes de tondeuses.
 * Format attendu :
 *  Ligne 1 : "maxX maxY"
 *  Puis, pour chaque tondeuse :
 *    Ligne position : "x y O"
 *    Ligne commandes: "GAGAGAGAA"
 */
public class ScenarioParser {

    public Scenario parse(List<String> lines) {
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("Input must contain at least one line.");
        }

        Lawn lawn = parseLawn(lines.get(0));

        int remaining = lines.size() - 1;
        if (remaining % 2 != 0) {
            throw new IllegalArgumentException("Each mower must have two lines (position + commands).");
        }

        List<MowerProgram> programs = new ArrayList<>();

        for (int i = 1; i < lines.size(); i += 2) {
            String positionLine = lines.get(i);
            String commandsLine = lines.get(i + 1);

            Mower initialMower = parseMowerInitialState(positionLine);
            List<Command> commands = parseCommands(commandsLine);

            programs.add(new MowerProgram(initialMower, commands));
        }

        return new Scenario(lawn, programs);
    }

    // --- Parsing pelouse ---

    private Lawn parseLawn(String line) {
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Lawn line cannot be empty.");
        }

        String[] parts = trimmed.split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Lawn line must be: 'maxX maxY'.");
        }

        try {
            int maxX = Integer.parseInt(parts[0]);
            int maxY = Integer.parseInt(parts[1]);
            return new Lawn(maxX, maxY);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Lawn coordinates must be integers.");
        }
    }

    // --- Parsing tondeuse ---

    private Mower parseMowerInitialState(String line) {
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Mower position line cannot be empty.");
        }

        String[] parts = trimmed.split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Mower position line must be: 'x y O'.");
        }

        try {
            int x = Integer.parseInt(parts[0]);
            int y = Integer.parseInt(parts[1]);
            Orientation orientation = Orientation.valueOf(parts[2]);

            return new Mower(new Position(x, y), orientation);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Mower coordinates must be integers.");
        } catch (IllegalArgumentException e) {
            // Orientation invalide
            throw new IllegalArgumentException("Invalid mower orientation: " + parts[2]);
        }
    }

    private List<Command> parseCommands(String line) {
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Commands line cannot be empty.");
        }

        List<Command> commands = new ArrayList<>();

        for (char c : trimmed.toCharArray()) {
            if (Character.isWhitespace(c)) {
                continue;
            }
            try {
                commands.add(Command.valueOf(String.valueOf(c)));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid command: " + c);
            }
        }

        return commands;
    }

    // --- Résultat du parsing ---

    public static class Scenario {
        private final Lawn lawn;
        private final List<MowerProgram> programs;

        public Scenario(Lawn lawn, List<MowerProgram> programs) {
            this.lawn = lawn;
            this.programs = List.copyOf(programs);
        }

        public Lawn lawn() {
            return lawn;
        }

        public List<MowerProgram> programs() {
            return programs;
        }
    }
}