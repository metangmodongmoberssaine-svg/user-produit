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
import org.userproduit.dto.ProduitRequestDTO;
import org.userproduit.dto.ProduitResponseDTO;
import org.userproduit.exception.ErrorResponse;
import org.userproduit.service.ProduitService;

import java.util.List;

@Tag(name = "Produits", description = "Gestion du catalogue des produits")
@RestController
@RequestMapping("/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    @Operation(
            summary = "Ajouter un nouveau produit",
            description = "Enregistre un nouveau produit dans le catalogue avec son nom, son prix, sa quantité et sa description."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Produit créé avec succès",
                    content = @Content(schema = @Schema(implementation = ProduitResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données invalides fournies dans le corps de la requête",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<ProduitResponseDTO> ajouterProduit(@Valid @RequestBody ProduitRequestDTO requestDTO) {
        ProduitResponseDTO responseDTO = produitService.addProduit(requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Afficher tous les produits",
            description = "Récupère la liste de tous les produits disponibles dans le catalogue."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Liste des produits récupérée avec succès",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProduitResponseDTO.class)))
            )
    })
    @GetMapping
    public ResponseEntity<List<ProduitResponseDTO>> afficherProduits() {
        return ResponseEntity.ok(produitService.displayProduits());
    }

    @Operation(
            summary = "Rechercher un produit par son identifiant",
            description = "Renvoie les détails d'un produit spécifique ou une erreur 404 si l'identifiant n'existe pas."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Produit trouvé",
                    content = @Content(schema = @Schema(implementation = ProduitResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aucun produit avec cet id",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProduitResponseDTO> rechercherProduit(
            @Parameter(description = "Identifiant unique du produit", example = "1")
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(produitService.searchProduit(id));
    }

    @Operation(
            summary = "Mettre à jour un produit",
            description = "Met à jour les informations (nom, prix, quantité, description) d'un produit existant."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Produit mis à jour avec succès",
                    content = @Content(schema = @Schema(implementation = ProduitResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données invalides fournies",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aucun produit avec cet id",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProduitResponseDTO> modifierProduit(
            @Parameter(description = "Identifiant du produit à modifier", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody ProduitRequestDTO requestDTO
    ) {
        return ResponseEntity.ok(produitService.updateProduit(id, requestDTO));
    }

    @Operation(
            summary = "Supprimer un produit",
            description = "Supprime définitivement un produit du catalogue."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Produit supprimé avec succès (aucun contenu renvoyé)"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aucun produit avec cet id",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerProduit(
            @Parameter(description = "Identifiant du produit à supprimer", example = "1")
            @PathVariable Long id
    ) {
        produitService.deleteProduit(id);
        return ResponseEntity.noContent().build();
    }
}
