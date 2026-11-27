package org.userproduit.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "utilisateurs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entité représentant un utilisateur du système")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant généré automatiquement", example = "1")
    private Long id;

    @Column(nullable = false)
    @Schema(description = "Nom complet de l'utilisateur", example = "Amina Ndiaye")
    private String nom;

    @Column(nullable = false, unique = true)
    @Schema(description = "Adresse email, doit être unique", example = "amina@techshop.cm")
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(description = "Rôle attribué à l'utilisateur", example = "USER")
    private Role role;
}
