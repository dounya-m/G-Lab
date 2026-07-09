package com.glab.database;

import com.glab.model.DocumentationTechnique;
import com.glab.model.EquipementAutomate;
import com.glab.model.EquipementDrone;
import com.glab.model.Ressource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RessourceDAO {

    public void ajouter(Ressource r) {
        if (r instanceof EquipementAutomate a) {
            ajouterAutomate(a);
        } else if (r instanceof EquipementDrone d) {
            ajouterDrone(d);
        } else if (r instanceof DocumentationTechnique doc) {
            ajouterDocumentation(doc);
        } else {
            throw new IllegalArgumentException("Type de ressource inconnu : " + r.getClass());
        }
    }

    public void ajouterAutomate(EquipementAutomate a) {
        String sql = "INSERT INTO ressources(type, designation, emplacement, quantite, "
                + "attr_str1, attr_str2, attr_num1) VALUES('AUTOMATE', ?, ?, ?, ?, ?, ?);";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getDesignation());
            ps.setString(2, a.getEmplacement());
            ps.setInt(3, a.getQuantite());
            ps.setString(4, a.getMarque());
            ps.setString(5, a.getProtocoleReseau());
            ps.setInt(6, a.getNombreIOs());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Impossible d'enregistrer l'automate : " + e.getMessage(), e);
        }
    }

    public void ajouterDrone(EquipementDrone d) {
        String sql = "INSERT INTO ressources(type, designation, emplacement, quantite, "
                + "attr_str1, attr_num1, attr_num2) VALUES('DRONE', ?, ?, ?, ?, ?, ?);";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getDesignation());
            ps.setString(2, d.getEmplacement());
            ps.setInt(3, d.getQuantite());
            ps.setString(4, d.getTypeCapteur());
            ps.setInt(5, d.getAutonomieMinutes());
            ps.setDouble(6, d.getMasse());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Impossible d'enregistrer le drone : " + e.getMessage(), e);
        }
    }

    public void ajouterDocumentation(DocumentationTechnique doc) {
        String sql = "INSERT INTO ressources(type, designation, emplacement, quantite, "
                + "attr_str1, attr_str2, attr_num1) VALUES('DOCUMENTATION', ?, ?, ?, ?, ?, ?);";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, doc.getDesignation());
            ps.setString(2, doc.getEmplacement());
            ps.setInt(3, doc.getQuantite());
            ps.setString(4, doc.getAuteur());
            ps.setString(5, doc.getLienPdf());
            ps.setInt(6, doc.getNombrePages());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Impossible d'enregistrer la documentation : " + e.getMessage(), e);
        }
    }

    public List<Ressource> chargerToutesLesRessources() {
        List<Ressource> liste = new ArrayList<>();
        String sql = "SELECT * FROM ressources ORDER BY id ASC;";
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Ressource r = mapRow(rs);
                if (r != null) liste.add(r);
            }
        } catch (SQLException e) {
            System.err.println("Erreur de chargement : " + e.getMessage());
        }
        return liste;
    }

    private Ressource mapRow(ResultSet rs) throws SQLException {
        int id           = rs.getInt("id");
        String type      = rs.getString("type");
        String des       = rs.getString("designation");
        String emp       = rs.getString("emplacement");
        int qte          = rs.getInt("quantite");
        String attrStr1  = rs.getString("attr_str1");
        String attrStr2  = rs.getString("attr_str2");
        int attrNum1     = rs.getInt("attr_num1");
        double attrNum2  = rs.getDouble("attr_num2");

        return switch (type) {
            case "AUTOMATE" -> new EquipementAutomate(id, des, emp, qte,
                    attrStr1 /*marque*/, attrNum1 /*ios*/, attrStr2 /*protocole*/);

            case "DRONE" -> new EquipementDrone(id, des, emp, qte,
                    attrNum2 /*masse*/, attrNum1 /*autonomie*/, attrStr1 /*capteur*/);

            case "DOCUMENTATION" -> new DocumentationTechnique(id, des, emp, qte,
                    attrStr1 /*auteur*/, attrNum1 /*pages*/, attrStr2 /*lien*/);

            default -> null;
        };
    }

    public void supprimer(int id) {
        String sql = "DELETE FROM ressources WHERE id = ?;";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Impossible de supprimer la ressource : " + e.getMessage(), e);
        }
    }
}
