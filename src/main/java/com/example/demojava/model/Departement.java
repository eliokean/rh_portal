package com.example.demojava.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "departement")
public class Departement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String nom;
    
    // Relation ManyToOne avec Entreprise (obligatoire selon le diagramme 1,1)
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_entreprise", nullable = false)
    private Entreprise entreprise;
    
    // Relation OneToMany avec Employe
    @OneToMany(mappedBy = "departement", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Employe> employes = new ArrayList<>();

    // Constructeurs
    public Departement() {
    }

    public Departement(String nom) {
        this.nom = nom;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public Entreprise getEntreprise() {
        return entreprise;
    }
    
    public void setEntreprise(Entreprise entreprise) {
        this.entreprise = entreprise;
    }
    
    public List<Employe> getEmployes() {
        return employes;
    }
    
    public void setEmployes(List<Employe> employes) {
        this.employes = employes;
    }
    
    // Méthodes utilitaires
    public void ajouterEmploye(Employe employe) {
        employes.add(employe);
        employe.setDepartement(this);
    }
    
    public void retirerEmploye(Employe employe) {
        employes.remove(employe);
        employe.setDepartement(null);
    }
}