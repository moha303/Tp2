package com.example.Tp2.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "livre")
public class Livre {

    @Id
    private String isbn;

    private String titre;

    @Column(name = "annee_parution")  // Maps to the existing database column
    private int annee;

    @ManyToMany
    @JoinTable(
            name = "livre_auteur",
            joinColumns = @JoinColumn(name = "livre_isbn"),
            inverseJoinColumns = @JoinColumn(name = "auteur_id")
    )
    private List<Auteur> auteurs = new ArrayList<>();

    // Constructeurs
    public Livre() {}

    public Livre(String isbn, String titre, int annee) {
        this.isbn = isbn;
        this.titre = titre;
        this.annee = annee;
    }

    // Getters et Setters
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public List<Auteur> getAuteurs() {
        return auteurs;
    }

    public void setAuteurs(List<Auteur> auteurs) {
        this.auteurs = auteurs;
    }

    // Helper method for bidirectional relationship
    public void addAuteur(Auteur auteur) {
        if (!this.auteurs.contains(auteur)) {
            this.auteurs.add(auteur);
            auteur.getLivres().add(this);
        }
    }

    // Helper method to remove auteur
    public void removeAuteur(Auteur auteur) {
        if (this.auteurs.contains(auteur)) {
            this.auteurs.remove(auteur);
            auteur.getLivres().remove(this);
        }
    }
}