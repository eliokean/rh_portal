package com.example.demojava.config;

import com.example.demojava.model.Entreprise;
import com.example.demojava.repository.EntrepriseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private EntrepriseRepository entrepriseRepository;

    @Override
    public void run(String... args) throws Exception {
        // Créer l'entreprise unique si elle n'existe pas
        if (entrepriseRepository.count() == 0) {
            Entreprise entreprise = new Entreprise();
            entreprise.setNomEntreprise("TechCorp International");
            entreprise.setAdresse("123 Avenue Treichville, Abidjan, Côte d'Ivoire");
            entrepriseRepository.save(entreprise);
            System.out.println("✅ Entreprise créée : " + entreprise.getNomEntreprise());
        } else {
            System.out.println("✅ Entreprise déjà existante");
        }
    }
}