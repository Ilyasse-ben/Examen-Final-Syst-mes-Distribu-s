package net.ilyasse.beneficiaryservice.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.ilyasse.beneficiaryservice.enums.TypePersonne;

@Entity
@Table(name = "beneficiaries")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class BeneficiaryEntity {

    @Id
    private String id;

    private String nom;
    private String prenom;
    private String rib;

    @Enumerated(EnumType.STRING)
    private TypePersonne typePersonne;
}
