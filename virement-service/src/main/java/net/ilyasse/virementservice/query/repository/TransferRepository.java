package net.ilyasse.virementservice.query.repository;

import net.ilyasse.virementservice.query.entites.TransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<TransferEntity,String> {
}
