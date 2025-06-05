package lecturecoordonees.vue;

import lecturecoordonees.model.CartePanel;
import lecturecoordonees.vue.FenetreAccueil;
import lecturecoordonees.model.RoundedButton;
import lecturecoordonees.model.RoundedTextField;
import lecturecoordonees.vue.FenetreLieux;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.BorderFactory;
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
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 * Cette classe implémente l'interface de la page contenant la carte
 *
 * @author Leia
 * @author Emy
 * @author Jordan
 */
public class FenetreCarte extends JFrame {

    private JMenuBar barreMenu = new JMenuBar();

    private JMenuItem logoMenu;
    private JMenu carte = new JMenu("Carte");
    private JMenu travaux = new JMenu("Travaux");
    private JMenu professionnels = new JMenu("Professionnels");
    private JMenu feteDesLumieres = new JMenu("Fête des Lumières");
    private JMenuItem itemLieux = new JMenuItem("Voir les lieux");
    private JPanel sidebar;
    private JTextField adDepart;
    private JButton calculer, pointsAleatoires;
    private JPanel mainContent;
    private Dimension sizeScreen;

    public FenetreCarte() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        sizeScreen = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        this.setPreferredSize(sizeScreen);

        initMenu();
        initComposants();

        this.pack();
        this.setVisible(true);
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

        barreMenu.add(feteDesLumieres);
        itemLieux.setForeground(Color.WHITE);
        itemLieux.setBackground(Color.decode("#D44239"));
        feteDesLumieres.add(itemLieux);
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
        itemLieux.setFont(policeMenu);
        
    }

    /**
     * Initialise les composants de la page
     */
    private void initComposants() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        //barre latérale
        sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(300, sizeScreen.height));
        sidebar.setBackground(Color.decode("#D44239"));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        Dimension fieldSize = new Dimension(280, 30);

        adDepart = new RoundedTextField("Lieu de départ", 30);
        adDepart.setPreferredSize(fieldSize);
        adDepart.setMaximumSize(fieldSize);
        adDepart.setAlignmentX(Component.CENTER_ALIGNMENT);

        calculer = new RoundedButton("Partir maintenant", 25, "D44239");
        calculer.setAlignmentX(Component.CENTER_ALIGNMENT);

        pointsAleatoires = new RoundedButton("générer des points aléatoires", 25, "D44239");
        pointsAleatoires.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(Box.createRigidArea(new Dimension(0, 50))); // marge en haut
        sidebar.add(adDepart);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(calculer);
        sidebar.add(Box.createRigidArea(new Dimension(0, 550)));
        sidebar.add(pointsAleatoires);

        initEcouteur();

        mainContent = new CartePanel();

        mainPanel.add(mainContent, BorderLayout.WEST);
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
                    adDepart.setText("");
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
            public void actionPerformed(ActionEvent e) {
                new FenetreLieux();
                FenetreCarte.this.dispose();
            }
        });

        logoMenu.addActionListener(new ActionListener() {
            /**
             * Retourne à la FenetreAccueil() lorsque le logo est cliqué
             */
            public void actionPerformed(ActionEvent e) {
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
    }
}