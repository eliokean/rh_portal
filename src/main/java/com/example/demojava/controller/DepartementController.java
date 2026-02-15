package com.example.demojava.controller;

import com.example.demojava.model.Departement;
import com.example.demojava.model.Entreprise;
import com.example.demojava.service.DepartementService;
import com.example.demojava.service.EntrepriseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/departements")
public class DepartementController {

    @Autowired
    private DepartementService service;

    @Autowired
    private EntrepriseService entrepriseService;

    // Liste de tous les départements
    @GetMapping({"/", "/list"})
    public String listDepartements(Model model, Authentication authentication) {
        model.addAttribute("departements", service.getAll());
        model.addAttribute("username", authentication.getName());
        model.addAttribute("isAdmin", authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
        return "departements/list";
    }

    // Consultation d'un département par ID
    @GetMapping("/view/{id}")
    public String viewDepartement(@PathVariable int id, Model model, Authentication authentication) {
        Optional<Departement> departement = service.getById(id);
        if (departement.isPresent()) {
            model.addAttribute("departement", departement.get());
            model.addAttribute("username", authentication.getName());
            model.addAttribute("isAdmin", authentication.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
            return "departements/view";
        }
        return "redirect:/departements/list";
    }

    // Formulaire d'ajout (ADMIN uniquement)
    @GetMapping("/new")
    public String showAddForm(Model model, Authentication authentication) {
        model.addAttribute("departement", new Departement());
        model.addAttribute("username", authentication.getName());
        return "departements/add";
    }

    // Traitement de l'ajout (ADMIN uniquement)
    @PostMapping("/add")
    public String addDepartement(@ModelAttribute Departement departement) {
        // Récupérer l'entreprise unique et l'assigner automatiquement
        Entreprise entreprise = entrepriseService.getEntreprise();
        departement.setEntreprise(entreprise);
        service.save(departement);
        return "redirect:/departements/list";
    }

    // Formulaire de modification (ADMIN uniquement)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model, Authentication authentication) {
        Optional<Departement> departement = service.getById(id);
        if (departement.isPresent()) {
            model.addAttribute("departement", departement.get());
            model.addAttribute("username", authentication.getName());
            return "departements/edit";
        }
        return "redirect:/departements/list";
    }

    // Traitement de la modification (ADMIN uniquement)
    @PostMapping("/update/{id}")
    public String updateDepartement(@PathVariable int id, @ModelAttribute Departement departement) {
        departement.setId(id);
        // Conserver l'entreprise existante
        service.getById(id).ifPresent(existing -> 
            departement.setEntreprise(existing.getEntreprise())
        );
        service.save(departement);
        return "redirect:/departements/list";
    }

    // Suppression (ADMIN uniquement)
    @GetMapping("/delete/{id}")
    public String deleteDepartement(@PathVariable int id) {
        service.deleteById(id);
        return "redirect:/departements/list";
    }
}