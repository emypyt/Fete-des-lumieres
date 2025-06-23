package lecturecoordonees.vue.composants;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author leiaquilichini
 */

import javax.swing.*;
import java.awt.*;

public class LabelArrondi extends JLabel {
    private int rayon;
    private Color couleurArrierePlan;
    private Color couleurBordure;

    

    public LabelArrondi(String texte, int rayon, Color couleurArrierePlan) {
        super(texte);
        this.rayon = rayon;
        this.couleurArrierePlan = couleurArrierePlan;
        
        setOpaque(false); // désactiver le fond par défaut
        setHorizontalAlignment(CENTER); // centrer le texte par défaut (optionnel)
        setVerticalAlignment(CENTER);
        setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15)); // padding interne
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Fond arrondi
        g2.setColor(couleurArrierePlan);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), rayon, rayon);
        
        super.paintComponent(g); // texte
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(couleurBordure);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, rayon, rayon);

        g2.dispose();
    }

    public void setBackgroundColor(Color couleur) {
        this.couleurArrierePlan = couleur;
        repaint();
    }

    public void setBorderColor(Color couleur) {
        this.couleurBordure = couleur;
        repaint();
    }
}
