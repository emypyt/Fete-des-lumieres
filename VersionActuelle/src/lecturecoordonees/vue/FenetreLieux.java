package lecturecoordonees.vue;


import lecturecoordonees.vue.FenetreCarte;
import lecturecoordonees.vue.FenetreAccueil;
import lecturecoordonees.model.RoundedButton;
import javax.swing.JFrame;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Cette classe implémente l'interface de la page contenant la liste des lieux
 *
 * @author Leia
 * @author Emy
 * @author Jordan
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class FenetreLieux extends JFrame {

    private JMenuBar barreMenu = new JMenuBar();
    private JMenuItem logoMenu;
    private JMenu carte = new JMenu("Carte");
    private JMenu travaux = new JMenu("Travaux");
    private JMenu professionnels = new JMenu("Professionnels");
    private JMenu feteDesLumieres = new JMenu("Fête des Lumières");
    private JMenuItem itemParcours = new JMenuItem("Créer un parcours");

    private ImageIcon imageFond;
    private JButton parcours, genererPoints;

    private Dimension sizeScreen;

    public FenetreLieux() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        sizeScreen = Toolkit.getDefaultToolkit().getScreenSize();
        setPreferredSize(sizeScreen);

        initMenu();

        imageFond = new ImageIcon(getClass().getResource("/imagesFond/fondLieux.jpeg"));
        JPanel content = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(imageFond.getImage(), 0, 0, sizeScreen.width, imageFond.getImage().getHeight(null), this);
            }
        };
        content.setLayout(null);
        this.setContentPane(content);

        // Conteneur vertical
        content.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();

        content.setBackground(Color.WHITE);
        content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Liste des lieux
        ArrayList<LieuFete> lieux = new ArrayList<>();
        lieux.add(new LieuFete("Place des Terreaux", "Un spectacle lumière emblématique chaque année.", getClass().getResource("/imagesCartes/terreaux.jpg")));
        lieux.add(new LieuFete("Cathédrale Saint-Jean", "Animations lumineuses projetées sur la façade.", getClass().getResource("/imagesCartes/saintJean.jpeg")));
        lieux.add(new LieuFete("Parc de la Tête d'Or", "Balade féérique au milieu des installations.", getClass().getResource("/imagesCartes/parcTeteDor.jpg")));
        lieux.add(new LieuFete("Place Bellecour", "Installations monumentales et grande roue illuminée.", getClass().getResource("/imagesCartes/bellecour.jpg")));
        lieux.add(new LieuFete("Hôtel de Ville", "Jeux de lumière sur l’architecture classique.", getClass().getResource("/imagesCartes/hotelDeVille.jpg")));
        lieux.add(new LieuFete("Basilique de Fourvière", "Un panorama unique sublimé par des projections lumineuses spectaculaires.", getClass().getResource("/imagesCartes/fourviere.jpeg")));
        lieux.add(new LieuFete("Théâtre des Célestins", "Une façade vivante grâce à des jeux de lumière immersifs et narratifs.", getClass().getResource("/imagesCartes/celestins.jpeg")));
        lieux.add(new LieuFete("Place des Jacobins", "Fontaine mise en scène avec une installation artistique contemporaine et poétique.", getClass().getResource("/imagesCartes/jacobins.jpeg")));
        lieux.add(new LieuFete("Quai de Saône", "Parcours lumineux le long du fleuve, idéal pour une promenade féérique.", getClass().getResource("/imagesCartes/quaiSaone.jpeg")));
        lieux.add(new LieuFete("Place Sathonay", "Installations intimistes et immersives dans une ambiance conviviale.", getClass().getResource("/imagesCartes/sathonay.jpeg")));
        lieux.add(new LieuFete("Place Louis Pradel", "Un lieu de performances interactives et visuelles en plein cœur de la Presqu'île.", getClass().getResource("/imagesCartes/louisPradel.jpeg")));
        lieux.add(new LieuFete("Musée des Confluences", "Des projections monumentales sur l’architecture futuriste du musée.", getClass().getResource("/imagesCartes/confluences.jpeg")));
        lieux.add(new LieuFete("Rue de la République", "Décorations suspendues et animations colorées dans cette artère commerçante.", getClass().getResource("/imagesCartes/republique.jpeg")));
        lieux.add(new LieuFete("Parvis de la Gare Saint-Paul", "Une ambiance sonore et lumineuse accueille les visiteurs dès leur arrivée.", getClass().getResource("/imagesCartes/saintPaul.jpeg")));

        int i = 0;
        int j = 0; // colonne (0 ou 1)

        for (int index = 0; index < lieux.size(); index++) {
            LieuFete lieu = lieux.get(index);

            JPanel carteLieu = createCard(lieu);
            gc.gridx = j;       // colonne 0 ou 1
            gc.gridy = i;       // ligne

            gc.insets = new Insets(10, 10, 10, 10); // marges entre les cartes
            gc.fill = GridBagConstraints.BOTH;

            content.add(carteLieu, gc);

            j++; // on passe à la colonne suivante
            if (j > 1) {
                j = 0;
                i++; // nouvelle ligne
            }
        }

        // ScrollPane pour contenu
        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);

        gc.gridx = 0;
        gc.gridy = i;
        gc.gridwidth = 2; // occuper 2 colonnes
        gc.insets = new Insets(20, 0, 20, 0); // marge verticale
        gc.anchor = GridBagConstraints.CENTER; // centrage horizontal
        gc.fill = GridBagConstraints.NONE;

        content.add(new JLabel("  "), gc); // espace

        gc.gridx = 0;
        gc.gridy = i + 1;
        gc.gridwidth = 1;
        genererPoints = new RoundedButton("Générer des lieux aléatoirement", 25, "D637A9");
        content.add(genererPoints, gc);
        
        
        gc.gridx = 1;
        parcours = new RoundedButton("Créer un parcours", 25, "D637A9");
        content.add(parcours, gc);

        initEcouteurs();

        setContentPane(creerFondAvecScroll(scrollPane));
        pack();
        setVisible(true);
    }

    /**
     * Initialise les composants du menu
     */
    private void initMenu() {
        this.setJMenuBar(barreMenu);
        barreMenu.setBackground(Color.decode("#D44239"));
        JMenu[] menus = {carte, travaux, professionnels, feteDesLumieres};
        for (JMenu menu : menus) {
            menu.setForeground(Color.WHITE);
            menu.setBackground(Color.decode("#D44239"));
            barreMenu.add(menu);
        }

        logoMenu = new JMenuItem();
        Image img = new ImageIcon(getClass().getResource("/imagesMenu/agencemobilites.png")).getImage();
        Image scaledImg = img.getScaledInstance(150, 40, Image.SCALE_SMOOTH);
        logoMenu.setIcon(new ImageIcon(scaledImg));
        //logoMenu.setBackground(Color.decode("#D44239")); // facultatif, pour style cohérent
        barreMenu.add(logoMenu);

        barreMenu.add(logoMenu);
        barreMenu.add(feteDesLumieres);
        itemParcours.setForeground(Color.WHITE);
        itemParcours.setBackground(Color.decode("#D44239"));
        feteDesLumieres.add(itemParcours);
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
        carte.setFont(policeMenu);
        travaux.setFont(policeMenu);
        professionnels.setFont(policeMenu);
        feteDesLumieres.setFont(policeMenu);
        itemParcours.setFont(policeMenu);
    }

    /**
     * Crée un panneau contenant un lieu
     * @param lieu
     * @return card, le panneau terminé
     */
    private JPanel createCard(LieuFete lieu) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.decode("#FFBEBB"));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 160));
        card.setPreferredSize(new Dimension(550, 160));

        // Image
        JLabel imageLabel = new JLabel();
        if (lieu.imageUrl != null) {
            ImageIcon imageIcon = new ImageIcon(lieu.imageUrl);
            Image image = imageIcon.getImage().getScaledInstance(140, 100, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(image));
        }
        imageLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Texte
        JLabel nomLieu = new JLabel(lieu.nom);
        nomLieu.setFont(new Font("SansSerif", Font.BOLD, 18));
        nomLieu.setForeground(new Color(212, 66, 57));

        JLabel description = new JLabel("<html><p style='width:450px'>" + lieu.description + "</p></html>");
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        description.setForeground(Color.DARK_GRAY);

        JPanel texte = new JPanel();
        texte.setBackground(Color.decode("#FFBEBB"));
        texte.setLayout(new BoxLayout(texte, BoxLayout.Y_AXIS));
        texte.add(nomLieu);
        texte.add(Box.createRigidArea(new Dimension(0, 5)));
        texte.add(description);

        card.add(imageLabel, BorderLayout.WEST);
        card.add(texte, BorderLayout.CENTER);
        card.add(new RoundedButton("ajouter au parcours", 25, "D44239"), BorderLayout.SOUTH);
        return card;
    }

    /**
     * Initialise les écouteurs
     */
    private void initEcouteurs() {
        parcours.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new FenetreCarte();
                FenetreLieux.this.dispose();
            }
        });

        logoMenu.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new FenetreAccueil();
                FenetreLieux.this.dispose();
            }
        });
        genererPoints.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FenetreModalePoints fenPoints = new FenetreModalePoints(FenetreLieux.this);
            }
        });

    }
     /**
      * Cette classe représente un lieu où un évènement a lieu
      */
    private static class LieuFete {
        String nom;
        String description;
        java.net.URL imageUrl;
        public LieuFete(String nom, String description, java.net.URL imageUrl) {
            this.nom = nom;
            this.description = description;
            this.imageUrl = imageUrl;
        }
    }

    /**
     * Met une image de fond avec un effet de scroll
     * @param contenu, ce qui sera sur l'image de fond soit le contenu de la 
     * page
     * @return wrapper, un panneau contenant l'image de fond et le contenu 
     */
    private JPanel creerFondAvecScroll(JComponent contenu) {
        Image image = new ImageIcon(getClass().getResource("/imagesFond/fondLieux.jpeg")).getImage();
        JLabel background = new JLabel(new ImageIcon(image.getScaledInstance(sizeScreen.width, sizeScreen.height, Image.SCALE_SMOOTH)));
        background.setLayout(new BorderLayout());
        background.add(contenu, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(background);
        return wrapper;
    }
}