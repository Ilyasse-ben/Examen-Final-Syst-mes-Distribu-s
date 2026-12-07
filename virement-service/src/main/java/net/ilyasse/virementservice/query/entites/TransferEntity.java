package net.ilyasse.virementservice.query.entites;

import jakarta.persistence.*;
import lombok.*;
import net.ilyasse.virementservice.enums.TransferStatus;

import java.math.BigDecimal;

@Entity
@Table(name = "transfers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TransferEntity {

    @Id
    private String id;

    private String compteSource;
    private String compteDestination;
    private BigDecimal montant;

    @Enumerated(EnumType.STRING)
    private TransferStatus etat;

}
