package com.axitech.dao.entities;

public class Salle {
    // Attributs basés sur ta table SQL
    private int idSalle;
    private String nom;
    private int capacite;

    // --- CONSTRUCTEUR VIDE ---
    public Salle() {
    }

    // --- CONSTRUCTEUR COMPLET ---
    public Salle(int idSalle, String nom, int capacite) {
        this.idSalle = idSalle;
        this.nom = nom;
        this.capacite = capacite;
    }

    // --- GETTERS ET SETTERS ---
    public int getIdSalle() {
        return idSalle;
    }

    public void setIdSalle(int idSalle) {
        this.idSalle = idSalle;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "Salle [idSalle=" + idSalle + ", nom=" + nom + ", capacite=" + capacite + "]";
    }
}