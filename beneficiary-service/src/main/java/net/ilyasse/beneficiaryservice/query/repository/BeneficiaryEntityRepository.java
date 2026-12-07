package net.ilyasse.beneficiaryservice.query.repository;

import net.ilyasse.beneficiaryservice.query.entities.BeneficiaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryEntityRepository extends JpaRepository<BeneficiaryEntity,String> {
}
