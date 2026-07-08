package com.axitech.dao.entities;

// Enseignant hérite également de Personne
public class Enseignant extends Personne {

    // Attribut spécifique à l'enseignant
    private String specialite;

    // --- CONSTRUCTEUR VIDE ---
    public Enseignant() {
        super(); // Appelle le constructeur vide de Personne
    }

    // --- CONSTRUCTEUR COMPLET ---
    // Il prend les attributs de la classe parente (Personne) + la spécialité
    public Enseignant(int idPersonne, String nom, String prenom, String email, String specialite) {
        super(idPersonne, nom, prenom, email); // Transmet les informations à la classe parente
        this.specialite = specialite;
    }

    // --- GETTER ET SETTER ---
    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        // Affiche les données de Personne puis celles propres à l'Enseignant
        return super.toString() + " -> Enseignant [specialite=" + specialite + "]";
    }
}