package lecturecoordonees.vue.FenêtresPrincipales;

import lecturecoordonees.vue.composants.LabelGradient;
import lecturecoordonees.vue.composants.BoutonArrondi;
import lecturecoordonees.vue.composants.LabelArrondi;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.UIManager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 * Cette classe implémente l'interface de la page d'accueil de l'IHM
 *
 * @author leiaquilichini
 * @author emypayet
 */
public class FenetreAccueil extends JFrame {

    //menu
    private final JMenuBar barreMenu = new JMenuBar();
    private final JMenu logoAgence = new JMenu();
    private final JMenu logoMetropole = new JMenu();
    private final JMenu menu1 = new JMenu("=");
    private final JMenuItem marche = new JMenuItem("Marche");
    private final JMenuItem velo = new JMenuItem("Vélo");
    private final JMenuItem transports = new JMenuItem("Transports en commun");
    private final JMenuItem voiture = new JMenuItem("Voiture");
    private final JMenuItem perturbations = new JMenuItem("Perturbations");
    private final JMenuItem actualites = new JMenuItem("Toutes les actualités");
    private final JMenuItem pollution = new JMenuItem("Dispositif pic de pollution");
    private final JMenuItem stadium = new JMenuItem("Groupama Stadium : les accès");
    private final JMenuItem presquile = new JMenuItem("Presqu'île : les accès");
    private final JMenuItem zfe = new JMenuItem("Site ZFE");
    private final JMenuItem agence = new JMenuItem("L'Agence des Mobilités");
    private final JMenuItem alertes = new JMenuItem("Les alertes");
    private final JMenu carte = new JMenu("Carte");
    private final JMenu travaux = new JMenu("Travaux");
    private final JMenu professionnels = new JMenu("Professionnels");
    private final JMenu feteDesLumieres = new JMenu("Fête des Lumières");
    private final JMenuItem itemLieux = new JMenuItem("Voir les lieux");
    private final JMenuItem itemParcours = new JMenuItem("Créer un parcours");

    private final Dimension sizeScreen;

    //header
    private ImageIcon imageFond;
    private JButton parcours;
    private LabelGradient lbFete;

    /**
     * Constructeur
     */
    public FenetreAccueil() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        sizeScreen = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        this.setPreferredSize(sizeScreen);

        // Changer la police par défaut pour toute l'IHM
        Font fontParDefaut = new Font("Segoe UI", Font.PLAIN, 20);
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
        JMenuItem[] items = {marche, velo, transports, voiture, perturbations, actualites, pollution, stadium, presquile, zfe, agence, alertes};
        for (JMenuItem i : items) {
            i.setForeground(Color.WHITE);
            i.setBackground(Color.decode("#D44239"));
            menu1.add(i);
        }

        Image img = new ImageIcon(getClass().getResource("/imagesMenu/agencemobilites.png")).getImage();
        Image scaledImg = img.getScaledInstance(150, 40, Image.SCALE_SMOOTH);
        logoAgence.setOpaque(true);
        logoAgence.setBackground(Color.WHITE);
        logoAgence.setIcon(new ImageIcon(scaledImg));

        JMenuItem[] itemmsFete = {itemLieux, itemParcours};
        for (JMenuItem item : itemmsFete) {
            item.setForeground(Color.WHITE);
            item.setBackground(Color.decode("#D44239"));
            feteDesLumieres.add(item);
        }

        Image img2 = new ImageIcon(getClass().getResource("/imagesMenu/metropole.png")).getImage();
        Image scaledImg2 = img2.getScaledInstance(150, 40, Image.SCALE_SMOOTH);
        logoMetropole.setOpaque(true);
        logoMetropole.setBackground(Color.WHITE);
        logoMetropole.setIcon(new ImageIcon(scaledImg2));

        JMenu[] menusGauche = {menu1, logoAgence};
        for (JMenu m : menusGauche) {
            m.setForeground(Color.WHITE);
            barreMenu.add(m);
        }

        barreMenu.add(Box.createHorizontalGlue());//placer les rubriques à droite

        JMenu[] menusDroite = {feteDesLumieres, carte, travaux, professionnels, logoMetropole};
        for (JMenu m : menusDroite) {
            m.setForeground(Color.WHITE);
            barreMenu.add(m);
        }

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

