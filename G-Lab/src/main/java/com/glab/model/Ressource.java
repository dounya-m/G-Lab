package com.glab.model;

public abstract class Ressource {

    protected int id;
    protected String designation;
    protected String emplacement;
    protected int quantite;

    protected Ressource(int id, String designation, String emplacement, int quantite) {
        this.id = id;
        this.designation = designation;
        this.emplacement = emplacement;
        this.quantite = quantite;
    }

    protected Ressource(String designation, String emplacement, int quantite) {
        this(-1, designation, emplacement, quantite);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getEmplacement() { return emplacement; }
    public void setEmplacement(String emplacement) { this.emplacement = emplacement; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public abstract String getType();

    public String diagnostic() {
        if (quantite <= 0) return "Rupture de stock";
        if (quantite < 3)  return "Stock critique";
        return "Stock nominal";
    }

    public abstract String descriptionCourte();

    @Override
    public String toString() {
        return "[" + getType() + "] " + designation + " @ " + emplacement + " (x" + quantite + ")";
    }
}
