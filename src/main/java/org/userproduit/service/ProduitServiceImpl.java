package org.userproduit.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.userproduit.dto.ProduitRequestDTO;
import org.userproduit.dto.ProduitResponseDTO;
import org.userproduit.entity.Produit;
import org.userproduit.exception.ResourceNotFoundException;
import org.userproduit.mappers.ProduitMapper;
import org.userproduit.repositories.ProduitRepository;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProduitServiceImpl implements ProduitService {

    private final ProduitRepository produitRepository;
    private final ProduitMapper produitMapper;

    @Override
    public ProduitResponseDTO addProduit(ProduitRequestDTO requestDTO) {
        Produit produit = produitMapper.toEntity(requestDTO);
        Produit saved = produitRepository.save(produit);
        return produitMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProduitResponseDTO> displayProduits() {
        return produitRepository.findAll().stream()
                .map(produitMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProduitResponseDTO searchProduit(Long id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aucun produit avec l'identifiant : " + id));
        return produitMapper.toResponseDTO(produit);
    }

    @Override
    public ProduitResponseDTO updateProduit(Long id, ProduitRequestDTO requestDTO) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aucun produit avec l'identifiant : " + id));

        produitMapper.updateEntity(produit, requestDTO);
        Produit updated = produitRepository.save(produit);
        return produitMapper.toResponseDTO(updated);
    }

    @Override
    public void deleteProduit(Long id) {
        if (!produitRepository.existsById(id)) {
            throw new ResourceNotFoundException("Aucun produit avec l'identifiant : " + id);
        }
        produitRepository.deleteById(id);
    }
}
