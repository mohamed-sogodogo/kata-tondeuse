package com.tondeuse.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests unitaires de déplacement et rotation de la tondeuse.
 */
class MowerTest {

    @Test
    void advanceNorthIncreasesYWhenInsideLawn() {
        Lawn lawn = new Lawn(5, 5);
        Mower mower = new Mower(new Position(1, 1), Orientation.N);

        Mower result = mower.execute(Command.A, lawn);

        assertEquals(new Position(1, 2), result.position());
        assertEquals(Orientation.N, result.orientation());
    }

    @Test
    void advanceEastIncreasesXWhenInsideLawn() {
        Lawn lawn = new Lawn(5, 5);
        Mower mower = new Mower(new Position(1, 1), Orientation.E);

        Mower result = mower.execute(Command.A, lawn);

        assertEquals(new Position(2, 1), result.position());
        assertEquals(Orientation.E, result.orientation());
    }

    @Test
    void advanceDoesNotMoveOutsideLawn() {
        Lawn lawn = new Lawn(5, 5);
        Mower mower = new Mower(new Position(0, 0), Orientation.S);

        Mower result = mower.execute(Command.A, lawn);

        assertEquals(new Position(0, 0), result.position());
        // Orientation inchangée
        assertEquals(Orientation.S, result.orientation());
    }

    @Test
    void turnLeftChangesOrientationButNotPosition() {
        Lawn lawn = new Lawn(5, 5);
        Position initialPosition = new Position(2, 3);
        Mower mower = new Mower(initialPosition, Orientation.N);

        Mower result = mower.execute(Command.G, lawn);

        assertEquals(initialPosition, result.position());
        assertEquals(Orientation.W, result.orientation());
    }

    @Test
    void turnRightChangesOrientationButNotPosition() {
        Lawn lawn = new Lawn(5, 5);
        Position initialPosition = new Position(2, 3);
        Mower mower = new Mower(initialPosition, Orientation.N);

        Mower result = mower.execute(Command.D, lawn);

        assertEquals(initialPosition, result.position());
        assertEquals(Orientation.E, result.orientation());
    }
}
