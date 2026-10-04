package tn.esprit.tic.ssa.autoloc.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.Set;

@Entity

@Table(name = "client")

@Getter

@Setter

@NoArgsConstructor

@AllArgsConstructor

public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClient;

    @Column(nullable = false, length = 50)
    private String nom;

    @Column(nullable = false, length = 50)
    private String prenom;

    @Column(nullable = false, length = 50)
    private String email;

    @Column(nullable = false, length = 50)
    private String telephone;

    @Column(nullable = false, length = 50)
    private String numeroPermis;

    @Column(nullable = false)
    private Date dateInscription;

    @OneToMany(
            cascade = CascadeType.ALL,
            mappedBy = "client"
    )
    private Set<Reservation> reservations;

}
