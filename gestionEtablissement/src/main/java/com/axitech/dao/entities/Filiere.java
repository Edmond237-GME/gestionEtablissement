package com.axitech.dao.entities;

public class Filiere {
    // Attributs basés sur ta base de données
    private int idFiliere;
    private String code;
    private String libelle;

    // --- CONSTRUCTEUR VIDE ---
    public Filiere() {
    }

    // --- CONSTRUCTEUR COMPLET ---
    public Filiere(int idFiliere, String code, String libelle) {
        this.idFiliere = idFiliere;
        this.code = code;
        this.libelle = libelle;
    }

    // --- GETTERS ET SETTERS ---
    public int getIdFiliere() {
        return idFiliere;
    }

    public void setIdFiliere(int idFiliere) {
        this.idFiliere = idFiliere;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    // --- MÉTHODE TOSTRING ---
    @Override
    public String toString() {
        return "Filiere [idFiliere=" + idFiliere + ", code=" + code + ", libelle=" + libelle + "]";
    }
}