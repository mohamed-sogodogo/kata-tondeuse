package com.tondeuse.domain.model;

import java.util.List;

/**
 * Programme d'une tondeuse :
 * - un état initial (position + orientation)
 * - une liste de commandes à exécuter séquentiellement.
 */
public record MowerProgram(Mower initialMower, List<Command> commands) {

    public MowerProgram {
        // On copie la liste pour éviter toute modification externe.
        commands = List.copyOf(commands);
    }
}
