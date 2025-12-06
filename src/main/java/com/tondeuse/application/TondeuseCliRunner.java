package com.tondeuse.application;

import com.tondeuse.domain.model.Mower;
import com.tondeuse.domain.service.MowerSimulator;
import com.tondeuse.infrastructure.io.ScenarioFileReader;
import com.tondeuse.infrastructure.io.ScenarioFormatter;
import com.tondeuse.infrastructure.io.ScenarioParser;
import com.tondeuse.infrastructure.io.ScenarioParser.Scenario;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Orchestration de l'exécution du kata en mode ligne de commande.
 */
public class TondeuseCliRunner {

    private final ScenarioFileReader fileReader;
    private final ScenarioParser parser;
    private final MowerSimulator simulator;
    private final ScenarioFormatter formatter;

    public TondeuseCliRunner(ScenarioFileReader fileReader,
                             ScenarioParser parser,
                             MowerSimulator simulator,
                             ScenarioFormatter formatter) {
        this.fileReader = fileReader;
        this.parser = parser;
        this.simulator = simulator;
        this.formatter = formatter;
    }

    /**
     * Exécute le scénario à partir d'un chemin de fichier.
     * @throws IOException en cas de problème de lecture du fichier
     * @throws IllegalArgumentException si le contenu du fichier est invalide
     */
    public void run(Path filePath) throws IOException {
        var lines = fileReader.readAllLines(filePath);
        Scenario scenario = parser.parse(lines);

        List<Mower> finalMowers = simulator.run(scenario.lawn(), scenario.programs());
        String output = formatter.format(finalMowers);

        System.out.println(output);
    }
}