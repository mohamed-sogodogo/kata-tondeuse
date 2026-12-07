package com.tondeuse.infrastructure.io;

import com.tondeuse.domain.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de parsing du fichier de scénario vers les objets métier.
 */
class ScenarioParserTest {

    @Test
    void parseValidScenarioLinesFromSpecification() {
        List<String> lines = List.of(
                "5 5",
                "1 2 N",
                "GAGAGAGAA",
                "3 3 E",
                "AADAADADDA"
        );

        ScenarioParser parser = new ScenarioParser();

        Scenario scenario = parser.parse(lines);

        Lawn lawn = scenario.lawn();
        assertEquals(5, lawn.maxX());
        assertEquals(5, lawn.maxY());

        List<MowerProgram> programs = scenario.programs();
        assertEquals(2, programs.size());

        MowerProgram first = programs.get(0);
        assertEquals(new Position(1, 2), first.initialMower().position());
        assertEquals(Orientation.N, first.initialMower().orientation());
        assertEquals(9, first.commands().size());

        MowerProgram second = programs.get(1);
        assertEquals(new Position(3, 3), second.initialMower().position());
        assertEquals(Orientation.E, second.initialMower().orientation());
        assertEquals(10, second.commands().size());
    }

    @Test
    void parseThrowsOnEmptyInput() {
        ScenarioParser parser = new ScenarioParser();

        assertThrows(IllegalArgumentException.class, () -> parser.parse(List.of()));
    }

    @Test
    void parseThrowsOnOddNumberOfLinesForMowers() {
        List<String> invalidLines = List.of(
                "5 5",
                "1 2 N" // il manque la ligne des commandes
        );

        ScenarioParser parser = new ScenarioParser();

        assertThrows(IllegalArgumentException.class, () -> parser.parse(invalidLines));
    }

    @Test
    void parseIgnoresTrailingBlankLines() {
        List<String> lines = List.of("5 5", "1 2 N", "GA", "", "  ");

        Scenario scenario = new ScenarioParser().parse(lines);

        assertEquals(1, scenario.programs().size());
    }

    @ParameterizedTest
    @CsvSource({
            "5,     1 2 N, GA,  Lawn line must be",
            "5 x,   1 2 N, GA,  Lawn coordinates must be integers",
            "5 5,   1 2,   GA,  Mower position line must be",
            "5 5,   1 y N, GA,  Mower coordinates must be integers",
            "5 5,   1 2 Z, GA,  Invalid mower orientation: Z",
            "5 5,   1 2 N, GXA, Invalid command: X"
    })
    void parseRejectsInvalidLines(String lawn, String position, String commands, String expectedMessage) {
        List<String> lines = List.of(lawn, position, commands);

        var error = assertThrows(IllegalArgumentException.class, () -> new ScenarioParser().parse(lines));

        assertTrue(error.getMessage().startsWith(expectedMessage), error.getMessage());
    }
}
