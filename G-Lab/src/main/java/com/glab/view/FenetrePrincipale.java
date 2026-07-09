package com.glab.view;

import com.glab.database.RessourceDAO;
import com.glab.model.DocumentationTechnique;
import com.glab.model.EquipementAutomate;
import com.glab.model.EquipementDrone;
import com.glab.model.Ressource;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class FenetrePrincipale extends JFrame {

    private final RessourceDAO dao = new RessourceDAO();
    private final RessourceTableModel tableModel = new RessourceTableModel();
    private final TableRowSorter<RessourceTableModel> sorter = new TableRowSorter<>(tableModel);

    private JTable tableRessources;
    private JTextField champRecherche;
    private JComboBox<String> comboFiltreType;

    private JComboBox<String> comboType;
    private JTextField champDesignation;
    private JTextField champEmplacement;
    private JTextField champQuantite;

    private JLabel labelStr1;
    private JTextField champStr1;
    private JLabel labelStr2;
    private JTextField champStr2;
    private JLabel labelNum1;
    private JTextField champNum1;
    private JLabel labelNum2;
    private JTextField champNum2;

    private JButton boutonAjouter;
    private JButton boutonSupprimer;
    private JButton boutonRafraichir;

    public FenetrePrincipale() {
        super("G-Lab — Gestion du parc matériel du laboratoire");
        initComposants();
        rafraichirTable();
        mettreAJourFormulaire();
    }

    private void initComposants() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 640);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(root);

        root.add(construireBarreRecherche(), BorderLayout.NORTH);
        root.add(construireCentre(),         BorderLayout.CENTER);
        root.add(construireFormulaire(),     BorderLayout.SOUTH);
    }

    private JPanel construireBarreRecherche() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        p.setBorder(new TitledBorder("Filtrage"));

        p.add(new JLabel("Recherche :"));
        champRecherche = new JTextField(20);
        champRecherche.getDocument().addDocumentListener(new SimpleDocListener(this::appliquerFiltre));
        p.add(champRecherche);

        p.add(Box.createHorizontalStrut(20));
        p.add(new JLabel("Type :"));
        comboFiltreType = new JComboBox<>(new String[]{"Tous", "Automate", "Drone", "Documentation"});
        comboFiltreType.addActionListener(e -> appliquerFiltre());
        p.add(comboFiltreType);

        boutonRafraichir = new JButton("Rafraîchir");
        boutonRafraichir.addActionListener(e -> rafraichirTable());
        p.add(Box.createHorizontalStrut(20));
        p.add(boutonRafraichir);

        boutonSupprimer = new JButton("Supprimer la ligne sélectionnée");
        boutonSupprimer.addActionListener(this::onSupprimer);
        p.add(boutonSupprimer);

        return p;
    }

    private JScrollPane construireCentre() {
        tableRessources = new JTable(tableModel);
        tableRessources.setRowSorter(sorter);
        tableRessources.setAutoCreateRowSorter(false);
        tableRessources.setFillsViewportHeight(true);
        tableRessources.setRowHeight(24);
        tableRessources.getTableHeader().setReorderingAllowed(false);
        return new JScrollPane(tableRessources);
    }

    private JPanel construireFormulaire() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(new TitledBorder("Ajouter une ressource"));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;

        int row = 0;

        addLabel(form, "Type",         g, 0, row);
        comboType = new JComboBox<>(new String[]{"Automate", "Drone", "Documentation"});
        comboType.addActionListener(e -> mettreAJourFormulaire());
        addField(form, comboType,      g, 1, row);

        addLabel(form, "Désignation",  g, 2, row);
        champDesignation = new JTextField(15);
        addField(form, champDesignation, g, 3, row);

        addLabel(form, "Emplacement",  g, 4, row);
        champEmplacement = new JTextField(12);
        addField(form, champEmplacement, g, 5, row);

        addLabel(form, "Quantité",     g, 6, row);
        champQuantite = new JTextField(4);
        addField(form, champQuantite,  g, 7, row);

        row++;

        labelStr1 = new JLabel("—");
        champStr1 = new JTextField(12);
        addLabelDynamic(form, labelStr1, g, 0, row);
        addField(form, champStr1, g, 1, row);

        labelStr2 = new JLabel("—");
        champStr2 = new JTextField(12);
        addLabelDynamic(form, labelStr2, g, 2, row);
        addField(form, champStr2, g, 3, row);

        labelNum1 = new JLabel("—");
        champNum1 = new JTextField(6);
        addLabelDynamic(form, labelNum1, g, 4, row);
        addField(form, champNum1, g, 5, row);

        labelNum2 = new JLabel("—");
        champNum2 = new JTextField(6);
        addLabelDynamic(form, labelNum2, g, 6, row);
        addField(form, champNum2, g, 7, row);

        row++;
        g.gridx = 0; g.gridy = row; g.gridwidth = 8;
        boutonAjouter = new JButton("Ajouter à la base");
        boutonAjouter.addActionListener(this::onAjouter);
        form.add(boutonAjouter, g);
        g.gridwidth = 1;

        return form;
    }

    private void addLabel(JPanel host, String text, GridBagConstraints g, int x, int y) {
        g.gridx = x; g.gridy = y;
        host.add(new JLabel(text + " :"), g);
    }

    private void addLabelDynamic(JPanel host, JLabel lbl, GridBagConstraints g, int x, int y) {
        g.gridx = x; g.gridy = y;
        host.add(lbl, g);
    }

    private void addField(JPanel host, JComponent c, GridBagConstraints g, int x, int y) {
        g.gridx = x; g.gridy = y;
        host.add(c, g);
    }

    private void mettreAJourFormulaire() {
        String type = (String) comboType.getSelectedItem();
        if (type == null) return;

        champStr1.setText(""); champStr2.setText("");
        champNum1.setText(""); champNum2.setText("");

        switch (type) {
            case "Automate" -> {
                configurerChamp(labelStr1, champStr1, "Marque",           true);
                configurerChamp(labelStr2, champStr2, "Protocole réseau", true);
                configurerChamp(labelNum1, champNum1, "Nombre I/O",       true);
                configurerChamp(labelNum2, champNum2, "—",                false);
            }
            case "Drone" -> {
                configurerChamp(labelStr1, champStr1, "Type capteur", true);
                configurerChamp(labelStr2, champStr2, "—",            false);
                configurerChamp(labelNum1, champNum1, "Autonomie (min)", true);
                configurerChamp(labelNum2, champNum2, "Masse (kg)",   true);
            }
            case "Documentation" -> {
                configurerChamp(labelStr1, champStr1, "Auteur",       true);
                configurerChamp(labelStr2, champStr2, "Lien PDF",     true);
                configurerChamp(labelNum1, champNum1, "Nombre pages", true);
                configurerChamp(labelNum2, champNum2, "—",            false);
            }
        }
    }

    private void configurerChamp(JLabel label, JTextField field, String texte, boolean actif) {
        label.setText(texte + (actif ? " :" : ""));
        field.setEnabled(actif);
        if (!actif) field.setText("");
    }

    private void onAjouter(ActionEvent evt) {
        try {
            String type = (String) comboType.getSelectedItem();
            String designation = obligatoire(champDesignation.getText(), "Désignation");
            String emplacement = obligatoire(champEmplacement.getText(), "Emplacement");
            int quantite = parseEntierPositif(champQuantite.getText(), "Quantité");

            Ressource nouvelle = switch (type) {
                case "Automate" -> new EquipementAutomate(
                        designation, emplacement, quantite,
                        obligatoire(champStr1.getText(), "Marque"),
                        parseEntierPositif(champNum1.getText(), "Nombre I/O"),
                        obligatoire(champStr2.getText(), "Protocole"));

                case "Drone" -> new EquipementDrone(
                        designation, emplacement, quantite,
                        parseDoublePositif(champNum2.getText(), "Masse"),
                        parseEntierPositif(champNum1.getText(), "Autonomie"),
                        obligatoire(champStr1.getText(), "Type capteur"));

                case "Documentation" -> new DocumentationTechnique(
                        designation, emplacement, quantite,
                        obligatoire(champStr1.getText(), "Auteur"),
                        parseEntierPositif(champNum1.getText(), "Nombre de pages"),
                        obligatoire(champStr2.getText(), "Lien PDF"));

                default -> throw new IllegalStateException("Type inconnu");
            };

            dao.ajouter(nouvelle);
            rafraichirTable();
            viderFormulaire();
            JOptionPane.showMessageDialog(this,
                    "Ressource ajoutée avec succès.",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);

        } catch (SaisieInvalideException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Saisie invalide", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "Erreur lors de l'enregistrement :\n" + ex.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onSupprimer(ActionEvent evt) {
        int viewRow = tableRessources.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(this,
                    "Sélectionnez d'abord une ligne dans le tableau.",
                    "Aucune sélection", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int modelRow = tableRessources.convertRowIndexToModel(viewRow);
        Ressource cible = tableModel.getRessourceAt(modelRow);

        int rep = JOptionPane.showConfirmDialog(this,
                "Supprimer définitivement :\n" + cible + " ?",
                "Confirmation", JOptionPane.YES_NO_OPTION);
        if (rep != JOptionPane.YES_OPTION) return;

        try {
            dao.supprimer(cible.getId());
            rafraichirTable();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "Erreur lors de la suppression :\n" + ex.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viderFormulaire() {
        champDesignation.setText("");
        champEmplacement.setText("");
        champQuantite.setText("");
        champStr1.setText(""); champStr2.setText("");
        champNum1.setText(""); champNum2.setText("");
    }

    private void rafraichirTable() {
        List<Ressource> data = dao.chargerToutesLesRessources();
        tableModel.setRessources(data);
    }

    private void appliquerFiltre() {
        String texte = champRecherche.getText().trim();
        String typeFiltre = (String) comboFiltreType.getSelectedItem();

        RowFilter<RessourceTableModel, Integer> filtreTexte = texte.isEmpty()
                ? null
                : RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(texte), 2, 6);

        RowFilter<RessourceTableModel, Integer> filtreType =
                (typeFiltre == null || "Tous".equals(typeFiltre))
                        ? null
                        : RowFilter.regexFilter("^" + java.util.regex.Pattern.quote(typeFiltre) + "$", 1);

        java.util.List<RowFilter<RessourceTableModel, Integer>> filtres = new java.util.ArrayList<>();
        if (filtreTexte != null) filtres.add(filtreTexte);
        if (filtreType  != null) filtres.add(filtreType);

        sorter.setRowFilter(filtres.isEmpty() ? null : RowFilter.andFilter(filtres));
    }

    private static String obligatoire(String s, String champ) {
        if (s == null || s.trim().isEmpty()) {
            throw new SaisieInvalideException("Le champ « " + champ + " » est obligatoire.");
        }
        return s.trim();
    }

    private static int parseEntierPositif(String s, String champ) {
        try {
            int v = Integer.parseInt(s.trim());
            if (v < 0) throw new SaisieInvalideException("Le champ « " + champ + " » doit être positif.");
            return v;
        } catch (NumberFormatException ex) {
            throw new SaisieInvalideException("Le champ « " + champ + " » doit être un entier valide.");
        }
    }

    private static double parseDoublePositif(String s, String champ) {
        try {
            double v = Double.parseDouble(s.trim().replace(',', '.'));
            if (v < 0) throw new SaisieInvalideException("Le champ « " + champ + " » doit être positif.");
            return v;
        } catch (NumberFormatException ex) {
            throw new SaisieInvalideException("Le champ « " + champ + " » doit être un nombre valide.");
        }
    }

    private static class SaisieInvalideException extends RuntimeException {
        SaisieInvalideException(String msg) { super(msg); }
    }

    private static class SimpleDocListener implements javax.swing.event.DocumentListener {
        private final Runnable action;
        SimpleDocListener(Runnable action) { this.action = action; }
        @Override public void insertUpdate(javax.swing.event.DocumentEvent e)  { action.run(); }
        @Override public void removeUpdate(javax.swing.event.DocumentEvent e)  { action.run(); }
        @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { action.run(); }
    }
}
