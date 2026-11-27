package org.userproduit.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.userproduit.entity.Produit;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {
    boolean existsByNom(String nom);
}
