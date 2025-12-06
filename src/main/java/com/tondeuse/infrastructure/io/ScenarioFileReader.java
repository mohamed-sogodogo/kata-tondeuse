package com.tondeuse.infrastructure.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Lit un fichier de scénario en liste de lignes.
 */
public class ScenarioFileReader {

    public List<String> readAllLines(Path path) throws IOException {
        return Files.readAllLines(path);
    }
}
