package com.tondeuse.application;

import com.tondeuse.domain.model.Command;
import com.tondeuse.domain.model.Lawn;
import com.tondeuse.domain.model.Mower;
import com.tondeuse.domain.model.MowerProgram;
import com.tondeuse.domain.model.Orientation;
import com.tondeuse.domain.model.Position;
import com.tondeuse.domain.model.Scenario;
import com.tondeuse.domain.service.MowerSimulator;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Teste le cas d'usage à travers ses ports, sans fichier ni console.
 */
class RunScenarioTest {

    private final List<Mower> published = new ArrayList<>();

    @Test
    void publishesFinalStateOfEachMowerInOrder() {
        runScenario(
                new MowerProgram(new Mower(new Position(1, 2), Orientation.N), List.of(Command.A)),
                new MowerProgram(new Mower(new Position(3, 3), Orientation.E), List.of(Command.D))
        );

        assertEquals(List.of(
                new Mower(new Position(1, 3), Orientation.N),
                new Mower(new Position(3, 3), Orientation.S)
        ), published);
    }

    @Test
    void publishesNothingWhenAMowerStartsOutsideLawn() {
        assertThrows(IllegalArgumentException.class, () -> runScenario(
                new MowerProgram(new Mower(new Position(1, 2), Orientation.N), List.of(Command.A)),
                new MowerProgram(new Mower(new Position(9, 9), Orientation.N), List.of(Command.A))
        ));

        assertEquals(List.of(), published);
    }

    private void runScenario(MowerProgram... programs) {
        Scenario scenario = new Scenario(new Lawn(5, 5), List.of(programs));
        new RunScenario(() -> scenario, new MowerSimulator(), published::addAll).run();
    }
}
