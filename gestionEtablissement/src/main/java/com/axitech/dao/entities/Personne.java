package com.axitech.dao.entities;

public class Personne {
    // Attributs correspondants aux colonnes de ta table SQL
    private int idPersonne;
    private String nom;
    private String prenom;
    private String email;

    // --- CONSTRUCTEUR VIDE (Obligatoire pour les frameworks et bonnes pratiques) ---
    public Personne() {
    }

    // --- CONSTRUCTEUR COMPLET (Pratique pour créer rapidement un objet) ---
    public Personne(int idPersonne, String nom, String prenom, String email) {
        this.idPersonne = idPersonne;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    // --- GETTERS ET SETTERS (Pour permettre l'accès sécurisé à tes variables) ---
    public int getIdPersonne() {
        return idPersonne;
    }

    public void setIdPersonne(int idPersonne) {
        this.idPersonne = idPersonne;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // --- MÉTHODE TOSTRING (Idéal pour afficher proprement l'objet dans la console) ---
    @Override
    public String toString() {
        return "Personne [idPersonne=" + idPersonne + ", nom=" + nom + ", prenom=" + prenom + ", email=" + email + "]";
    }
}