package com.example.demojava.service;

import com.example.demojava.model.Employe;
import com.example.demojava.repository.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeService {
    
    @Autowired
    private EmployeRepository repository;

    // Accessible par EMPLOYE et ADMIN
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    public List<Employe> getAll() {
        return repository.findAll();
    }

    // Accessible par EMPLOYE et ADMIN
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    public Optional<Employe> getById(int id) {
        return repository.findById(id);
    }

    // Accessible par EMPLOYE et ADMIN
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    public List<Employe> getByDepartementId(int departementId) {
        return repository.findByDepartementId(departementId);
    }

    // Accessible uniquement par ADMIN
    @PreAuthorize("hasRole('ADMIN')")
    public Employe save(Employe employe) {
        return repository.save(employe);
    }

    // Accessible uniquement par ADMIN
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteById(int id) {
        repository.deleteById(id);
    }
}