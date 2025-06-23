package lecturecoordonees.vue.FenêtresPrincipales;

import lecturecoordonees.vue.FenêtresPrincipales.FenetreAccueil;
import lecturecoordonees.vue.composants.CarteEuc;
import lecturecoordonees.vue.composants.CarteGeo;
import lecturecoordonees.vue.composants.BoutonArrondi;
import lecturecoordonees.vue.composants.TextFieldArrondi;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import lecturecoordonees.algo.Algorithmes;
import lecturecoordonees.algo.GestionnaireDistances;
import lecturecoordonees.core.LectureCoordonnees;
import lecturecoordonees.core.SolutionGlobale;
import lecturecoordonees.model.Fichier;
import lecturecoordonees.model.PointCoordonnee;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 * Cette classe implémente l'interface de la page contenant la carte
 *
 * @author leiaquilichini
 * @author emypayet
 * @author jordanamouyal

 */
public class FenetreCarte extends JFrame {

    //menu
    private final JMenuBar barreMenu = new JMenuBar();
    private final JMenu logoAgence = new JMenu();
    private final JMenu logoMetropole = new JMenu();
    private final JMenu carte = new JMenu("Carte");
    private final JMenu travaux = new JMenu("Travaux");
    private final JMenu professionnels = new JMenu("Professionnels");
    private final JMenu feteDesLumieres = new JMenu("Fête des Lumières");
    private final JMenuItem itemLieux = new JMenuItem("Voir les lieux");
    private final JMenuItem itemDistances = new JMenuItem("Voir les distances");

    private JTextArea affichageResultats;
    private ArrayList<PointCoordonnee> parcoursChoisi;
    //sidebar
    private JPanel sidebar;
    private JTextField adDepart;
    private JButton calculer, choixAlgo, choixFichier, pointsAleatoires;
    private CarteGeo mainContent;
    JLabel labelCoordonnees;
    JPanel panelCoord;

    private final Dimension sizeScreen;
    private JPanel mainPanel;

    private String algoChoisi = null;
    private boolean opt2 = false;
    private boolean opt3 = false;

    /**
     * Constructeur
     */
    public FenetreCarte() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        sizeScreen = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        this.setPreferredSize(sizeScreen);

        initMenu();
        initComposants();
        initEcouteur();

        this.pack();
        // evite que le jtextfield ait le focus automatique au démarrage en mettant le focus sur rien
        this.getRootPane().requestFocusInWindow();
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
        itemDistances.setForeground(Color.WHITE);
        itemDistances.setBackground(Color.decode("#D44239"));
     
        feteDesLumieres.add(itemLieux);
        feteDesLumieres.add(itemDistances);

        Image img2 = new ImageIcon(getClass().getResource("/imagesMenu/metropole.png")).getImage();
        Image scaledImg2 = img2.getScaledInstance(150, 40, Image.SCALE_SMOOTH);
        logoMetropole.setOpaque(true);
        logoMetropole.setBackground(Color.WHITE);
        logoMetropole.setIcon(new ImageIcon(scaledImg2));

        barreMenu.add(Box.createHorizontalGlue());//Pour placer les rubriques à droite

        //  panneau horizontal pour aligner à gauche
        panelCoord = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCoord.setOpaque(false); // transparent pour fond rouge
        panelCoord.setMaximumSize(new Dimension(270, 30));

        labelCoordonnees = new JLabel("Veuillez importer un fichier.");
        labelCoordonnees.setForeground(Color.WHITE);
        labelCoordonnees.setFont(new Font("Segoe UI", Font.BOLD, 16)); 

