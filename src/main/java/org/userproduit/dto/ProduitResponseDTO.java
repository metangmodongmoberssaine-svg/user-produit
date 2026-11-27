package org.userproduit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Objet de réponse représentant un produit")
public class ProduitResponseDTO {

    @Schema(description = "Identifiant unique du produit", example = "1")
    private Long id;

    @Schema(description = "Nom du produit", example = "Laptop Dell XPS 15")
    private String nom;

    @Schema(description = "Prix unitaire en euros", example = "1499.99")
    private Double prix;

    @Schema(description = "Quantité actuellement en stock", example = "25")
    private Integer quantite;

    @Schema(description = "Description du produit", example = "PC portable 15 pouces Intel i7 16Go RAM")
    private String description;
}
