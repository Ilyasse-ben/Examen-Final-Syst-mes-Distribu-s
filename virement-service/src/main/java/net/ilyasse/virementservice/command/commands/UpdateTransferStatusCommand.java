package net.ilyasse.virementservice.command.commands;

import net.ilyasse.virementservice.enums.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateTransferStatusCommand(
        @TargetAggregateIdentifier String id,
        TransferStatus nouvelEtat
) {}
