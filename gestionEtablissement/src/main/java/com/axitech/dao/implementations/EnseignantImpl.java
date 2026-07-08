package com.axitech.dao.implementations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.axitech.dao.db.DataBase;
import com.axitech.dao.entities.Enseignant;
import com.axitech.dao.interfaces.IEnseignant;

public class EnseignantImpl implements IEnseignant {

    // Style du prof : Initialisation globale de la connexion en haut de la classe
    private DataBase db = new DataBase();
    private Connection connection = db.getConnection();

    @Override
    public boolean addEnseignant(Enseignant enseignant) {
        String sqlPersonne = "INSERT INTO personne (nom, prenom, email) VALUES (?, ?, ?)";
        String sqlEnseignant = "INSERT INTO enseignant (idPersonne, specialite, dateEmboche) VALUES (?, ?, ?)";
        
        try {
            // Désactiver le commit automatique pour l'exécuter sous forme de transaction unique
            connection.setAutoCommit(false);

            // 1. Insertion dans la table personne
            PreparedStatement preparedStatementP = connection.prepareStatement(sqlPersonne, Statement.RETURN_GENERATED_KEYS);
            preparedStatementP.setString(1, enseignant.getNom());
            preparedStatementP.setString(2, enseignant.getPrenom());
            preparedStatementP.setString(3, enseignant.getEmail());
            preparedStatementP.executeUpdate();

            // Récupération de l'idPersonne généré par l'AUTO_INCREMENT
            ResultSet rs = preparedStatementP.getGeneratedKeys();
            int idGenere = 0;
            if (rs.next()) {
                idGenere = rs.getInt(1);
            }

            // 2. Insertion dans la table enseignant avec l'ID récupéré
            PreparedStatement preparedStatementE = connection.prepareStatement(sqlEnseignant);
            preparedStatementE.setInt(1, idGenere);
            preparedStatementE.setString(2, enseignant.getSpecialite());
            preparedStatementE.setDate(3, new java.sql.Date(System.currentTimeMillis())); // Date du jour
            
            int rows = preparedStatementE.executeUpdate();
            
            // Si tout s'est bien passé, on valide la transaction
            connection.commit();
            System.out.println("Enseignant saved successfully.");
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            try { 
                if (connection != null) connection.rollback(); 
            } catch (SQLException ex) { 
                ex.printStackTrace(); 
            }
            return false;
        }
    }

    @Override
    public List<Enseignant> getAllEnseignants() {
        List<Enseignant> enseignants = new ArrayList<>();
        String sql = "SELECT p.*, e.specialite, e.dateEmboche FROM enseignant e JOIN personne p ON e.idPersonne = p.idPersonne";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Enseignant e = new Enseignant();
                e.setIdPersonne(rs.getInt("idPersonne"));
                e.setNom(rs.getString("nom"));
                e.setPrenom(rs.getString("prenom"));
                e.setEmail(rs.getString("email"));
                e.setSpecialite(rs.getString("specialite"));
                enseignants.add(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return enseignants;
    }
}