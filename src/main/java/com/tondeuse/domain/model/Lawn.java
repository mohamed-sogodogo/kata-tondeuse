package com.tondeuse.domain.model;

/**
 * Pelouse rectangulaire bornée de (0,0) à (maxX, maxY) inclus.
 */
public class Lawn {

    private final int maxX;
    private final int maxY;

    public Lawn(int maxX, int maxY) {
        if (maxX < 0 || maxY < 0) {
            throw new IllegalArgumentException("Lawn dimensions must be non-negative");
        }
        this.maxX = maxX;
        this.maxY = maxY;
    }

    /**
     * Indique si une position est à l'intérieur de la pelouse (bornes incluses).
     */
    public boolean isInside(Position position) {
        int x = position.x();
        int y = position.y();
        return x >= 0 && x <= maxX && y >= 0 && y <= maxY;
    }

    public int maxX() {
        return maxX;
    }

    public int maxY() {
        return maxY;
    }
}