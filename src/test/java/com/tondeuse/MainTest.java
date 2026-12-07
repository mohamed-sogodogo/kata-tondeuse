package com.tondeuse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests de bout en bout : du fichier d'entrée au texte affiché et au code de sortie.
 */
class MainTest {

    private static final String VALID_SCENARIO = """
            5 5
            1 2 N
            GAGAGAGAA
            3 3 E
            AADAADADDA
            """;

    @TempDir
    Path directory;

    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private final ByteArrayOutputStream err = new ByteArrayOutputStream();

    @Test
    void printsFinalPositions() throws IOException {
        assertEquals(0, run(fileContaining(VALID_SCENARIO)));
        assertEquals("1 3 N 5 1 E", out.toString().strip());
    }

    @Test
    void acceptsFileStartingWithByteOrderMark() throws IOException {
        assertEquals(0, run(fileContaining("\uFEFF" + VALID_SCENARIO)));
        assertEquals("1 3 N 5 1 E", out.toString().strip());
    }

    @Test
    void returnsOneWithoutArgument() {
        assertEquals(1, run());
        assertTrue(err.toString().startsWith("Usage:"));
    }

    @Test
    void returnsTwoWhenFileIsMissing() {
        assertEquals(2, run(directory.resolve("missing.txt").toString()));
        assertTrue(err.toString().startsWith("I/O error"));
    }

    @Test
    void returnsTwoWhenPathIsIllegal() {
        // Le caractère nul est interdit dans un chemin sur tous les systèmes.
        assertEquals(2, run("input\0.txt"));
        assertTrue(err.toString().startsWith("Invalid file path"));
    }

    @Test
    void returnsThreeAndPrintsNoResultWhenScenarioIsInvalid() throws IOException {
        assertEquals(3, run(fileContaining("""
                5 5
                1 2 N
                A
                9 9 N
                A
                """)));
        assertEquals("", out.toString());
        assertTrue(err.toString().startsWith("Invalid scenario"));
    }

    private String fileContaining(String content) throws IOException {
        return Files.writeString(directory.resolve("input.txt"), content).toString();
    }

    private int run(String... args) {
        return Main.run(args, new PrintStream(out, true), new PrintStream(err, true));
    }
}