        //label "fête des lumières"
        lbFete = new LabelGradient("<html>FÊTE DES LUMIÈRES<br>2025</html>");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.fill = GridBagConstraints.VERTICAL;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.LINE_START;
        topPanel.add(lbFete, gbc);

        //bouton parcours
        parcours = new BoutonArrondi("Créer un parcours", 25, "D637A9");
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        btnPanel.add(parcours);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 1;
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

        int largeurContenu = sizeScreen.width - 300;

        String html0 = "<html><strong>24H DE L'INSA : ACCÈS À PRIVILÉGIER</strong><br><em>Du 23 au 25 mai 2025</em></html>";
        LabelArrondi info0 = createInfoLabel("/imagesAccueil/insa.jpg", html0, Color.decode("#FFBEBB"), largeurContenu);
        gc.gridy = 0;
        informationsPanel.add(info0, gc);

        String html1 = "<html><strong>Participez à l'édition 2025 de Mai à vélo</strong><br><em>Du 1 au 31 mai 2025</em></html>";
        LabelArrondi info1 = createInfoLabel("/imagesAccueil/velo.png", html1, Color.WHITE, largeurContenu);
        gc.gridy = 1;
        informationsPanel.add(info1, gc);

        String html2 = "<html><strong>Mes alertes</strong><br>Des alertes pour rester informé en direct en cas de perturbation du trafic.<br><u>Se connecter à Mes Alertes</u></html>";
        LabelArrondi info2 = createInfoLabel("/imagesAccueil/alertes.png", html2, Color.WHITE, largeurContenu);
        gc.gridy = 2;
        informationsPanel.add(info2, gc);

        String html3 = "<html><strong>Venez rencontrer nos experts</strong><br>Conseils et solutions personnalisés pour vos déplacements au quotidien dans la Métropole de Lyon.<br><u>Découvrir l'agence</u></html>";
        LabelArrondi info3 = createInfoLabel("/imagesAccueil/agence.png", html3, Color.WHITE, largeurContenu);
        gc.gridy = 3;
        informationsPanel.add(info3, gc);

        mainPanel.add(informationsPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(new EmptyBorder(20, 20, 40, 20));
        bottomPanel.setBackground(Color.black);

        JLabel auteurs = new JLabel("<html>Réalisé dans le cadre de la SAE 201-202-205 par :<br>Emy PAYET<br>Leia QUILICHINI<br>Jordan AMOUYAL</html>");
        auteurs.setForeground(Color.WHITE);
        bottomPanel.add(auteurs, BorderLayout.CENTER);

        JLabel site = new JLabel("<html>inspiré du site : https://mobilites.grandlyon.com</html>");
        site.setForeground(Color.WHITE);
        bottomPanel.add(site, BorderLayout.NORTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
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
                new FenetreLieux(FenetreAccueil.this);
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

    private LabelArrondi createInfoLabel(String imagePath, String htmlText, Color bgColor, int largeurContenu) {
        URL imageUrl = getClass().getResource(imagePath);
        ImageIcon icon = new ImageIcon(imageUrl.getPath());
        Image scaledImg = icon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);

        JLabel imageLabel = new JLabel(scaledIcon);
        JLabel textLabel = new JLabel(htmlText);
        textLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setMinimumSize(new Dimension(300, 600));
        contentPanel.setOpaque(false);
        contentPanel.add(imageLabel, BorderLayout.WEST);
        contentPanel.add(textLabel, BorderLayout.CENTER);

        JPanel paddedPanel = new JPanel(new BorderLayout());
        paddedPanel.setOpaque(false);
        paddedPanel.setBorder(BorderFactory.createEmptyBorder(0, 350, 0, 0));
        paddedPanel.add(contentPanel, BorderLayout.CENTER);

        LabelArrondi label = new LabelArrondi("", 50, bgColor);
        label.setLayout(new BorderLayout());
        label.add(paddedPanel, BorderLayout.CENTER);
        label.setPreferredSize(new Dimension(largeurContenu, 270));
        label.setBackground(bgColor);
        label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        return label;
    }
}
