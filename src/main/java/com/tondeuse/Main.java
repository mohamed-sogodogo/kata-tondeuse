package com.tondeuse;

import com.tondeuse.application.RunScenario;
import com.tondeuse.domain.service.MowerSimulator;
import com.tondeuse.infrastructure.io.FileScenarioSource;
import com.tondeuse.infrastructure.io.PrintStreamResultOutput;
import com.tondeuse.infrastructure.io.ScenarioFormatter;
import com.tondeuse.infrastructure.io.ScenarioParser;

import java.io.PrintStream;
import java.io.UncheckedIOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

/**
 * Point d'entrée : assemble le cas d'usage et ses adaptateurs, puis l'exécute.
 * Usage:
 *   java -jar kata-tondeuse.jar <input_file>
 */
public class Main {

    public static void main(String[] args) {
        int exitCode = run(args, System.out, System.err);
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }

    /**
     * Exécute le programme et renvoie son code de sortie.
     */
    static int run(String[] args, PrintStream out, PrintStream err) {
        if (args.length != 1) {
            err.println("Usage: java -jar kata-tondeuse.jar <input_file>");
            return 1;
        }

        Path inputPath;
        try {
            inputPath = Path.of(args[0]);
        } catch (InvalidPathException e) {
            err.println("Invalid file path: " + e.getMessage());
            return 2;
        }

        var runScenario = new RunScenario(
                new FileScenarioSource(inputPath, new ScenarioParser()),
                new MowerSimulator(),
                new PrintStreamResultOutput(out, new ScenarioFormatter())
        );

        try {
            runScenario.run();
            return 0;
        } catch (UncheckedIOException e) {
            err.println("I/O error while reading file: " + e.getCause().getMessage());
            return 2;
        } catch (IllegalArgumentException e) {
            // Erreur fonctionnelle liée au contenu du fichier (format incorrect, commandes invalides, etc.)
            err.println("Invalid scenario: " + e.getMessage());
            return 3;
        }
    }
}
