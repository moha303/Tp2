package com.example.Tp2.controller;

import com.example.Tp2.entity.Auteur;
import com.example.Tp2.entity.Livre;
import com.example.Tp2.repository.AuteurRepository;
import com.example.Tp2.repository.LivreRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LibraryController {

    @Autowired
    private AuteurRepository auteurRepo;

    @Autowired
    private LivreRepository livreRepo;

    @GetMapping("/")
    public String menu() {
        return "index";
    }

    @GetMapping("/auteurs")
    public String listAuteurs(Model model) {
        model.addAttribute("auteurs", auteurRepo.findAll());
        model.addAttribute("auteur", new Auteur());
        return "auteurs";
    }

    @PostMapping("/auteurs/add")
    public String addAuteur(@ModelAttribute Auteur auteur) {
        auteurRepo.save(auteur);
        return "redirect:/auteurs";
    }

    @GetMapping("/livres")
    public String listLivres(Model model) {
        model.addAttribute("livres", livreRepo.findAll());
        model.addAttribute("livre", new Livre());
        return "livres";
    }

    @PostMapping("/livres/add")
    public String addLivre(@ModelAttribute Livre livre) {
        livreRepo.save(livre);
        return "redirect:/livres";
    }

    @GetMapping("/affecter")
    public String showAffecter(Model model) {
        model.addAttribute("livres", livreRepo.findAll());
        model.addAttribute("auteurs", auteurRepo.findAll());
        return "affecter";
    }

    @PostMapping("/affecter/save")
    public String saveAffectation(@RequestParam String isbn, @RequestParam Long auteurId) {
        Livre livre = livreRepo.findByIdWithAuteurs(isbn).orElse(null);
        Auteur auteur = auteurRepo.findById(auteurId).orElse(null);

        if (livre != null && auteur != null && !livre.getAuteurs().contains(auteur)) {
            livre.getAuteurs().add(auteur);
            auteur.setNbrePoints(auteur.getNbrePoints() + 10);
            livreRepo.save(livre);
            auteurRepo.save(auteur);
        }
        return "redirect:/affecter";
    }
}