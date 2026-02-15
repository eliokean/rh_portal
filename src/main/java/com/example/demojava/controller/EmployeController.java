package com.example.demojava.controller;

import com.example.demojava.model.Employe;
import com.example.demojava.service.EmployeService;
import com.example.demojava.service.DepartementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/employes")
public class EmployeController {

    @Autowired
    private EmployeService service;

    @Autowired
    private DepartementService departementService;

    // Liste de tous les employés
    @GetMapping({"/", "/list"})
    public String listEmployes(Model model, Authentication authentication) {
        model.addAttribute("employes", service.getAll());
        model.addAttribute("username", authentication.getName());
        model.addAttribute("isAdmin", authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
        return "employes/list";
    }

    // Consultation d'un employé par ID
    @GetMapping("/view/{id}")
    public String viewEmploye(@PathVariable int id, Model model, Authentication authentication) {
        Optional<Employe> employe = service.getById(id);
        if (employe.isPresent()) {
            model.addAttribute("employe", employe.get());
            model.addAttribute("username", authentication.getName());
            model.addAttribute("isAdmin", authentication.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
            return "employes/view";
        }
        return "redirect:/employes/list";
    }

    // Formulaire d'ajout (ADMIN uniquement)
    @GetMapping("/new")
    public String showAddForm(Model model, Authentication authentication) {
        model.addAttribute("employe", new Employe());
        model.addAttribute("departements", departementService.getAll());
        model.addAttribute("username", authentication.getName());
        return "employes/add";
    }

    // Traitement de l'ajout (ADMIN uniquement)
    @PostMapping("/add")
    public String addEmploye(@ModelAttribute Employe employe, @RequestParam int departementId) {
        departementService.getById(departementId).ifPresent(employe::setDepartement);
        service.save(employe);
        return "redirect:/employes/list";
    }

    // Formulaire de modification (ADMIN uniquement)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model, Authentication authentication) {
        Optional<Employe> employe = service.getById(id);
        if (employe.isPresent()) {
            model.addAttribute("employe", employe.get());
            model.addAttribute("departements", departementService.getAll());
            model.addAttribute("username", authentication.getName());
            return "employes/edit";
        }
        return "redirect:/employes/list";
    }

    // Traitement de la modification (ADMIN uniquement)
    @PostMapping("/update/{id}")
    public String updateEmploye(@PathVariable int id, @ModelAttribute Employe employe, @RequestParam int departementId) {
        employe.setMatricule(id);
        departementService.getById(departementId).ifPresent(employe::setDepartement);
        service.save(employe);
        return "redirect:/employes/list";
    }

    // Suppression (ADMIN uniquement)
    @GetMapping("/delete/{id}")
    public String deleteEmploye(@PathVariable int id) {
        service.deleteById(id);
        return "redirect:/employes/list";
    }
}