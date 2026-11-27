package org.userproduit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.userproduit.dto.UtilisateurRequestDTO;
import org.userproduit.dto.UtilisateurResponseDTO;
import org.userproduit.exception.ErrorResponse;
import org.userproduit.service.UtilisateurService;

import java.util.List;

@Tag(name = "Utilisateurs", description = "Gestion des utilisateurs de l'application")
@RestController
@RequestMapping("/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    @Operation(
            summary = "Créer un nouvel utilisateur",
            description = "Enregistre un nouvel utilisateur dans la base de données. Renvoie 400 si la requête est invalide et 409 si un utilisateur possède déjà cet email."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Utilisateur créé avec succès",
                    content = @Content(schema = @Schema(implementation = UtilisateurResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données invalides fournies dans le corps de la requête",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Conflit : un utilisateur avec cet email existe déjà",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<UtilisateurResponseDTO> creerUtilisateur(@Valid @RequestBody UtilisateurRequestDTO requestDTO) {
        UtilisateurResponseDTO responseDTO = utilisateurService.createUser(requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Lister tous les utilisateurs",
            description = "Renvoie la liste complète de tous les utilisateurs enregistrés dans l'application."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Liste des utilisateurs récupérée avec succès",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = UtilisateurResponseDTO.class)))
            )
    })
    @GetMapping
    public ResponseEntity<List<UtilisateurResponseDTO>> listerUtilisateurs() {
        return ResponseEntity.ok(utilisateurService.getAllUsers());
    }

    @Operation(
            summary = "Récupère un utilisateur par son identifiant",
            description = "Renvoie 404 si aucun utilisateur ne correspond à l'id fourni."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Utilisateur trouvé",
                    content = @Content(schema = @Schema(implementation = UtilisateurResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aucun utilisateur avec cet id",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurResponseDTO> obtenir(
            @Parameter(description = "Identifiant unique de l'utilisateur", example = "3")
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(utilisateurService.getUserById(id));
    }

    @Operation(
            summary = "Mettre à jour un utilisateur",
            description = "Met à jour l'ensemble des informations de l'utilisateur correspondant à l'identifiant spécifié."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Utilisateur mis à jour avec succès",
                    content = @Content(schema = @Schema(implementation = UtilisateurResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données invalides fournies",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aucun utilisateur avec cet id",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Conflit : l'adresse email est déjà utilisée par un autre compte",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurResponseDTO> modifierUtilisateur(
            @Parameter(description = "Identifiant de l'utilisateur à modifier", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody UtilisateurRequestDTO requestDTO
    ) {
        return ResponseEntity.ok(utilisateurService.updateUser(id, requestDTO));
    }

    @Operation(
            summary = "Supprimer un utilisateur",
            description = "Supprime un utilisateur du système à partir de son identifiant unique."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Utilisateur supprimé avec succès (aucun contenu renvoyé)"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aucun utilisateur avec cet id",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerUtilisateur(
            @Parameter(description = "Identifiant de l'utilisateur à supprimer", example = "1")
            @PathVariable Long id
    ) {
        utilisateurService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
