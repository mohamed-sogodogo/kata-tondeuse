package com.tondeuse.application.port;

import com.tondeuse.domain.model.Scenario;

/**
 * Port de sortie : fournit le scénario à simuler, quelle que soit son origine.
 */
public interface ScenarioSource {

    /**
     * @throws IllegalArgumentException si le contenu du scénario est invalide
     */
    Scenario load();
}
