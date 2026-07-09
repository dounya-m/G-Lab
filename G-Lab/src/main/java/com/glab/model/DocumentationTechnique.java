package com.glab.model;

public class DocumentationTechnique extends Ressource {

    public static final String TYPE = "DOCUMENTATION";

    private String auteur;
    private int nombrePages;
    private String lienPdf;

    public DocumentationTechnique(int id, String designation, String emplacement, int quantite,
                                  String auteur, int nombrePages, String lienPdf) {
        super(id, designation, emplacement, quantite);
        this.auteur = auteur;
        this.nombrePages = nombrePages;
        this.lienPdf = lienPdf;
    }

    public DocumentationTechnique(String designation, String emplacement, int quantite,
                                  String auteur, int nombrePages, String lienPdf) {
        this(-1, designation, emplacement, quantite, auteur, nombrePages, lienPdf);
    }

    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }

    public int getNombrePages() { return nombrePages; }
    public void setNombrePages(int nombrePages) { this.nombrePages = nombrePages; }

    public String getLienPdf() { return lienPdf; }
    public void setLienPdf(String lienPdf) { this.lienPdf = lienPdf; }

    @Override
    public String getType() {
        return TYPE;
    }

    @Override
    public String descriptionCourte() {
        return "Doc " + auteur + " — " + nombrePages + " p — " + lienPdf;
    }
}
