package com.tondeuse.application;

import com.tondeuse.application.port.ResultOutput;
import com.tondeuse.application.port.ScenarioSource;
import com.tondeuse.domain.model.Scenario;
import com.tondeuse.domain.service.MowerSimulator;

/**
 * Cas d'usage : charger un scénario, le simuler et restituer le résultat.
 */
public class RunScenario {

    private final ScenarioSource source;
    private final MowerSimulator simulator;
    private final ResultOutput output;

    public RunScenario(ScenarioSource source, MowerSimulator simulator, ResultOutput output) {
        this.source = source;
        this.simulator = simulator;
        this.output = output;
    }

    /**
     * @throws IllegalArgumentException si le scénario est invalide
     */
    public void run() {
        Scenario scenario = source.load();
        output.publish(simulator.run(scenario.lawn(), scenario.programs()));
    }
}
