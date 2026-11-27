package org.userproduit.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "produits")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entité représentant un produit du catalogue")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant généré automatiquement", example = "1")
    private Long id;

    @Column(nullable = false)
    @Schema(description = "Nom du produit", example = "Laptop Dell XPS 15")
    private String nom;

    @Column(nullable = false)
    @Schema(description = "Prix unitaire du produit", example = "1499.99")
    private Double prix;

    @Column(nullable = false)
    @Schema(description = "Quantité en stock", example = "25")
    private Integer quantite;

    @Column(nullable = false)
    @Schema(description = "Description du produit", example = "PC portable 15 pouces Intel i7 16Go RAM")
    private String description;
}
