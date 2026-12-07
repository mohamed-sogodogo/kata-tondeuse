package com.tondeuse.infrastructure.io;

import com.tondeuse.application.port.ResultOutput;
import com.tondeuse.domain.model.Mower;

import java.io.PrintStream;
import java.util.List;

/**
 * Écrit le résultat dans un flux texte (la console, par exemple).
 */
public class PrintStreamResultOutput implements ResultOutput {

    private final PrintStream stream;
    private final ScenarioFormatter formatter;

    public PrintStreamResultOutput(PrintStream stream, ScenarioFormatter formatter) {
        this.stream = stream;
        this.formatter = formatter;
    }

    @Override
    public void publish(List<Mower> finalMowers) {
        stream.println(formatter.format(finalMowers));
    }
}
