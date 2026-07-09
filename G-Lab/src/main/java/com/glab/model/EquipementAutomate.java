package com.glab.model;

public class EquipementAutomate extends Ressource {

    public static final String TYPE = "AUTOMATE";

    private String marque;
    private int nombreIOs;
    private String protocoleReseau;

    public EquipementAutomate(int id, String designation, String emplacement, int quantite,
                              String marque, int nombreIOs, String protocoleReseau) {
        super(id, designation, emplacement, quantite);
        this.marque = marque;
        this.nombreIOs = nombreIOs;
        this.protocoleReseau = protocoleReseau;
    }

    public EquipementAutomate(String designation, String emplacement, int quantite,
                              String marque, int nombreIOs, String protocoleReseau) {
        this(-1, designation, emplacement, quantite, marque, nombreIOs, protocoleReseau);
    }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    public int getNombreIOs() { return nombreIOs; }
    public void setNombreIOs(int nombreIOs) { this.nombreIOs = nombreIOs; }

    public String getProtocoleReseau() { return protocoleReseau; }
    public void setProtocoleReseau(String protocoleReseau) { this.protocoleReseau = protocoleReseau; }

    @Override
    public String getType() {
        return TYPE;
    }

    @Override
    public String descriptionCourte() {
        return "Automate " + marque + " — " + nombreIOs + " I/O — " + protocoleReseau;
    }
}
