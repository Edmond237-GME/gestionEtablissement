package com.axitech;

import java.util.Scanner;
import java.util.List;

import com.axitech.dao.entities.Filiere;
import com.axitech.dao.entities.Enseignant;
import com.axitech.dao.implementations.FiliereImpl;
import com.axitech.dao.implementations.EnseignantImpl;

public class App {
    public static void main(String[] args) {
        System.out.println("--- GESTION ETABLISSEMENT ---");
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Ajouter une Filière");
        System.out.println("2. Ajouter un Enseignant");
        System.out.print("Votre choix : ");
        int choix = scanner.nextInt();
        scanner.nextLine(); // Consomme le retour à la ligne

        if (choix == 1) {
            // --- LOGIQUE FILIERE ---
            FiliereImpl repository = new FiliereImpl();
            Filiere filiere = new Filiere();
            
            System.out.print("Entrer le code de la filière (ex: INFO) : ");
            String code = scanner.nextLine();
            System.out.print("Entrer le libellé de la filière : ");
            String libelle = scanner.nextLine();

            filiere.setCode(code);
            filiere.setLibelle(libelle);

            System.out.println("\n🔄 Enregistrement de la filière...");
            if (repository.addFiliere(filiere)) {
                System.out.println("✅ Filière enregistrée avec succès !");
            } else {
                System.out.println("❌ Échec de l'enregistrement.");
            }

            System.out.println("\n📋 --- Liste des filières ---");
            List<Filiere> liste = repository.getAllFilieres();
            for (Filiere f : liste) {
                System.out.println("-> ID: " + f.getIdFiliere() + " | Nom: " + f.getLibelle());
            }

        } else if (choix == 2) {
            // --- LOGIQUE ENSEIGNANT ---
            EnseignantImpl repoEns = new EnseignantImpl();
            Enseignant ens = new Enseignant();

            System.out.print("Nom de l'enseignant : ");
            ens.setNom(scanner.nextLine());
            System.out.print("Prénom de l'enseignant : ");
            ens.setPrenom(scanner.nextLine());
            System.out.print("Email de l'enseignant : ");
            ens.setEmail(scanner.nextLine());
            System.out.print("Spécialité (ex: Java, Réseaux) : ");
            ens.setSpecialite(scanner.nextLine());

            System.out.println("\n🔄 Enregistrement de l'enseignant...");
            if (repoEns.addEnseignant(ens)) {
                System.out.println("✅ Enseignant enregistré avec succès !");
            } else {
                System.out.println("❌ Échec de l'enregistrement.");
            }

            System.out.println("\n📋 --- Liste des enseignants ---");
            List<Enseignant> liste = repoEns.getAllEnseignants();
            for (Enseignant e : liste) {
                System.out.println("-> ID: " + e.getIdPersonne() + " | " + e.getNom() + " " + e.getPrenom() + " | Spécialité: " + e.getSpecialite());
            }
        }

        scanner.close();
    }
}