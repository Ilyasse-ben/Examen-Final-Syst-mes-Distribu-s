package net.ilyasse.beneficiaryservice.query.handlers;

import net.ilyasse.beneficiaryservice.command.events.BeneficiaryCreatedEvent;
import net.ilyasse.beneficiaryservice.query.entities.BeneficiaryEntity;
import net.ilyasse.beneficiaryservice.query.repository.BeneficiaryEntityRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class BeneficiaryProjection {

    private final BeneficiaryEntityRepository repository;

    public BeneficiaryProjection(BeneficiaryEntityRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {

        BeneficiaryEntity beneficiary = new BeneficiaryEntity(
                event.id(),
                event.nom(),
                event.prenom(),
                event.rib(),
                event.typePersonne()
        );

        repository.save(beneficiary);
    }
}
