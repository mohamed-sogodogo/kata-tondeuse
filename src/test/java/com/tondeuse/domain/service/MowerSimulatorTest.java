package com.tondeuse.domain.service;

import com.tondeuse.domain.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test d'acceptation métier basé sur l'exemple du sujet.
 */
class MowerSimulatorTest {

    @Test
    void runsScenarioFromSpecification() {
        Lawn lawn = new Lawn(5, 5);

        // 1ère tondeuse : 1 2 N / GAGAGAGAA
        Mower firstInitial = new Mower(new Position(1, 2), Orientation.N);
        List<Command> firstCommands = List.of(
                Command.G, Command.A, Command.G, Command.A,
                Command.G, Command.A, Command.G, Command.A,
                Command.A
        );
        MowerProgram firstProgram = new MowerProgram(firstInitial, firstCommands);

        // 2ème tondeuse : 3 3 E / AADAADADDA
        Mower secondInitial = new Mower(new Position(3, 3), Orientation.E);
        List<Command> secondCommands = List.of(
                Command.A, Command.A, Command.D, Command.A, Command.A,
                Command.D, Command.A, Command.D, Command.D, Command.A
        );
        MowerProgram secondProgram = new MowerProgram(secondInitial, secondCommands);

        MowerSimulator simulator = new MowerSimulator();

        List<Mower> result = simulator.run(lawn, List.of(firstProgram, secondProgram));

        // Vérification des positions finales (spécification du kata)
        Mower firstFinal = result.get(0);
        assertEquals(new Position(1, 3), firstFinal.position());
        assertEquals(Orientation.N, firstFinal.orientation());

        Mower secondFinal = result.get(1);
        assertEquals(new Position(5, 1), secondFinal.position());
        assertEquals(Orientation.E, secondFinal.orientation());
    }

    @Test
    void rejectsMowerStartingOutsideLawn() {
        Lawn lawn = new Lawn(5, 5);
        Mower outside = new Mower(new Position(9, 9), Orientation.N);
        List<MowerProgram> programs = List.of(new MowerProgram(outside, List.of(Command.A)));

        MowerSimulator simulator = new MowerSimulator();

        assertThrows(IllegalArgumentException.class, () -> simulator.run(lawn, programs));
    }
}
