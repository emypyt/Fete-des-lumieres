/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.vue;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import lecturecoordonees.algo.GestionnaireDistances;
import lecturecoordonees.core.LectureCoordonnees;
import lecturecoordonees.model.PointCoordonnee;
import lecturecoordonees.model.RoundedButton;

/**
 * Cette classe implémente l'interface d'une fenêtre modale pour la génération
 * de points aléatoires
 *
 * @author emypayet
 */
public class FenetreModalePoints extends JDialog {

    private JLabel lPointsAleatoires, lListePoints, ltypepoints;
    private JButton bSoumettre, bParcours;
    private JTextField tfNbPoints;
    private ArrayList<PointCoordonnee> listePoints;
    private JTextArea taListePoints; //pour afficher la liste des points
    private JScrollPane barreNav;
    private JRadioButton euc, geo;

    public FenetreModalePoints(JFrame f) {
        super(f, "Génération de lieux aléatoires", true);
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        initComposants();
        initEcouteurs();
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    /**
     * Initialise les composants de la page
     */
    private void initComposants() {
        lPointsAleatoires = new JLabel("Choisissez un nombre de points à générer : ");
        ltypepoints = new JLabel("Quel type de points souhaitez-vous ?");
        tfNbPoints = new JTextField(5);
        bSoumettre = new RoundedButton("Soumettre", 25, "D637A9");
        lListePoints = new JLabel("Liste des points : ");
        taListePoints = new JTextArea(5, 30); // 5 lignes visibles, 30 colonnes
        taListePoints.setEditable(false); //l'utilisateur ne peut pas modifier les pts à la main
        barreNav = new JScrollPane(taListePoints); //barre de scroll
        bParcours = new RoundedButton("Créer un parcours", 25, "D637A9");
        euc = new JRadioButton("euclidien");
        euc.setSelected(true);
        geo = new JRadioButton("géographique");
        ButtonGroup bg = new ButtonGroup();
        bg.add(euc);
        bg.add(geo);
        
        JPanel panneauGlobal = new JPanel();
        panneauGlobal.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();

        gc.insets = new Insets(5, 5, 5, 5);

        gc.gridx = 0;
        gc.gridy = 0;
        panneauGlobal.add(lPointsAleatoires, gc);

        gc.gridx = 1;
        gc.gridy = 0;
        panneauGlobal.add(tfNbPoints, gc);

        gc.gridx = 2;
        gc.gridy = 0;
        panneauGlobal.add(bSoumettre, gc);
        
        gc.gridx = 0;
        gc.gridy = 1;
        gc.anchor = GridBagConstraints.WEST;  //pour le mettre bien à gauche
        panneauGlobal.add(ltypepoints, gc);
        
        gc.gridx = 1;
        gc.gridy = 1;
        panneauGlobal.add(euc, gc);
        
        gc.gridx = 2;
        gc.gridy = 1;
        panneauGlobal.add(geo, gc);

        gc.gridx = 0;
        gc.gridy = 2;
        gc.anchor = GridBagConstraints.WEST;  //pour le mettre bien à gauche
        panneauGlobal.add(lListePoints, gc);

        gc.fill = GridBagConstraints.BOTH;
        gc.gridx = 0;
        gc.gridy = 3;
        gc.gridwidth = 3;
        panneauGlobal.add(barreNav, gc);

        gc.fill = GridBagConstraints.BOTH;
        gc.gridx = 0;
        gc.gridy = 4;
        panneauGlobal.add(bParcours, gc);

        this.setContentPane(panneauGlobal);
    }

    /**
     * Initialise les écouteurs
     */
    private void initEcouteurs() {
        bSoumettre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int nbPoints = Integer.parseInt(tfNbPoints.getText()); //récupérer le nombre de points saisi par l'utilisateur
                String type;
                if(euc.isSelected()){
                    type = "euc";
                }else{
                    type = "geo";
                }
                LectureCoordonnees.genererLieuxAleatoires(nbPoints, type);
                listePoints = LectureCoordonnees.GetListe();
                taListePoints.setText(""); // on vide avant de remplir
                for (PointCoordonnee pt : listePoints) {
                    taListePoints.append(pt.toString() + "\n");
                }
            }
        });
        bParcours.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
    }
}
