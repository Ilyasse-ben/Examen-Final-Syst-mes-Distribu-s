package net.ilyasse.virementservice.command.events;

import net.ilyasse.virementservice.enums.TransferStatus;

public record TransferStatusUpdatedEvent(
        String id,
        TransferStatus nouvelEtat
) {}
