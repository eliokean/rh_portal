package com.example.demojava.controller;

import com.example.demojava.model.Entreprise;
import com.example.demojava.repository.EntrepriseRepository;
import com.example.demojava.service.DepartementService;
import com.example.demojava.service.EmployeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/entreprises")
public class EntrepriseController {

    @Autowired
    private EntrepriseRepository entrepriseRepository;
    
    @Autowired
    private DepartementService departementService;
    
    @Autowired
    private EmployeService employeService;

    @GetMapping("/list")
    public String listEntreprise(Model model, Authentication authentication) {
        // Récupère L'UNIQUE entreprise créée par DataInitializer
        Entreprise entreprise = entrepriseRepository.findAll().get(0);
        
        // Stats pour l'affichage
        model.addAttribute("entreprise", entreprise);
        model.addAttribute("departementsCount", departementService.getAll().size());
        model.addAttribute("employesCount", employeService.getAll().size());
        model.addAttribute("username", authentication.getName());
        model.addAttribute("isAdmin", authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
        
        return "entreprises/list";
    }
}
