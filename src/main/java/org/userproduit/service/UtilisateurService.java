package org.userproduit.service;

import org.userproduit.dto.UtilisateurRequestDTO;
import org.userproduit.dto.UtilisateurResponseDTO;

import java.util.List;

public interface UtilisateurService {
    UtilisateurResponseDTO createUser(UtilisateurRequestDTO requestDTO);
    List<UtilisateurResponseDTO> getAllUsers();
    UtilisateurResponseDTO getUserById(Long id);
    UtilisateurResponseDTO updateUser(Long id, UtilisateurRequestDTO requestDTO);
    void deleteUser(Long id);
}
