package com.tondeuse.infrastructure.io;

import com.tondeuse.domain.model.Mower;
import com.tondeuse.domain.model.Orientation;
import com.tondeuse.domain.model.Position;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests de formatage de la sortie.
 * Format attendu par le sujet :
 * "1 3 N 5 1 E"
 */
class ScenarioFormatterTest {

    @Test
    void formatMowersAsSpecifiedOutput() {
        Mower first = new Mower(new Position(1, 3), Orientation.N);
        Mower second = new Mower(new Position(5, 1), Orientation.E);

        ScenarioFormatter formatter = new ScenarioFormatter();

        String output = formatter.format(List.of(first, second));

        String expected = "1 3 N 5 1 E";
        assertEquals(expected, output);
    }
}