package com.tondeuse.infrastructure.io;

import com.tondeuse.application.port.ScenarioSource;
import com.tondeuse.domain.model.Scenario;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Charge un scénario depuis un fichier texte.
 */
public class FileScenarioSource implements ScenarioSource {

    /** Marqueur invisible que certains éditeurs Windows ajoutent au début d'un fichier UTF-8. */
    private static final String BYTE_ORDER_MARK = "﻿";

    private final Path path;
    private final ScenarioParser parser;

    public FileScenarioSource(Path path, ScenarioParser parser) {
        this.path = path;
        this.parser = parser;
    }

    /**
     * @throws UncheckedIOException en cas de problème de lecture du fichier
     */
    @Override
    public Scenario load() {
        try {
            String content = Files.readString(path);
            if (content.startsWith(BYTE_ORDER_MARK)) {
                content = content.substring(BYTE_ORDER_MARK.length());
            }
            return parser.parse(content.lines().toList());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
