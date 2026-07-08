package com.axitech.dao.entities;

import java.util.Date;

// "extends Personne" signifie qu'Etudiant hérite de la classe Personne
public class Etudiant extends Personne {
    
    // Attributs spécifiques à l'étudiant
    private String matricule;
    private Date dateNaissance; // Utilise java.util.Date

    // --- CONSTRUCTEUR VIDE ---
    public Etudiant() {
        super(); // Appelle le constructeur vide de Personne
    }

    // --- CONSTRUCTEUR COMPLET ---
    // Il prend les attributs de Personne ET les attributs d'Etudiant
    public Etudiant(int idPersonne, String nom, String prenom, String email, String matricule, Date dateNaissance) {
        super(idPersonne, nom, prenom, email); // Envoie les infos parentes à la classe Personne
        this.matricule = matricule;
        this.dateNaissance = dateNaissance;
    }

    // --- GETTERS ET SETTERS ---
    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        // super.toString() permet d'afficher aussi les infos de la Personne (nom, prénom...)
        return super.toString() + " -> Etudiant [matricule=" + matricule + ", dateNaissance=" + dateNaissance + "]";
    }
}