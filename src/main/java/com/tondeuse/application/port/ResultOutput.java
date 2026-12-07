package com.tondeuse.application.port;

import com.tondeuse.domain.model.Mower;

import java.util.List;

/**
 * Port de sortie : restitue l'état final des tondeuses, quel que soit le support.
 */
public interface ResultOutput {

    void publish(List<Mower> finalMowers);
}
