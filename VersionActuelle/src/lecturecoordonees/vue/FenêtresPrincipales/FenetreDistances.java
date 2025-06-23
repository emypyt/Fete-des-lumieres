/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.vue.FenêtresPrincipales;

import lecturecoordonees.vue.FenêtresPrincipales.FenetreAccueil;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Cette classe implémente l'interface de la page contenant les distances 
 * entre tous les points
 * @author emypayet
 */
public class FenetreDistances extends JFrame {

    //menu
    private final JMenuBar barreMenu = new JMenuBar();
    private final JMenu logoAgence = new JMenu();
    private final JMenu logoMetropole = new JMenu();
    private final JMenu carte = new JMenu("Carte");
    private final JMenu travaux = new JMenu("Travaux");
    private final JMenu professionnels = new JMenu("Professionnels");
    private final JMenu feteDesLumieres = new JMenu("Fête des Lumières");
    private final JMenuItem itemLieux = new JMenuItem("Voir les lieux");
    private final JMenuItem itemParcours = new JMenuItem("Créer un parcours");

    //tableau
    private JTable tableMatrice;
    private JLabel titre;
    private JScrollPane scrollPane;
    private JPanel panneauGlobal;

    //matrice
    private ArrayList<ArrayList<Double>> matrice;

    //autres
    private final Dimension sizeScreen;
    private JFrame fenetreParente;

    public FenetreDistances(JFrame fenetreParente, ArrayList<ArrayList<Double>> matrice) {
        super("matrice d'adjacence");
        this.matrice = matrice;
        this.fenetreParente = fenetreParente;
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        sizeScreen = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        this.setPreferredSize(sizeScreen);
        initMenu();
        initComposants();
        initEcouteurs();
        this.pack();
        this.setVisible(true);
    }

    /**
     * Initialise les composants du menu
     */
    private void initMenu() {
        this.setJMenuBar(barreMenu);
        barreMenu.setBackground(Color.decode("#D44239"));

        Image img = new ImageIcon(getClass().getResource("/imagesMenu/agencemobilites.png")).getImage();
        Image scaledImg = img.getScaledInstance(150, 40, Image.SCALE_SMOOTH);
        logoAgence.setOpaque(true);
        logoAgence.setBackground(Color.WHITE);
        logoAgence.setIcon(new ImageIcon(scaledImg));
        barreMenu.add(logoAgence);

        barreMenu.add(feteDesLumieres);
        itemLieux.setForeground(Color.WHITE);
        itemLieux.setBackground(Color.decode("#D44239"));
        feteDesLumieres.add(itemLieux);
        itemParcours.setForeground(Color.WHITE);
        itemParcours.setBackground(Color.decode("#D44239"));
        feteDesLumieres.add(itemParcours);

        Image img2 = new ImageIcon(getClass().getResource("/imagesMenu/metropole.png")).getImage();
        Image scaledImg2 = img2.getScaledInstance(150, 40, Image.SCALE_SMOOTH);
        logoMetropole.setOpaque(true);
        logoMetropole.setBackground(Color.WHITE);
        logoMetropole.setIcon(new ImageIcon(scaledImg2));

        barreMenu.add(Box.createHorizontalGlue()); //pour placer les rubriques à droite

        JMenu[] menus = {feteDesLumieres, carte, travaux, professionnels, logoMetropole};
        for (JMenu menu : menus) {
            menu.setForeground(Color.WHITE);
            barreMenu.add(menu);
        }

        //police
        Font policeMenu = new Font("Segoe UI", Font.BOLD, 16);
        carte.setFont(policeMenu);
        travaux.setFont(policeMenu);
        professionnels.setFont(policeMenu);
        feteDesLumieres.setFont(policeMenu);
        itemLieux.setFont(policeMenu);
        itemParcours.setFont(policeMenu);
    }

    /**
     * Initialise les composants de la fenêtre
     */
    private void initComposants() {
        titre = new JLabel("Distances", JLabel.CENTER);
        panneauGlobal = new JPanel(new BorderLayout());
        panneauGlobal.setBorder(new EmptyBorder(20, 20, 20, 20));
        int taille = matrice.size();

        //aucune distance
        if (taille == 0) {
            JLabel message = new JLabel("Aucune distance à afficher", JLabel.CENTER);
            this.getContentPane().add(message, BorderLayout.CENTER);
            return;
        }

        // Conversion de la matrice en Object[][]
        Object[][] distances = new Object[taille][taille + 1];
        for (int i = 0; i < taille; i++) {
            distances[i][0] = "" + (i + 1);
            for (int j = 0; j < taille; j++) {
                double valeur = matrice.get(i).get(j);
                distances[i][j + 1] = String.format("%.2f", valeur);  //Les valeurs sont arrondis à 2 decimales 
            }
        }

        //noms des colonnes en string
        String[] nomColonnes = new String[taille + 1];
        nomColonnes[0] = "Points";
        for (int i = 0; i < taille; i++) {
            nomColonnes[i + 1] = "" + (i + 1);
        }

        tableMatrice = new JTable(distances, nomColonnes);
        tableMatrice.setEnabled(false);
        // Centrer le texte
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        int colMinLargeur = 60;
        for (int i = 0; i < tableMatrice.getColumnCount(); i++) {
            tableMatrice.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            tableMatrice.getColumnModel().getColumn(i).setMinWidth(colMinLargeur);
        }

        scrollPane = new JScrollPane(tableMatrice);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        tableMatrice.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); //Empêche les colonnes de se compresser automatiquement

        panneauGlobal.add(scrollPane, BorderLayout.CENTER);

        this.getContentPane().add(titre, BorderLayout.NORTH);
        this.getContentPane().add(panneauGlobal, BorderLayout.CENTER);
    }

    /**
     * Initialise les écouteurs
     */
    private void initEcouteurs() {

        itemLieux.addActionListener(new ActionListener() {
            /**
             * Ouvre la FenetreLieux() quand le bouton "Voir les lieux" du menu
             * est cliqué
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                FenetreLieux fenetre = new FenetreLieux(FenetreDistances.this.fenetreParente);
                fenetre.setAlwaysOnTop(true); // Force à passer devant
                fenetre.toFront();            // Place au premier plan
                fenetre.requestFocus();       // Donne le focus
                FenetreDistances.this.dispose();
            }
        });

        itemParcours.addActionListener(new ActionListener() {
            /**
             * Ouvre la FenetreCarte() quand le bouton "Créer un parcours" du
             * menu est cliqué
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                FenetreDistances.this.dispose(); // Ferme la fenêtre actuelle
            }
        });

        logoAgence.addMouseListener(new MouseAdapter() {
            /**
             * Ouvre la FenetreAcceuil() quand le logo Agence est cliqué
             */
            @Override
            public void mouseClicked(MouseEvent e) {
                new FenetreAccueil();
                FenetreDistances.this.dispose();
            }
        });

        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (fenetreParente != null) {
                    fenetreParente.setVisible(true);
                }
            }
        });

    }

}
