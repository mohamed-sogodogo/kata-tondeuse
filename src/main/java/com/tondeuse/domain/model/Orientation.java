package com.tondeuse.domain.model;

/**
 * Orientation cardinale de la tondeuse.
 * N : Nord, E : Est, S : Sud, W : Ouest.
 *
 * Règles :
 * - G = tourner à gauche (90°)
 * - D = tourner à droite (90°)
 */
public enum Orientation {
    N, E, S, W;

    public Orientation turnLeft() {
        return switch (this) {
            case N -> W;
            case W -> S;
            case S -> E;
            case E -> N;
        };
    }

    public Orientation turnRight() {
        return switch (this) {
            case N -> E;
            case E -> S;
            case S -> W;
            case W -> N;
        };
    }
}