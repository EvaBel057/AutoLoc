package tn.esprit.tic.ssa.autoloc.domain;

import jakarta.persistence.*;

import lombok.*;

import java.math.BigDecimal;

@Entity

@Table(name = "equipement")

@Getter

@Setter

@NoArgsConstructor

@AllArgsConstructor
public class Equipement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEquipement;
    @Column(nullable = false, length = 50)
    private String libelle;
}