        panelCoord.add(labelCoordonnees); // ajout du label dans le petit panneau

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
        itemDistances.setFont(new Font("Segoe UI", Font.BOLD, 16));
    }

    /**
     * Initialise les composants de la page
     */
    private void initComposants() {
        mainPanel = new JPanel(new BorderLayout());

        //barre latérale
        sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(300, sizeScreen.height));
        sidebar.setBackground(Color.decode("#D44239"));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        Dimension fieldSize = new Dimension(270, 30);

        adDepart = new TextFieldArrondi("Lieu de départ", 30);
        adDepart.setMaximumSize(new Dimension(270, 45));
        adDepart.setAlignmentX(Component.CENTER_ALIGNMENT);

        calculer = new BoutonArrondi("Partir maintenant", 25, "D44239");
        calculer.setAlignmentX(Component.CENTER_ALIGNMENT);

        pointsAleatoires = new BoutonArrondi("générer des points aléatoires", 25, "D44239");
        pointsAleatoires.setAlignmentX(Component.CENTER_ALIGNMENT);

        choixAlgo = new BoutonArrondi("Choisir l'algorithme", 25, "D44239");
        choixAlgo.setAlignmentX(Component.CENTER_ALIGNMENT);

        affichageResultats = new JTextArea();
        affichageResultats.setEditable(false);
        affichageResultats.setBackground(new Color(0, 0, 0, 0)); // fond transparent
        affichageResultats.setForeground(Color.WHITE);
        affichageResultats.setMaximumSize(new Dimension(270, 190));
        affichageResultats.setLineWrap(true);
        affichageResultats.setWrapStyleWord(true);
        affichageResultats.setAlignmentX(Component.CENTER_ALIGNMENT);
        affichageResultats.setFont(new Font("Segoe UI", Font.BOLD, 16));

        choixFichier = new BoutonArrondi("Importer un fichier", 25, "D44239");
        choixFichier.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));
        sidebar.add(adDepart);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));
        sidebar.add(choixFichier);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(pointsAleatoires);
        sidebar.add(Box.createRigidArea(new Dimension(0, 170)));
        sidebar.add(choixAlgo);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(affichageResultats);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(panelCoord);

        sidebar.add(Box.createRigidArea(new Dimension(0, 60)));
        sidebar.add(calculer);

        JPanel pano = new JPanel();
        pano.setLayout(new FlowLayout());
        JLabel lb = new JLabel("Veuillez importer un fichier ou bien générer des points aléatoirement.");
        pano.add(lb);

        mainPanel.add(pano, BorderLayout.CENTER);
        mainPanel.add(sidebar, BorderLayout.EAST);

        this.setContentPane(mainPanel);
    }

    /**
     * Initialise les écouteurs
     */
    private void initEcouteur() {

        adDepart.addFocusListener(new FocusAdapter() {
            @Override
            /**
             * Réinitialise la zone de texte lorsqu'il reçoit le focus
             */
            public void focusGained(FocusEvent e) {
                if (adDepart.getText().equals("Lieu de départ")) {
                    adDepart.setText(""); //lors de l'ouverture de la page, le focus est donné directement donc "Lieu de départ" n'est jamais affiché
                }
            }

            /**
             * Rétablit le texte par défaut si le champ est vide lorsqu'il perd
             * le focus
             */
            public void focusLoosed(FocusEvent e) {
                if (adDepart.getText().equals("")) {
                    adDepart.setText("Lieu de départ");
                }
            }
        });

        itemLieux.addActionListener(new ActionListener() {
            /**
             * Ouvre la FenetreLieux() quand le bouton "Voir les lieux" du menu
             * est cliqué
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                new FenetreLieux(FenetreCarte.this);
                FenetreCarte.this.dispose();
            }
        });

        itemDistances.addActionListener(new ActionListener() {
            /**
             * Ouvre la FenetreDistances() quand le bouton "Voir les lieux" du
             * menu est cliqué
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                new FenetreDistances(FenetreCarte.this, GestionnaireDistances.getMatriceAdjacence());
                FenetreCarte.this.dispose();
            }
        });

        logoAgence.addMouseListener(new MouseAdapter() {
            /**
             * Ouvre la FenetreAcceuil() quand le logo Agence est cliqué
             */
            @Override
            public void mouseClicked(MouseEvent e) {
                new FenetreAccueil();
                FenetreCarte.this.dispose();
            }
        });

        pointsAleatoires.addActionListener(new ActionListener() {
            @Override
            /**
             * Ouvre la fenêtre de génération de points aléatoires lorsque le
             * bouton est cliqué
             */
            public void actionPerformed(ActionEvent e) {
                FenetreModalePoints fenPoints = new FenetreModalePoints(FenetreCarte.this);
            }
        });

        choixFichier.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser selecteurFichier = new JFileChooser(new File("."));
                int result = selecteurFichier.showOpenDialog(FenetreCarte.this);

                if (result == JFileChooser.APPROVE_OPTION) {
                    File fichierChoisi = selecteurFichier.getSelectedFile();
                    try {
                        Fichier fic = new Fichier();
                        ArrayList<PointCoordonnee> liste = LectureCoordonnees.lectureFichier(fic, fichierChoisi.getAbsolutePath());
                        if (liste.isEmpty()) {
                            throw new IllegalArgumentException("Le fichier ne contient aucun point valide.");
                        }
                        LectureCoordonnees.setListe(liste);                // stocke la nouvelle liste
                        LectureCoordonnees.setType(fic.getEdgeWeightType());// mémorise le type GEO / EUC_2D
                        if (fic.getEdgeWeightType().equalsIgnoreCase("GEO")) {
                            labelCoordonnees.setText("lat : , long : ");
                        } else if (fic.getEdgeWeightType().equalsIgnoreCase("EUC_2D")) {
                            labelCoordonnees.setText("x : , y : ");
                        }
                        GestionnaireDistances.MettreAJourDistance();       //(re)génère la matrice
                        SolutionGlobale.resetParcours(); // Réinitialise les parcours
                        affichageResultats.setText(""); // vide la zone de résultats
                        resetAffichageParDefaut();

                        JOptionPane.showMessageDialog(FenetreCarte.this,
                                "Fichier importé avec succès.\nNombre de points : " + liste.size(),
                                "Succès", JOptionPane.INFORMATION_MESSAGE);

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(FenetreCarte.this,
                                "Erreur lors de la lecture du fichier :\n" + ex.getMessage(),
                                "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        choixAlgo.addActionListener(new ActionListener() {
            @Override
            /**
             * Ouvre la fenêtre de choix d'algorithmes lorsque le bouton est
             * cliqué. Les choix de l'utilisateur sont ensuite stockés dans les
             * variables estDeuxOpt, estTroisOpt, et algoChoisi. Si aucun
             * fichier n'est sélectionné au préalable, une popup de warning
             * s'affiche demandant de sélectionner un fichier.
             */
            public void actionPerformed(ActionEvent e) {
                if ((LectureCoordonnees.GetListe() != null) && !(LectureCoordonnees.GetListe().isEmpty())) {

                    FenetreModaleChoixAlgo fenChoix = new FenetreModaleChoixAlgo(FenetreCarte.this);
                    algoChoisi = fenChoix.getChoix();
                    opt2 = fenChoix.estDeuxOpt();
                    opt3 = fenChoix.estTroisOpt();
                } else {
                    JOptionPane.showMessageDialog(null, "Vous devez d'abord sélectionner un fichier ou générer des points !", "Aucun fichier ou point", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        calculer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (algoChoisi == null || algoChoisi.isEmpty()) {
                    JOptionPane.showMessageDialog(FenetreCarte.this,
                            "Veuillez d'abord sélectionner un algorithme.",
                            "Algorithme manquant", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Exécute l’algorithme choisi
                Algorithmes.ExecuterAlgorithme(algoChoisi);
                parcoursChoisi = null;
                switch (algoChoisi) {
                    case "Insertion":
                        parcoursChoisi = new ArrayList<>(SolutionGlobale.getParcoursInsertion());
                        break;
                    case "Glouton":
                        parcoursChoisi = new ArrayList<>(SolutionGlobale.getParcoursGlouton());
                        break;
                    case "Christofides":
                        parcoursChoisi = new ArrayList<>(SolutionGlobale.getParcoursChristofides());
                        break;
                    case "Aleatoire":
                        parcoursChoisi = new ArrayList<>(SolutionGlobale.getParcoursAleatoire());
                        break;
                    case "ObtenirMeilleurParcours":
                        parcoursChoisi = new ArrayList<>(SolutionGlobale.getMeilleurParcours());
                        break;
                }
                if (parcoursChoisi == null || parcoursChoisi.isEmpty()) {
                    JOptionPane.showMessageDialog(FenetreCarte.this,
                            "Aucun parcours généré.",
                            "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                // Optimisations
                if (opt2) {
                    Algorithmes.twoOpt(parcoursChoisi);
                }
                if (opt3) {
                    Algorithmes.threeOpt(parcoursChoisi);
                }
                // 🔍 Choix d'affichage selon type
                String typeCoord = LectureCoordonnees.getTypeCoordonnee();
                ArrayList<PointCoordonnee> tousLesPoints = LectureCoordonnees.GetListe();
                if (typeCoord.equalsIgnoreCase("EUC_2D")) {
                    afficherNouveauParcoursEuclidien(tousLesPoints, parcoursChoisi);  // Affichage 2D personnalisé
                } else {
                    afficherNouveauParcoursGeo(parcoursChoisi);       // Affichage cartographique
                }
                mettreAJourResultats();
            }
        });
    }

    private void afficherNouveauParcoursGeo(ArrayList<PointCoordonnee> parcours) {
        mainPanel.removeAll(); // Supprime tout (carte précédente + sidebar)
        mainPanel.add(sidebar, BorderLayout.EAST);
        mainContent = new CarteGeo(labelCoordonnees); // Crée un nouveau panneau vide
        mainPanel.add(mainContent, BorderLayout.CENTER);
        mainContent.afficherParcours(parcours); // Affiche les nouvelles données
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void afficherNouveauParcoursEuclidien(ArrayList<PointCoordonnee> liste, ArrayList<PointCoordonnee> parcours) {
        mainPanel.removeAll(); // Supprime carte précédente + sidebar
        mainPanel.add(sidebar, BorderLayout.EAST);

        CarteEuc composant = new CarteEuc(liste, parcours, labelCoordonnees);
        JPanel panneau2D = new JPanel(new FlowLayout());
        panneau2D.add(composant);

        mainPanel.add(panneau2D, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    /**
     * Réinitialise le contenu central du mainPanel en supprimant tout sauf la
     * sidebar, et affiche un message d’attente.
     */
    private void resetAffichageParDefaut() {
        mainPanel.removeAll(); // Supprime tout (y compris ancienne carte)
        mainPanel.add(sidebar, BorderLayout.EAST); // Réattache la sidebar

        JPanel pano = new JPanel(new FlowLayout());
        pano.add(new JLabel("Veuillez sélectionner un algorithme et calculer un parcours."));
        mainPanel.add(pano, BorderLayout.CENTER);

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void mettreAJourResultats() {
        StringBuilder sb = new StringBuilder();

        if (!parcoursChoisi.isEmpty()) {
            double d = GestionnaireDistances.CalculDistanceTotale(parcoursChoisi);
            sb.append("Algorithme actuel : ").append(String.format("%.2f", d)).append("\n");
        }
        sb.append("Distance des autres algorithmes (sans opt)").append("\n");
        if (!SolutionGlobale.getParcoursInsertion().isEmpty()) {
            double d = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getParcoursInsertion());
            sb.append("Insertion : ").append(String.format("%.2f", d)).append("\n");
        }
        if (!SolutionGlobale.getParcoursGlouton().isEmpty()) {
            double d = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getParcoursGlouton());
            sb.append("Glouton : ").append(String.format("%.2f", d)).append("\n");
        }
        if (!SolutionGlobale.getParcoursChristofides().isEmpty()) {
            double d = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getParcoursChristofides());
            sb.append("Christofides : ").append(String.format("%.2f", d)).append("\n");
        }
        if (!SolutionGlobale.getParcoursAleatoire().isEmpty()) {
            double d = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getParcoursAleatoire());
            sb.append("Aléatoire : ").append(String.format("%.2f", d)).append("\n");
        }
        if (!SolutionGlobale.getParcoursOptiAlterneEtRechercheLocale().isEmpty()) {
            double d = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getParcoursOptiAlterneEtRechercheLocale());
            sb.append("Recherche locale : ").append(String.format("%.2f", d)).append("\n");
        }
        if (!SolutionGlobale.getMeilleurParcours().isEmpty()) {
            double d = GestionnaireDistances.CalculDistanceTotale(SolutionGlobale.getMeilleurParcours());
            sb.append("\n→ Meilleur parcours : ").append(String.format("%.2f", d)).append("\n");
        }
        affichageResultats.setText(sb.toString());
    }
}
