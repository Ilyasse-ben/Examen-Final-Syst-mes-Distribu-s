package net.ilyasse.beneficiaryservice.command.command;

import net.ilyasse.beneficiaryservice.enums.TypePersonne;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateBeneficiaryCommand(

        @TargetAggregateIdentifier
        String id,

        String nom,
        String prenom,
        String rib,
        TypePersonne typePersonne

) {}
