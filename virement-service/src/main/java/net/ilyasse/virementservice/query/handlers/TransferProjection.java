package net.ilyasse.virementservice.query.handlers;

import net.ilyasse.virementservice.command.events.TransferCreatedEvent;
import net.ilyasse.virementservice.command.events.TransferStatusUpdatedEvent;
import net.ilyasse.virementservice.query.entites.TransferEntity;
import net.ilyasse.virementservice.query.repository.TransferRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class TransferProjection {

    private final TransferRepository repository;

    public TransferProjection(TransferRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(TransferCreatedEvent event) {
        TransferEntity transfer = new TransferEntity(
                event.id(),
                event.compteSource(),
                event.compteDestination(),
                event.montant(),
                event.etat()
        );

        repository.save(transfer);
    }

    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {
        TransferEntity transfer = repository.findById(event.id())
                .orElseThrow(() -> new RuntimeException("Virement introuvable"));

        transfer.setEtat(event.nouvelEtat());

        repository.save(transfer);
    }
}
