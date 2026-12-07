package com.tondeuse.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

/**
 * Vérifie la règle de dépendance : infrastructure -> application -> domain.
 */
class ArchitectureTest {

    private static final JavaClasses CLASSES = new ClassFileImporter()
            .withImportOption(new ImportOption.DoNotIncludeTests())
            .importPackages("com.tondeuse");

    @Test
    void domainDependsOnlyOnItselfAndJava() {
        classes().that().resideInAPackage("com.tondeuse.domain..")
                .should().onlyDependOnClassesThat()
                .resideInAnyPackage("com.tondeuse.domain..", "java.lang..", "java.util..")
                .check(CLASSES);
    }

    @Test
    void applicationDependsOnlyOnItselfDomainAndJava() {
        classes().that().resideInAPackage("com.tondeuse.application..")
                .should().onlyDependOnClassesThat()
                .resideInAnyPackage("com.tondeuse.application..", "com.tondeuse.domain..", "java.lang..", "java.util..")
                .check(CLASSES);
    }
}
