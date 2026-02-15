package com.example.demojava.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demojava.model.Employe;
import java.util.List;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Integer> {
    // Méthode pour trouver tous les employés d'un département
    List<Employe> findByDepartementId(int departementId);
}