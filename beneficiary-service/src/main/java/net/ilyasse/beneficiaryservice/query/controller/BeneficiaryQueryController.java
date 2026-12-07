package net.ilyasse.beneficiaryservice.query.controller;

import net.ilyasse.beneficiaryservice.query.entities.BeneficiaryEntity;
import net.ilyasse.beneficiaryservice.query.repository.BeneficiaryEntityRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryQueryController {

    private final BeneficiaryEntityRepository repository;

    public BeneficiaryQueryController(BeneficiaryEntityRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<BeneficiaryEntity> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public BeneficiaryEntity getById(@PathVariable String id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Bénéficiaire introuvable"));
    }
}
