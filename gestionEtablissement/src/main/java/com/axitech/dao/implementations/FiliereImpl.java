package com.axitech.dao.implementations;

import com.axitech.dao.db.DataBase;
import com.axitech.dao.entities.Filiere;
import com.axitech.dao.interfaces.IFiliere;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FiliereImpl implements IFiliere {

    @Override
    public boolean addFiliere(Filiere filiere) {
        String sql = "INSERT INTO filiere (nomFiliere) VALUES (?)";
        try {
            DataBase db = new DataBase();
            Connection conn = db.getConnection();
            
            PreparedStatement pstm = conn.prepareStatement(sql);
            pstm.setString(1, filiere.getLibelle());
            
            int rows = pstm.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Filiere> getAllFilieres() {
        List<Filiere> filieres = new ArrayList<>();
        String sql = "SELECT * FROM filiere";
        try {
            DataBase db = new DataBase();
            Connection conn = db.getConnection();
            
            PreparedStatement pstm = conn.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();
            
            while (rs.next()) {
                Filiere f = new Filiere();
                f.setIdFiliere(rs.getInt("idFiliere"));
                f.setLibelle(rs.getString("nomFiliere"));
                f.setCode(""); 
                filieres.add(f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return filieres;
    }

    @Override
    public boolean deleteFiliere(int idFiliere) {
        String sql = "DELETE FROM filiere WHERE idFiliere = ?";
        try {
            DataBase db = new DataBase();
            Connection conn = db.getConnection();
            
            PreparedStatement pstm = conn.prepareStatement(sql);
            pstm.setInt(1, idFiliere);
            
            int rows = pstm.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}