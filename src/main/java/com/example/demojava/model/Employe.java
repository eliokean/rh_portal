package com.example.demojava.model;

import jakarta.persistence.*;

@Entity
@Table(name = "employe")
public class Employe {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int matricule;
    
    private String nom;
    private String prenom;
    private String fonction;
    
    // Relation ManyToOne avec Departement
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_departement", nullable = false)
    private Departement departement;
    
    // Constructeurs
    public Employe() {
    }
    
    public Employe(String nom, String prenom, String fonction) {
        this.nom = nom;
        this.prenom = prenom;
        this.fonction = fonction;
    }
    
    // Getters et Setters
    public int getMatricule() {
        return matricule;
    }
    
    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getFonction() {
        return fonction;
    }
    
    public void setFonction(String fonction) {
        this.fonction = fonction;
    }
    
    public Departement getDepartement() {
        return departement;
    }
    
    public void setDepartement(Departement departement) {
        this.departement = departement;
    }
    
    // Méthode helper pour accéder à l'entreprise via le département
    public Entreprise getEntreprise() {
        return (departement != null) ? departement.getEntreprise() : null;
    }
}