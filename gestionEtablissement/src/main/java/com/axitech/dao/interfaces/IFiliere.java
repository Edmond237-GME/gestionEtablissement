package com.axitech.dao.interfaces;

import com.axitech.dao.entities.Filiere;
import java.util.List;

public interface IFiliere {
    // Ajouter une nouvelle filière
    boolean addFiliere(Filiere filiere);
    
    // Récupérer toutes les filières
    List<Filiere> getAllFilieres();
    
    // Supprimer une filière par son ID
    boolean deleteFiliere(int idFiliere);
}