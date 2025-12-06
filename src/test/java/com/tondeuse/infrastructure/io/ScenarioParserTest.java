package com.tondeuse.infrastructure.io;

import com.tondeuse.domain.model.*;
import com.tondeuse.infrastructure.io.ScenarioParser.Scenario;
import org.junit.jupiter.api.Test;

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
        assertEquals(new Position(1, 2), first.getInitialMower().getPosition());
        assertEquals(Orientation.N, first.getInitialMower().getOrientation());
        assertEquals(9, first.getCommands().size());

        MowerProgram second = programs.get(1);
        assertEquals(new Position(3, 3), second.getInitialMower().getPosition());
        assertEquals(Orientation.E, second.getInitialMower().getOrientation());
        assertEquals(10, second.getCommands().size());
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
}
