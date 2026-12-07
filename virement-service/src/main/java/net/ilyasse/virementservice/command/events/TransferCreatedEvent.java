package net.ilyasse.virementservice.command.events;

import net.ilyasse.virementservice.enums.TransferStatus;

import java.math.BigDecimal;

public record TransferCreatedEvent(
        String id,
        String compteSource,
        String compteDestination,
        BigDecimal montant,
        TransferStatus etat
) {}
