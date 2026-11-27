package org.userproduit.mappers;

import org.springframework.stereotype.Component;
import org.userproduit.dto.UtilisateurRequestDTO;
import org.userproduit.dto.UtilisateurResponseDTO;
import org.userproduit.entity.Utilisateur;

@Component
public class UtilisateurMapper {

    public Utilisateur toEntity(UtilisateurRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return Utilisateur.builder()
                .nom(dto.getNom())
                .email(dto.getEmail())
                .role(dto.getRole())
                .build();
    }

    public UtilisateurResponseDTO toResponseDTO(Utilisateur entity) {
        if (entity == null) {
            return null;
        }
        return UtilisateurResponseDTO.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .email(entity.getEmail())
                .role(entity.getRole())
                .build();
    }

    public void updateEntity(Utilisateur entity, UtilisateurRequestDTO dto) {
        if (dto != null && entity != null) {
            entity.setNom(dto.getNom());
            entity.setEmail(dto.getEmail());
            entity.setRole(dto.getRole());
        }
    }
}
