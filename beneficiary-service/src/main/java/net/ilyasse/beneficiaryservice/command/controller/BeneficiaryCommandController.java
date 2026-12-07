package net.ilyasse.beneficiaryservice.command.controller;

import net.ilyasse.beneficiaryservice.command.command.CreateBeneficiaryCommand;
import net.ilyasse.beneficiaryservice.enums.TypePersonne;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;

    public BeneficiaryCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public String createBeneficiary(
            @RequestParam String nom,
            @RequestParam String prenom,
            @RequestParam String rib,
            @RequestParam TypePersonne typePersonne) {

        String id = UUID.randomUUID().toString();

        CreateBeneficiaryCommand command =
                new CreateBeneficiaryCommand(
                        id, nom, prenom, rib, typePersonne
                );

        commandGateway.sendAndWait(command);

        return "Bénéficiaire créé avec succès. ID : " + id;
    }
}
