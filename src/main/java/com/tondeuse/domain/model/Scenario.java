package com.tondeuse.domain.model;

import java.util.List;

/**
 * Scénario à simuler : une pelouse et les programmes des tondeuses, dans l'ordre d'exécution.
 */
public record Scenario(Lawn lawn, List<MowerProgram> programs) {

    public Scenario {
        programs = List.copyOf(programs);
    }
}
