package net.ilyasse.virementservice.command.mcp;

import net.ilyasse.virementservice.query.entites.TransferEntity;
import net.ilyasse.virementservice.query.repository.TransferRepository;
import org.springframework.stereotype.Component;

import java.util.List;

//@Service
public class TransferMcpTools {

    private final TransferRepository repository;

    public TransferMcpTools(TransferRepository repository) {
        this.repository = repository;
    }

//    @McpTool(
//            name = "get_transfers",
//            description = "Consulter la liste des virements bancaires"
//    )
    public List<TransferEntity> getTransfers() {
        return null;
    }
}
