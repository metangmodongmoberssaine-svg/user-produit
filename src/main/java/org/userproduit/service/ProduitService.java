package org.userproduit.service;

import org.userproduit.dto.ProduitRequestDTO;
import org.userproduit.dto.ProduitResponseDTO;

import java.util.List;

public interface ProduitService {
    ProduitResponseDTO addProduit(ProduitRequestDTO requestDTO);
    List<ProduitResponseDTO> displayProduits();
    ProduitResponseDTO searchProduit(Long id);
    ProduitResponseDTO updateProduit(Long id, ProduitRequestDTO requestDTO);
    void deleteProduit(Long id);
}
