package com.tondeuse.domain.model;

/**
 * Position d'une tondeuse sur la pelouse.
 * Les coordonnées sont entières et supposées dans un repère (0,0) en bas à gauche.
 */
public record Position(int x, int y) {
}
