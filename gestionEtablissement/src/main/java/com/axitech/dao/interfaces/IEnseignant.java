package com.axitech.dao.interfaces;

import com.axitech.dao.entities.Enseignant;
import java.util.List;

public interface IEnseignant {
    boolean addEnseignant(Enseignant enseignant);
    List<Enseignant> getAllEnseignants();
}