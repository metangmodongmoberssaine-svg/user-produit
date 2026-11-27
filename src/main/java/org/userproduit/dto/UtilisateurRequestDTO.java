package org.userproduit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.userproduit.entity.Role;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Objet de requête pour la création ou mise à jour d'un utilisateur")
public class UtilisateurRequestDTO {

    @NotBlank(message = "Le nom ne doit pas être vide")
    @Schema(description = "Nom complet de l'utilisateur", example = "Amina Ndiaye", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nom;

    @NotBlank(message = "L'adresse email ne doit pas être vide")
    @Email(message = "Format d'adresse email invalide")
    @Schema(description = "Adresse email, doit être unique", example = "amina@techshop.cm", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @NotNull(message = "Le rôle est obligatoire (USER ou ADMIN)")
    @Schema(description = "Rôle attribué à l'utilisateur", example = "USER", requiredMode = Schema.RequiredMode.REQUIRED)
    private Role role;
}
