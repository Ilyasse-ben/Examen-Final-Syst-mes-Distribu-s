package net.ilyasse.virementservice.query.controller;

import net.ilyasse.virementservice.command.commands.CreateTransferCommand;
import net.ilyasse.virementservice.command.commands.UpdateTransferStatusCommand;
import net.ilyasse.virementservice.enums.TransferStatus;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/api/transfers")
public class TransferCommandController {

    private final CommandGateway commandGateway;

    public TransferCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public String create(
            @RequestParam String compteSource,
            @RequestParam String compteDestination,
            @RequestParam BigDecimal montant) {

        String id = UUID.randomUUID().toString();

        CreateTransferCommand command = new CreateTransferCommand(
                id, compteSource, compteDestination, montant
        );

        commandGateway.sendAndWait(command);

        return "Virement créé avec succès. ID : " + id;
    }

    @PutMapping("/{id}/etat")
    public String updateStatus(
            @PathVariable String id,
            @RequestParam TransferStatus nouvelEtat) {

        UpdateTransferStatusCommand command =
                new UpdateTransferStatusCommand(id, nouvelEtat);

        commandGateway.sendAndWait(command);

        return "État du virement mis à jour : " + nouvelEtat;
    }
}
