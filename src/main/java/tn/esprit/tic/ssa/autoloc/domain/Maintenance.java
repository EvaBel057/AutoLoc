package tn.esprit.tic.ssa.autoloc.domain;

import jakarta.persistence.*;

import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity

@Table(name = "maintenance")

@Getter

@Setter

@NoArgsConstructor

@AllArgsConstructor
public class Maintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMaintenance;
    @Column(nullable = false)
    private Date dateDebut;
    @Column(nullable = false)
    private Date dateFin;
    @Column(nullable = false)
    private String description;
    @ManyToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    Vehicule vehicule;
}
