package net.ilyasse.beneficiaryservice.command.events;

import net.ilyasse.beneficiaryservice.enums.TypePersonne;

public record BeneficiaryCreatedEvent(
        String id,
        String nom,
        String prenom,
        String rib,
        TypePersonne typePersonne
) {}
