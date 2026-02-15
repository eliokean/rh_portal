package com.example.demojava.service;

import com.example.demojava.model.Entreprise;
import com.example.demojava.repository.EntrepriseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EntrepriseService {
    
    @Autowired
    private EntrepriseRepository repository;

    // Récupérer l'entreprise unique
    public Entreprise getEntreprise() {
        return repository.findAll().stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Aucune entreprise trouvée"));
    }

    // Mettre à jour l'entreprise
    public Entreprise update(Entreprise entreprise) {
        return repository.save(entreprise);
    }
}