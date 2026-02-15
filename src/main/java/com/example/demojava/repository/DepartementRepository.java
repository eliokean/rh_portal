package com.example.demojava.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demojava.model.Departement;
import java.util.List;

@Repository
public interface DepartementRepository extends JpaRepository<Departement, Integer> {
    // Méthode pour trouver tous les départements d'une entreprise
    List<Departement> findByEntrepriseId(int entrepriseId);
}