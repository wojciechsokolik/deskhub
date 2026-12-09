package com.deskhub.architecture;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.CompositeArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

@AnalyzeClasses(
        packages = "com.deskhub",
        importOptions = ImportOption.DoNotIncludeTests.class
)
class ArchitectureTest {

    @ArchTest
    static final ArchRule layers =
            layeredArchitecture()
                    .consideringOnlyDependenciesInLayers()

                    .optionalLayer("Api").definedBy("..api..")
                    .optionalLayer("Application").definedBy("..application..")
                    .optionalLayer("Domain").definedBy("..domain..")
                    .optionalLayer("Infrastructure").definedBy("..infrastructure..")

                    .whereLayer("Api")
                    .mayOnlyBeAccessedByLayers("Application", "Infrastructure")
                    .whereLayer("Application")
                    .mayOnlyBeAccessedByLayers("Infrastructure")
                    .whereLayer("Domain")
                    .mayOnlyBeAccessedByLayers("Application", "Infrastructure")
                    .whereLayer("Infrastructure")
                    .mayNotBeAccessedByAnyLayer()

                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule domainShouldOnlyDependOnAllowedPackages =
            classes()
                    .that().resideInAPackage("..domain..")
                    .should().onlyDependOnClassesThat()
                    .resideInAnyPackage(
                            "java..",
                            "com.deskhub.sharedkernel..",
                            "com.deskhub..domain.."
                    )
                    .because("Domain must remain independent of external frameworks.")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule applicationShouldNotDependOnInfrastructureFrameworks =
            noClasses()
                    .that().resideInAPackage("..application..")
                    .should().dependOnClassesThat()
                    .resideInAnyPackage(
                            "jakarta.persistence..",
                            "org.hibernate..",
                            "org.springframework.data..",
                            "org.springframework.web..",
                            "com.fasterxml.jackson.."
                    )
                    .because("Application must be independent of infrastructure.")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule modulesShouldOnlyAccessOtherModulesThroughApi =
            CompositeArchRule
                    .of(moduleIsolationRule("space"))
                    .and(moduleIsolationRule("membership"))
                    .and(moduleIsolationRule("booking"))
                    .and(moduleIsolationRule("billing"))
                    .and(moduleIsolationRule("notification"));

    private static ArchRule moduleIsolationRule(String module) {
        return noClasses()
                .that().resideOutsideOfPackage("com.deskhub." + module + "..")
                .and().resideInAnyPackage(
                        "com.deskhub.space..",
                        "com.deskhub.membership..",
                        "com.deskhub.booking..",
                        "com.deskhub.billing..",
                        "com.deskhub.notification.."
                )
                .should().dependOnClassesThat()
                .resideInAnyPackage(
                        "com.deskhub." + module + ".domain..",
                        "com.deskhub." + module + ".application..",
                        "com.deskhub." + module + ".infrastructure.."
                )
                .allowEmptyShould(true);
    }
}