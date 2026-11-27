package org.userproduit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Objet de requête pour créer ou modifier un produit")
public class ProduitRequestDTO {

    @NotBlank(message = "Le nom du produit est obligatoire")
    @Schema(description = "Nom commercial du produit", example = "Laptop Dell XPS 15", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nom;

    @NotNull(message = "Le prix est obligatoire")
    @Positive(message = "Le prix doit être strictement supérieur à zéro")
    @Schema(description = "Prix unitaire du produit en euros", example = "1499.99", requiredMode = Schema.RequiredMode.REQUIRED)
    private Double prix;

    @NotNull(message = "La quantité est obligatoire")
    @Min(value = 0, message = "La quantité en stock ne peut pas être négative")
    @Schema(description = "Quantité initiale en stock", example = "25", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer quantite;

    @NotBlank(message = "La description du produit est obligatoire")
    @Schema(description = "Description détaillée du produit", example = "PC portable 15 pouces Intel i7 16Go RAM", requiredMode = Schema.RequiredMode.REQUIRED)
    private String description;
}
