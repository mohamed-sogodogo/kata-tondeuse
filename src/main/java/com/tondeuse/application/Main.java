package com.tondeuse.application;

import com.tondeuse.domain.service.MowerSimulator;
import com.tondeuse.infrastructure.io.ScenarioFileReader;
import com.tondeuse.infrastructure.io.ScenarioFormatter;
import com.tondeuse.infrastructure.io.ScenarioParser;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Point d'entrée de l'application.
 * Usage:
 *   java -jar kata-tondeuse.jar <input_file>
 */
public class Main {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java -jar kata-tondeuse.jar <input_file>");
            System.exit(1);
        }

        Path inputPath = Path.of(args[0]);

        var runner = new TondeuseCliRunner(
                new ScenarioFileReader(),
                new ScenarioParser(),
                new MowerSimulator(),
                new ScenarioFormatter()
        );

        try {
            runner.run(inputPath);
        } catch (IOException e) {
            System.err.println("I/O error while reading file: " + e.getMessage());
            System.exit(2);
        } catch (IllegalArgumentException e) {
            // Erreur fonctionnelle liée au contenu du fichier (format incorrect, commandes invalides, etc.)
            System.err.println("Invalid scenario: " + e.getMessage());
            System.exit(3);
        }
    }
}
