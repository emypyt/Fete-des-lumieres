/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecturecoordonees.vue;

import lecturecoordonees.vue.MonComposant;
import lecturecoordonees.model.PointCoordonnee;
import java.awt.FlowLayout;
//import java.awt.Point;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Cette classe permet de construire une fenêtre formée par un composant.
 *
 * @author leiaquilichini
 */
public class MaFenetre extends JFrame {

    private MonComposant composant;

    public MaFenetre(ArrayList<PointCoordonnee> liste, ArrayList<PointCoordonnee> parcours) {
        super("");

        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //this.setLocationRelativeTo(null); 
        this.setVisible(true);

        composant = new MonComposant(liste, parcours);
        JPanel panneau = new JPanel();
        panneau.setLayout(new FlowLayout());
        panneau.add(composant);

        this.setContentPane(panneau);
        this.pack();
    }
}
