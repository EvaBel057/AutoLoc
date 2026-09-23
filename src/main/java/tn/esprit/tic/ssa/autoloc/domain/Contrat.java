package tn.esprit.tic.ssa.autoloc.domain;

import jakarta.persistence.*;

import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity

@Table(name = "contrat")

@Getter

@Setter

@NoArgsConstructor

@AllArgsConstructor
public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;
    @Column(nullable = false)
    private Date dateSignature;
    @Column(nullable = false)
    private BigDecimal montantTotal;
    @Column(nullable = false)
    private Boolean valide;
}
