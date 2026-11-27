package org.userproduit.mappers;

import org.springframework.stereotype.Component;
import org.userproduit.dto.ProduitRequestDTO;
import org.userproduit.dto.ProduitResponseDTO;
import org.userproduit.entity.Produit;

@Component
public class ProduitMapper {

    public Produit toEntity(ProduitRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return Produit.builder()
                .nom(dto.getNom())
                .prix(dto.getPrix())
                .quantite(dto.getQuantite())
                .description(dto.getDescription())
                .build();
    }

    public ProduitResponseDTO toResponseDTO(Produit entity) {
        if (entity == null) {
            return null;
        }
        return ProduitResponseDTO.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .prix(entity.getPrix())
                .quantite(entity.getQuantite())
                .description(entity.getDescription())
                .build();
    }

    public void updateEntity(Produit entity, ProduitRequestDTO dto) {
        if (dto != null && entity != null) {
            entity.setNom(dto.getNom());
            entity.setPrix(dto.getPrix());
            entity.setQuantite(dto.getQuantite());
            entity.setDescription(dto.getDescription());
        }
    }
}
