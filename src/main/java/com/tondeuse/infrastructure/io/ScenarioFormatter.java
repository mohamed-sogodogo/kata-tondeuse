package com.tondeuse.infrastructure.io;

import com.tondeuse.domain.model.Mower;
import com.tondeuse.domain.model.Position;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Formate la sortie des tondeuses selon le format du sujet :
 * "1 3 N 5 1 E"
 */
public class ScenarioFormatter {

    public String format(List<Mower> mowers) {
        return mowers.stream()
                .map(this::formatMower)
                .collect(Collectors.joining(" "));
    }

    private String formatMower(Mower mower) {
        Position p = mower.getPosition();
        return p.x() + " " + p.y() + " " + mower.getOrientation();
    }
}
