package com.glab.model;

public class EquipementDrone extends Ressource {

    public static final String TYPE = "DRONE";

    private double masse;
    private int autonomieMinutes;
    private String typeCapteur;

    public EquipementDrone(int id, String designation, String emplacement, int quantite,
                           double masse, int autonomieMinutes, String typeCapteur) {
        super(id, designation, emplacement, quantite);
        this.masse = masse;
        this.autonomieMinutes = autonomieMinutes;
        this.typeCapteur = typeCapteur;
    }

    public EquipementDrone(String designation, String emplacement, int quantite,
                           double masse, int autonomieMinutes, String typeCapteur) {
        this(-1, designation, emplacement, quantite, masse, autonomieMinutes, typeCapteur);
    }

    public double getMasse() { return masse; }
    public void setMasse(double masse) { this.masse = masse; }

    public int getAutonomieMinutes() { return autonomieMinutes; }
    public void setAutonomieMinutes(int autonomieMinutes) { this.autonomieMinutes = autonomieMinutes; }

    public String getTypeCapteur() { return typeCapteur; }
    public void setTypeCapteur(String typeCapteur) { this.typeCapteur = typeCapteur; }

    @Override
    public String getType() {
        return TYPE;
    }

    @Override
    public String descriptionCourte() {
        return "Drone " + typeCapteur + " — " + masse + " kg — " + autonomieMinutes + " min";
    }
}
