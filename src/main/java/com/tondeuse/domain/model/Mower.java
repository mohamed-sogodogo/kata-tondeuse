package com.tondeuse.domain.model;

/**
 * Tondeuse positionnée sur une pelouse, avec une position et une orientation.
 * Elle peut tourner (G/D) et avancer (A) dans la limite de la pelouse.
 * Immuable : chaque commande renvoie un nouvel état.
 */
public record Mower(Position position, Orientation orientation) {

    /**
     * Renvoie l'état de la tondeuse après exécution d'une commande sur la pelouse.
     */
    public Mower execute(Command command, Lawn lawn) {
        return switch (command) {
            case G -> new Mower(position, orientation.turnLeft());
            case D -> new Mower(position, orientation.turnRight());
            case A -> advanceIfPossible(lawn);
        };
    }

    /**
     * Avance d'une case, ou reste sur place si la case visée est hors de la pelouse.
     */
    private Mower advanceIfPossible(Lawn lawn) {
        Position candidate = nextPosition();
        return lawn.isInside(candidate) ? new Mower(candidate, orientation) : this;
    }

    /**
     * Position théorique après un "A", sans tenir compte des bornes.
     */
    private Position nextPosition() {
        int x = position.x();
        int y = position.y();

        return switch (orientation) {
            case N -> new Position(x, y + 1);
            case E -> new Position(x + 1, y);
            case S -> new Position(x, y - 1);
            case W -> new Position(x - 1, y);
        };
    }
}
