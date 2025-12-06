package com.tondeuse.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests de comportement de l'orientation (rotations gauche / droite).
 */
class OrientationTest {

    @Test
    void turnLeftFromNorthGivesWest() {
        assertEquals(Orientation.W, Orientation.N.turnLeft());
    }

    @Test
    void turnRightFromNorthGivesEast() {
        assertEquals(Orientation.E, Orientation.N.turnRight());
    }

    @Test
    void fourLeftTurnsBringBackToInitialOrientation() {
        Orientation result = Orientation.N
                .turnLeft()
                .turnLeft()
                .turnLeft()
                .turnLeft();

        assertEquals(Orientation.N, result);
    }
}
