package com.example.demojava.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "entreprise")
public class Entreprise {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "nom_entreprise")
    private String nomEntreprise;
    
    private String adresse;
    
    // Relation OneToMany avec Departement (Composition - cascade ALL)
    @OneToMany(mappedBy = "entreprise", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Departement> departements = new ArrayList<>();
    
    // Constructeurs
    public Entreprise() {
    }
    
    public Entreprise(String nomEntreprise, String adresse) {
        this.nomEntreprise = nomEntreprise;
        this.adresse = adresse;
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNomEntreprise() {
        return nomEntreprise;
    }
    
    public void setNomEntreprise(String nomEntreprise) {
        this.nomEntreprise = nomEntreprise;
    }
    
    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    
    public List<Departement> getDepartements() {
        return departements;
    }
    
    public void setDepartements(List<Departement> departements) {
        this.departements = departements;
    }
    
    // Méthodes utilitaires pour gérer la relation bidirectionnelle
    public void ajouterDepartement(Departement departement) {
        departements.add(departement);
        departement.setEntreprise(this);
    }
    
    public void retirerDepartement(Departement departement) {
        departements.remove(departement);
        departement.setEntreprise(null);
    }
}