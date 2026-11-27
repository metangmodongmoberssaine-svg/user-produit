package org.userproduit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.userproduit.entity.Role;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Objet de réponse représentant un utilisateur")
public class UtilisateurResponseDTO {

    @Schema(description = "Identifiant généré automatiquement", example = "1")
    private Long id;

    @Schema(description = "Nom complet de l'utilisateur", example = "Amina Ndiaye")
    private String nom;

    @Schema(description = "Adresse email de l'utilisateur", example = "amina@techshop.cm")
    private String email;

    @Schema(description = "Rôle attribué à l'utilisateur", example = "USER")
    private Role role;
}
