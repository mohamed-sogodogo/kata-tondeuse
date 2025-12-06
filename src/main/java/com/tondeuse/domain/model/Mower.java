package com.tondeuse.domain.model;

/**
 * Représente une tondeuse positionnée sur une pelouse.
 *
 * Elle possède :
 * - une position (x, y)
 * - une orientation (N, E, S, W)
 *
 * Elle peut :
 * - tourner à gauche (G)
 * - tourner à droite (D)
 * - avancer (A) d'une case dans la direction actuelle,
 *   sans jamais sortir de la pelouse.
 */
public class Mower {

    private Position position;
    private Orientation orientation;

    public Mower(Position position, Orientation orientation) {
        this.position = position;
        this.orientation = orientation;
    }

    public Position getPosition() {
        return position;
    }

    public Orientation getOrientation() {
        return orientation;
    }

    /**
     * Exécute une commande dans le contexte d'une pelouse.
     */
    public void execute(Command command, Lawn lawn) {
        switch (command) {
            case G -> turnLeft();
            case D -> turnRight();
            case A -> advanceIfPossible(lawn);
        }
    }

    private void turnLeft() {
        this.orientation = orientation.turnLeft();
    }

    private void turnRight() {
        this.orientation = orientation.turnRight();
    }

    /**
     * Calcule la prochaine position selon l'orientation actuelle,
     * et met à jour la position uniquement si elle reste dans la pelouse.
     */
    private void advanceIfPossible(Lawn lawn) {
        Position candidate = nextPosition();
        if (lawn.isInside(candidate)) {
            this.position = candidate;
        }
    }

    /**
     * Ne modifie pas l'état, renvoie la position théorique après un "A".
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