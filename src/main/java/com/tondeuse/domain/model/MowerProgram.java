package com.tondeuse.domain.model;

import java.util.List;

/**
 * Programme d'une tondeuse :
 * - un état initial (position + orientation)
 * - une liste de commandes à exécuter séquentiellement.
 */
public class MowerProgram {

    private final Mower initialMower;
    private final List<Command> commands;

    public MowerProgram(Mower initialMower, List<Command> commands) {
        // On copie la liste pour éviter toute modification externe.
        this.initialMower = initialMower;
        this.commands = List.copyOf(commands);
    }

    public Mower getInitialMower() {
        return initialMower;
    }

    public List<Command> getCommands() {
        return commands;
    }
}
