package lecturecoordonees.vue;

import lecturecoordonees.model.GradientLabel;
import lecturecoordonees.model.RoundedButton;
import lecturecoordonees.model.RoundedLabel;
import lecturecoordonees.vue.FenetreCarte;
import lecturecoordonees.vue.FenetreLieux;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import static javax.swing.BorderFactory.createEmptyBorder;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.UIManager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 * Cette classe implémente l'interface de la page d'accueil de l'IHM
 *
 * @author Leia
 * @author Emy
 * @author Jordan
 */
public class FenetreAccueil extends JFrame {

    private JMenuBar barreMenu = new JMenuBar();
    private JMenu menu1 = new JMenu("=");
    private JMenuItem marche = new JMenuItem("Marche");
    private JMenuItem velo = new JMenuItem("Vélo");
    private JMenuItem transports = new JMenuItem("Transports en commun");
    private JMenuItem voiture = new JMenuItem("Voiture");
    private JMenuItem perturbations = new JMenuItem("Perturbations");
    private JMenuItem actualites = new JMenuItem("Toutes les actualités");
    private JMenuItem pollution = new JMenuItem("Dispositif pic de pollution");
    private JMenuItem stadium = new JMenuItem("Groupama Stadium : les accès");
    private JMenuItem presquile = new JMenuItem("Presqu'île : les accès");
    private JMenuItem zfe = new JMenuItem("Site ZFE");
    private JMenuItem agence = new JMenuItem("L'Agence des Mobilités");
    private JMenuItem alertes = new JMenuItem("Les alertes");
    private JMenu carte = new JMenu("Carte");
    private JMenu travaux = new JMenu("Travaux");
    private JMenu professionnels = new JMenu("Professionnels");
    private JMenu feteDesLumieres = new JMenu("Fête des Lumières");
    private JMenuItem itemLieux = new JMenuItem("Voir les lieux");
    private JMenuItem itemParcours = new JMenuItem("Créer un parcours");

    private Dimension sizeScreen;

    private ImageIcon imageFond;
    private JButton parcours;
    private GradientLabel lbFete;

    public FenetreAccueil() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        sizeScreen = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        this.setPreferredSize(sizeScreen);

        // Changer la police par défaut pour toute l'IHM
        Font fontParDefaut = new Font("Segoe UI", Font.PLAIN, 16);
        Font fontParDefautBouton = new Font("Segoe UI", Font.BOLD, 16);
        UIManager.put("Label.font", fontParDefaut);
        UIManager.put("Button.font", fontParDefautBouton);
        UIManager.put("Menu.font", fontParDefaut);
        UIManager.put("MenuItem.font", fontParDefaut);
        UIManager.put("TextField.font", fontParDefaut);
        UIManager.put("TextArea.font", fontParDefaut);
        UIManager.put("CheckBox.font", fontParDefaut);
        UIManager.put("RadioButton.font", fontParDefaut);

        initMenu();
        initComposants();
        initEcouteur();

