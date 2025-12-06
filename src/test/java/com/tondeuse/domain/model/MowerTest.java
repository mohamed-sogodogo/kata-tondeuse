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

        mower.execute(Command.A, lawn);

        assertEquals(new Position(1, 2), mower.getPosition());
        assertEquals(Orientation.N, mower.getOrientation());
    }

    @Test
    void advanceEastIncreasesXWhenInsideLawn() {
        Lawn lawn = new Lawn(5, 5);
        Mower mower = new Mower(new Position(1, 1), Orientation.E);

        mower.execute(Command.A, lawn);

        assertEquals(new Position(2, 1), mower.getPosition());
        assertEquals(Orientation.E, mower.getOrientation());
    }

    @Test
    void advanceDoesNotMoveOutsideLawn() {
        Lawn lawn = new Lawn(5, 5);
        Mower mower = new Mower(new Position(0, 0), Orientation.S);

        mower.execute(Command.A, lawn);

        assertEquals(new Position(0, 0), mower.getPosition());
        // Orientation inchangée
        assertEquals(Orientation.S, mower.getOrientation());
    }

    @Test
    void turnLeftChangesOrientationButNotPosition() {
        Lawn lawn = new Lawn(5, 5);
        Position initialPosition = new Position(2, 3);
        Mower mower = new Mower(initialPosition, Orientation.N);

        mower.execute(Command.G, lawn);

        assertEquals(initialPosition, mower.getPosition());
        assertEquals(Orientation.W, mower.getOrientation());
    }

    @Test
    void turnRightChangesOrientationButNotPosition() {
        Lawn lawn = new Lawn(5, 5);
        Position initialPosition = new Position(2, 3);
        Mower mower = new Mower(initialPosition, Orientation.N);

        mower.execute(Command.D, lawn);

        assertEquals(initialPosition, mower.getPosition());
        assertEquals(Orientation.E, mower.getOrientation());
    }
}