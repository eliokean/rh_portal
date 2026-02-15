package com.example.demojava.service;

import com.example.demojava.model.Departement;
import com.example.demojava.repository.DepartementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartementService {
    
    @Autowired
    private DepartementRepository repository;

    // Accessible par EMPLOYE et ADMIN
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    public List<Departement> getAll() {
        return repository.findAll();
    }

    // Accessible par EMPLOYE et ADMIN
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    public Optional<Departement> getById(int id) {
        return repository.findById(id);
    }

    // Accessible par EMPLOYE et ADMIN
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    public List<Departement> getByEntrepriseId(int entrepriseId) {
        return repository.findByEntrepriseId(entrepriseId);
    }

    // Accessible uniquement par ADMIN
    @PreAuthorize("hasRole('ADMIN')")
    public Departement save(Departement departement) {
        return repository.save(departement);
    }

    // Accessible uniquement par ADMIN
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteById(int id) {
        repository.deleteById(id);
    }
}