package org.userproduit.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.userproduit.dto.UtilisateurRequestDTO;
import org.userproduit.dto.UtilisateurResponseDTO;
import org.userproduit.entity.Utilisateur;
import org.userproduit.exception.EmailAlreadyExistsException;
import org.userproduit.exception.ResourceNotFoundException;
import org.userproduit.mappers.UtilisateurMapper;
import org.userproduit.repositories.UtilisateurRepository;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UtilisateurServiceImpl implements UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;

    @Override
    public UtilisateurResponseDTO createUser(UtilisateurRequestDTO requestDTO) {
        if (utilisateurRepository.existsByEmail(requestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Un utilisateur avec l'email '" + requestDTO.getEmail() + "' existe déjà");
        }
        Utilisateur utilisateur = utilisateurMapper.toEntity(requestDTO);
        Utilisateur saved = utilisateurRepository.save(utilisateur);
        return utilisateurMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UtilisateurResponseDTO> getAllUsers() {
        return utilisateurRepository.findAll().stream()
                .map(utilisateurMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UtilisateurResponseDTO getUserById(Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aucun utilisateur avec l'identifiant : " + id));
        return utilisateurMapper.toResponseDTO(utilisateur);
    }

    @Override
    public UtilisateurResponseDTO updateUser(Long id, UtilisateurRequestDTO requestDTO) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aucun utilisateur avec l'identifiant : " + id));

        // Vérifier si l'email a changé et est déjà pris par un autre utilisateur
        if (!utilisateur.getEmail().equalsIgnoreCase(requestDTO.getEmail())
                && utilisateurRepository.existsByEmail(requestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("L'email '" + requestDTO.getEmail() + "' est déjà utilisé par un autre utilisateur");
        }

        utilisateurMapper.updateEntity(utilisateur, requestDTO);
        Utilisateur updated = utilisateurRepository.save(utilisateur);
        return utilisateurMapper.toResponseDTO(updated);
    }

    @Override
    public void deleteUser(Long id) {
        if (!utilisateurRepository.existsById(id)) {
            throw new ResourceNotFoundException("Aucun utilisateur avec l'identifiant : " + id);
        }
        utilisateurRepository.deleteById(id);
    }
}
