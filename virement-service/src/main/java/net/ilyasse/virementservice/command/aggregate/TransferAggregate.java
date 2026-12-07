package net.ilyasse.virementservice.command.aggregate;

import net.ilyasse.virementservice.command.commands.CreateTransferCommand;
import net.ilyasse.virementservice.command.commands.UpdateTransferStatusCommand;
import net.ilyasse.virementservice.command.events.TransferCreatedEvent;
import net.ilyasse.virementservice.command.events.TransferStatusUpdatedEvent;
import net.ilyasse.virementservice.enums.TransferStatus;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;

@Aggregate
public class TransferAggregate {

    @AggregateIdentifier
    private String id;

    private String compteSource;
    private String compteDestination;
    private BigDecimal montant;
    private TransferStatus etat;

    protected TransferAggregate() {}

    // Création du virement
    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {

        if (command.montant() == null ||
                command.montant().compareTo(new BigDecimal("100")) <= 0) {
            throw new IllegalArgumentException(
                    "Le montant doit être strictement supérieur à 100 DH"
            );
        }

        if (!verifierSolde(command.compteSource(), command.montant())) {
            throw new IllegalArgumentException(
                    "Solde insuffisant sur le compte source"
            );
        }

        AggregateLifecycle.apply(
                new TransferCreatedEvent(
                        command.id(),
                        command.compteSource(),
                        command.compteDestination(),
                        command.montant(),
                        TransferStatus.EN_ATTENTE
                )
        );
    }

    // Mise à jour de l'état
    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {

        if (this.etat != TransferStatus.EN_ATTENTE) {
            throw new IllegalStateException(
                    "Impossible de modifier un virement qui n'est pas en attente"
            );
        }

        if (command.nouvelEtat() != TransferStatus.EXECUTE &&
                command.nouvelEtat() != TransferStatus.REJETE &&
                command.nouvelEtat() != TransferStatus.ANNULE) {
            throw new IllegalArgumentException(
                    "Transition d'état non autorisée"
            );
        }

        AggregateLifecycle.apply(
                new TransferStatusUpdatedEvent(
                        this.id,
                        command.nouvelEtat()
                )
        );
    }

    // Simulation de la vérification du solde
    private boolean verifierSolde(String compteSource, BigDecimal montant) {

        // Solde fictif pour les tests : 5 000 DH
        BigDecimal soldeSimule = new BigDecimal("5000");

        return compteSource != null
                && !compteSource.isBlank()
                && soldeSimule.compareTo(montant) >= 0;
    }

    // Reconstruction de l'Aggregate après création
    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.id();
        this.compteSource = event.compteSource();
        this.compteDestination = event.compteDestination();
        this.montant = event.montant();
        this.etat = event.etat();
    }

    // Reconstruction après modification de l'état
    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {
        this.etat = event.nouvelEtat();
    }
}
