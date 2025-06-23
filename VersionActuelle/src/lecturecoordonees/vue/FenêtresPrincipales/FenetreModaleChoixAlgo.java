/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.vue.FenêtresPrincipales;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import lecturecoordonees.vue.composants.BoutonArrondi;

/**
 * Cette classe implémente l'interface d'une fenêtre modale pour le choix
 * d'algorithme à appliquer
 *
 * @author emypayet
 */
public class FenetreModaleChoixAlgo extends JDialog {

    private JLabel lblChoix, lblOptimisation2, lblOptimisation3;
    private JComboBox comboAlgos;
    private JButton btConfirmer;
    private JRadioButton oui2, non2, oui3, non3;
    private String choix;
    private boolean twoOpt, threeOpt;

    public String getChoix() {
        return choix;
    }

    public void setChoix(String choix) {
        this.choix = choix;
    }

    public boolean estDeuxOpt() {
        return twoOpt;
    }

    public void setTwoOpt(boolean twoOpt) {
        this.twoOpt = twoOpt;
    }

    public boolean estTroisOpt() {
        return threeOpt;
    }

    public void setThreeOpt(boolean threeOpt) {
        this.threeOpt = threeOpt;
    }

    public FenetreModaleChoixAlgo(JFrame f) {
        super(f, "Choix de l'algorithme", true);
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        initComposants();
        initEcouteurs();
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void initComposants() {
        lblChoix = new JLabel("Choisissez l'algorithme à appliquer : ");
        comboAlgos = new JComboBox();
        comboAlgos.addItem("Insertion");
        comboAlgos.addItem("Glouton");
        comboAlgos.addItem("Christophides simplifié");
        comboAlgos.addItem("Aléatoire");
        comboAlgos.addItem("Recherche meilleur parcours");
        lblOptimisation2 = new JLabel("Optimiser avec 2-opt ?");
        oui2 = new JRadioButton("oui");
        oui2.setSelected(true); //oui séléctionné par défaut
        non2 = new JRadioButton("non");
        ButtonGroup bg2 = new ButtonGroup(); //pour lier les boutons
        bg2.add(oui2);
        bg2.add(non2);
        lblOptimisation3 = new JLabel("Optimiser avec 3-opt ?");
        oui3 = new JRadioButton("oui");
        oui3.setSelected(true); //oui séléctionné par défaut
        non3 = new JRadioButton("non");
        ButtonGroup bg3 = new ButtonGroup(); //pour lier les boutons
        bg3.add(oui3);
        bg3.add(non3);
        btConfirmer = new BoutonArrondi("Confirmer", 25, "D637A9");

        JPanel panneauGlobal = new JPanel();
        panneauGlobal.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();

        gc.insets = new Insets(5, 5, 5, 5);

        gc.gridx = 0;
        gc.gridy = 0;
        panneauGlobal.add(lblChoix, gc);

        gc.fill = GridBagConstraints.BOTH;
        gc.gridx = 1;
        gc.gridy = 0;
        gc.gridwidth = 2;
        panneauGlobal.add(comboAlgos, gc);

        gc.gridx = 0;
        gc.gridy = 1;
        gc.gridwidth = 1;
        panneauGlobal.add(lblOptimisation2, gc);

        gc.gridx = 1;
        gc.gridy = 1;
        panneauGlobal.add(oui2, gc);

        gc.gridx = 2;
        gc.gridy = 1;
        panneauGlobal.add(non2, gc);

        gc.gridx = 0;
        gc.gridy = 2;
        panneauGlobal.add(lblOptimisation3, gc);

        gc.gridx = 1;
        gc.gridy = 2;
        panneauGlobal.add(oui3, gc);

        gc.gridx = 2;
        gc.gridy = 2;
        panneauGlobal.add(non3, gc);

        gc.fill = GridBagConstraints.BOTH;
        gc.gridx = 0;
        gc.gridy = 3;
        gc.gridwidth = 3;
        panneauGlobal.add(btConfirmer, gc);

        this.setContentPane(panneauGlobal);
    }

    private void initEcouteurs() {
        btConfirmer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switch ((String) comboAlgos.getSelectedItem()) {
                    case "Insertion":
                        choix = "Insertion";
                        break;
                    case "Glouton":
                        choix = "Glouton";
                        break;
                    case "Christophides simplifié":
                        choix = "Christofides";
                        break;
                    case "Aléatoire":
                        choix = "Aleatoire";
                        break;

                    case "Recherche meilleur parcours":
                        choix = "ObtenirMeilleurParcours";
                        break;
                    default:
                        choix = "";
                        break;
                }
                if (oui2.isSelected()) {

                } else if (non2.isSelected()) {

                } else if (oui3.isSelected()) {

                } else {

                }
                twoOpt = oui2.isSelected();
                threeOpt = oui3.isSelected();
                dispose();
            }

        });

    }
}
