package com.tondeuse.domain.service;

import com.tondeuse.domain.model.Command;
import com.tondeuse.domain.model.Lawn;
import com.tondeuse.domain.model.Mower;
import com.tondeuse.domain.model.MowerProgram;

import java.util.ArrayList;
import java.util.List;

/**
 * Service métier qui exécute les programmes des tondeuses sur une pelouse.
 *
 * Règles :
 * - On exécute toutes les commandes d'une tondeuse avant de passer à la suivante.
 * - Chaque MowerProgram contient un état initial + une liste de commandes.
 */
public class MowerSimulator {

    /**
     * Exécute séquentiellement les programmes sur la pelouse donnée.
     *
     * @param lawn     pelouse (bornes de déplacement)
     * @param programs liste des programmes de tondeuses
     * @return liste des tondeuses dans leur état final (dans le même ordre que les programmes)
     */
    public List<Mower> run(Lawn lawn, List<MowerProgram> programs) {
        List<Mower> result = new ArrayList<>();

        for (MowerProgram program : programs) {
            // On part d'une nouvelle tondeuse avec la même position et orientation
            Mower initial = program.getInitialMower();
            Mower mower = new Mower(initial.getPosition(), initial.getOrientation());

            for (Command command : program.getCommands()) {
                mower.execute(command, lawn);
            }

            result.add(mower);
        }

        return result;
    }
}
