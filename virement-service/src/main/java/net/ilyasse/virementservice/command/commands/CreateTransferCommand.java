package net.ilyasse.virementservice.command.commands;

import java.math.BigDecimal;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateTransferCommand(
        @TargetAggregateIdentifier
        String id,
        String compteSource,
        String compteDestination,
        BigDecimal montant
) {}