        this.pack();
        this.setVisible(true);
    }

    /**
     * Initialise les composants du menu
     */
    private void initMenu() {

        this.setJMenuBar(barreMenu);
        barreMenu.setBackground(Color.decode("#D44239"));

        barreMenu.add(menu1);
        JMenuItem[] items1 = {marche, velo, transports, voiture, perturbations, actualites, pollution, stadium, presquile, zfe, agence, alertes};
        for (JMenuItem item1 : items1) {
            item1.setForeground(Color.WHITE);
            item1.setBackground(Color.decode("#D44239"));
            menu1.add(item1);
        }

        JMenu[] menus = {menu1, carte, travaux, professionnels, feteDesLumieres};
        for (JMenu menu : menus) {
            menu.setForeground(Color.WHITE);
            menu.setBackground(Color.decode("#D44239"));
            menu.setOpaque(true);
            barreMenu.add(menu);
        }

        JMenu logoAgence = new JMenu();
        Image img = new ImageIcon(getClass().getResource("/imagesMenu/agencemobilites.png")).getImage();
        Image scaledImg = img.getScaledInstance(150, 40, Image.SCALE_SMOOTH);
        logoAgence.setIcon(new ImageIcon(scaledImg));
        barreMenu.add(logoAgence);

        barreMenu.add(Box.createHorizontalGlue()); //placer les rubriques à droite

        barreMenu.add(feteDesLumieres);
        JMenuItem[] items2 = {itemLieux, itemParcours};
        for (JMenuItem item2 : items2) {
            item2.setForeground(Color.WHITE);
            item2.setBackground(Color.decode("#D44239"));
            feteDesLumieres.add(item2);
        }

        barreMenu.add(carte);
        barreMenu.add(travaux);
        barreMenu.add(professionnels);

        JMenu logoMetropole = new JMenu();
        Image img2 = new ImageIcon(getClass().getResource("/imagesMenu/metropole.png")).getImage();
        Image scaledImg2 = img2.getScaledInstance(150, 40, Image.SCALE_SMOOTH);
        logoMetropole.setIcon(new ImageIcon(scaledImg2));
        barreMenu.add(logoMetropole);

        //police
        Font policeMenu = new Font("Segoe UI", Font.BOLD, 16);
        menu1.setFont(policeMenu);
        marche.setFont(policeMenu);
        velo.setFont(policeMenu);
        transports.setFont(policeMenu);
        voiture.setFont(policeMenu);
        perturbations.setFont(policeMenu);
        actualites.setFont(policeMenu);
        pollution.setFont(policeMenu);
        stadium.setFont(policeMenu);
        presquile.setFont(policeMenu);
        zfe.setFont(policeMenu);
        agence.setFont(policeMenu);
        alertes.setFont(policeMenu);
        carte.setFont(policeMenu);
        travaux.setFont(policeMenu);
        professionnels.setFont(policeMenu);
        feteDesLumieres.setFont(policeMenu);
        itemLieux.setFont(policeMenu);
        itemParcours.setFont(policeMenu);

    }

    /**
     * Initialise les composants de la page
     */
    private void initComposants() {

        //image de fond
        imageFond = new ImageIcon(getClass().getResource("/imagesFond/fond.jpg"));
        JPanel topPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(imageFond.getImage(), 0, 0, sizeScreen.width, getHeight(), this);
            }
        };
        topPanel.setPreferredSize(new Dimension(sizeScreen.width, imageFond.getIconHeight()));

        topPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        //label fête des lumières
        lbFete = new GradientLabel("<html>FÊTE DES LUMIÈRES<br>2025</html>");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.fill = GridBagConstraints.VERTICAL;
        gbc.weighty = 1.0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_START;
        topPanel.add(lbFete, gbc);

        //bouton parcours
        parcours = new RoundedButton("Créer un parcours", 25, "D637A9");
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        btnPanel.add(parcours);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.weighty = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.PAGE_END;
        topPanel.add(btnPanel, gbc);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(topPanel, BorderLayout.NORTH);

        //actualités du site
        JPanel informationsPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        informationsPanel.setBackground(Color.WHITE);
        gc.gridx = 0;
        gc.fill = GridBagConstraints.NONE;
        gc.anchor = GridBagConstraints.CENTER;
        gc.insets = new Insets(10, 0, 10, 0);

        //int largeurContenu = Math.min(sizeScreen.width - 300, 800);
        int largeurContenu = sizeScreen.width - 300;

        RoundedLabel info = new RoundedLabel("<html><strong>24H DE L'INSA : ACCÈS À PRIVILÉGIER</strong><br><em>Du 23 au 25 mai 2025</em></html>", 50, Color.decode("#FFBEBB"));
        info.setBackground(Color.decode("#FFBEBB"));
        /*
        //aligne à gauche
        info.setHorizontalAlignment(SwingConstants.LEFT);
        info.setVerticalAlignment(SwingConstants.CENTER);
        */
        info.setPreferredSize(new Dimension(largeurContenu, 200));
        gc.gridy = 0;
        informationsPanel.add(info, gc);

        RoundedLabel info1 = new RoundedLabel("<html><strong>Participez à l'édition 2025 de Mai à vélo</strong><br><em>Du 1 au 31 mai 2025</em></html>", 50, Color.WHITE);
        info1.setPreferredSize(new Dimension(largeurContenu, 200));
        gc.gridy = 1;
        informationsPanel.add(info1, gc);

        RoundedLabel info2 = new RoundedLabel("<html><strong>Mes alertes</strong><br>Des alertes pour rester informé en direct en cas de perturbation du trafic.<br><u>Se connecter à Mes Alertes</u></html>", 50, Color.WHITE);
        info2.setPreferredSize(new Dimension(largeurContenu, 100));
        gc.gridy = 2;
        informationsPanel.add(info2, gc);

        RoundedLabel info3 = new RoundedLabel("<html><strong>Venez rencontrer nos experts</strong><br>Conseils et solutions personnalisés pour vos déplacements au quotidien dans la Métropole de Lyon.<br><u>Découvrir l'agence</u></html>", 50, Color.WHITE);
        info3.setPreferredSize(new Dimension(largeurContenu, 200));
        gc.gridy = 3;
        informationsPanel.add(info3, gc);

        mainPanel.add(informationsPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(0, 20));
        bottomPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        bottomPanel.setBackground(Color.black);

        JLabel auteurs = new JLabel("<html>Réalisé dans le cadre de la SAE 201-202-205 par :<br>Emy PAYET<br>Leia QUILICHINI<br>Jordan AMOUYAL</html>");
        auteurs.setForeground(Color.WHITE);
        bottomPanel.add(auteurs, BorderLayout.CENTER);

        JLabel site = new JLabel("<html>inspiré du site : https://mobilites.grandlyon.com</html>");
        site.setForeground(Color.WHITE);
        bottomPanel.add(site, BorderLayout.NORTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        this.setContentPane(scrollPane);
    }

    /**
     * Initialise les écouteurs
     */
    private void initEcouteur() {
        parcours.addActionListener(new ActionListener() {
            /**
             * Ouvre la FenetreCarte() quand le bouton parcours est cliqué
             */
            public void actionPerformed(ActionEvent e) {
                new FenetreCarte();
                FenetreAccueil.this.dispose();
            }
        });

        itemLieux.addActionListener(new ActionListener() {
            /**
             * Ouvre la FenetreLieux() quand le bouton "voir les lieux" est
             * cliqué
             */
            public void actionPerformed(ActionEvent e) {
                new FenetreLieux();
                FenetreAccueil.this.dispose();
            }
        });

        itemParcours.addActionListener(new ActionListener() {
            /**
             * Ouvre la FenetreCarte() quand le bouton "créer un parcours" du
             * menu est cliqué
             */
            public void actionPerformed(ActionEvent e) {
                new FenetreCarte();
                FenetreAccueil.this.dispose();
            }
        });
    }
}
