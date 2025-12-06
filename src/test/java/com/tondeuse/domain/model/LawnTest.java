package com.tondeuse.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de la gestion des bornes de la pelouse.
 */
class LawnTest {

    @Test
    void originIsInsideLawn() {
        Lawn lawn = new Lawn(5, 5);

        assertTrue(lawn.isInside(new Position(0, 0)));
    }

    @Test
    void upperRightCornerIsInsideLawn() {
        Lawn lawn = new Lawn(5, 5);

        assertTrue(lawn.isInside(new Position(5, 5)));
    }

    @Test
    void negativeCoordinatesAreOutsideLawn() {
        Lawn lawn = new Lawn(5, 5);

        assertFalse(lawn.isInside(new Position(-1, 0)));
        assertFalse(lawn.isInside(new Position(0, -1)));
    }

    @Test
    void coordinatesAboveMaxAreOutsideLawn() {
        Lawn lawn = new Lawn(5, 5);

        assertFalse(lawn.isInside(new Position(6, 0)));
        assertFalse(lawn.isInside(new Position(0, 6)));
    }

    @Test
    void lawnCannotHaveNegativeDimensions() {
        assertThrows(IllegalArgumentException.class, () -> new Lawn(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> new Lawn(5, -1));
    }
}
