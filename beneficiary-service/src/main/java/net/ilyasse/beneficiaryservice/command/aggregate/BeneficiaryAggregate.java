package net.ilyasse.beneficiaryservice.command.aggregate;

import net.ilyasse.beneficiaryservice.command.command.CreateBeneficiaryCommand;
import net.ilyasse.beneficiaryservice.command.events.BeneficiaryCreatedEvent;
import net.ilyasse.beneficiaryservice.enums.TypePersonne;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;

    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne typePersonne;

    // Constructeur obligatoire pour Axon
    protected BeneficiaryAggregate() {
    }

    // Traitement de la commande de création
    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        // Vérification des informations obligatoires
        if (command.nom() == null || command.nom().isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }

        if (command.prenom() == null || command.prenom().isBlank()) {
            throw new IllegalArgumentException("Le prénom est obligatoire");
        }

        if (command.typePersonne() == null) {
            throw new IllegalArgumentException("Le type de personne est obligatoire");
        }

        // Validation du RIB
        if (!validateRib(command.rib())) {
            throw new IllegalArgumentException("RIB invalide");
        }

        // Publication de l'événement
        AggregateLifecycle.apply(
                new BeneficiaryCreatedEvent(
                        command.id(),
                        command.nom(),
                        command.prenom(),
                        command.rib(),
                        command.typePersonne()
                )
        );
    }

    // Simulation de la validation d'un RIB par un service REST
    private boolean validateRib(String rib) {

        if (rib == null || !rib.matches("\\d{24}")) {
            return false;
        }

        // Simulation de la réponse du service REST
        return rib.startsWith("007");
    }

    // Reconstruction de l'état à partir de l'événement
    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {

        this.id = event.id();
        this.nom = event.nom();
        this.prenom = event.prenom();
        this.rib = event.rib();
        this.typePersonne = event.typePersonne();
    }
}
