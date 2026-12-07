package net.ilyasse.virementservice.query.controller;

import net.ilyasse.virementservice.query.entites.TransferEntity;
import net.ilyasse.virementservice.query.repository.TransferRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transfers")
public class TransferQueryController {

    private final TransferRepository repository;

    public TransferQueryController(TransferRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<TransferEntity> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public TransferEntity getById(@PathVariable String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Virement introuvable"));
    }
}
