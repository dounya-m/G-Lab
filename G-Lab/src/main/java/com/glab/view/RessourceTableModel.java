package com.glab.view;

import com.glab.model.DocumentationTechnique;
import com.glab.model.EquipementAutomate;
import com.glab.model.EquipementDrone;
import com.glab.model.Ressource;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class RessourceTableModel extends AbstractTableModel {

    private static final String[] COLONNES = {
            "ID", "Type", "Désignation", "Emplacement", "Quantité", "État", "Détails"
    };

    private final List<Ressource> ressources = new ArrayList<>();

    public void setRessources(List<Ressource> nouvelles) {
        ressources.clear();
        ressources.addAll(nouvelles);
        fireTableDataChanged();
    }

    public Ressource getRessourceAt(int row) {
        return ressources.get(row);
    }

    @Override public int getRowCount()    { return ressources.size(); }
    @Override public int getColumnCount() { return COLONNES.length; }
    @Override public String getColumnName(int col) { return COLONNES[col]; }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0, 4 -> Integer.class;
            default   -> String.class;
        };
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    @Override
    public Object getValueAt(int row, int col) {
        Ressource r = ressources.get(row);
        return switch (col) {
            case 0 -> r.getId();
            case 1 -> libelleType(r);
            case 2 -> r.getDesignation();
            case 3 -> r.getEmplacement();
            case 4 -> r.getQuantite();
            case 5 -> r.diagnostic();
            case 6 -> r.descriptionCourte();
            default -> "";
        };
    }

    private String libelleType(Ressource r) {
        if (r instanceof EquipementAutomate)      return "Automate";
        if (r instanceof EquipementDrone)         return "Drone";
        if (r instanceof DocumentationTechnique)  return "Documentation";
        return r.getType();
    }
}
