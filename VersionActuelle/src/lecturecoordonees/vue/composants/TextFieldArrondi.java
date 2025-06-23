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

public class TextFieldArrondi extends JTextField {
    private int rayon;

    public TextFieldArrondi(String texte, int rayon) {
        super(texte);
        this.rayon = rayon;
        setOpaque(false); // pour désactiver le fond par défaut
        setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15)); // padding interne
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Dessiner le fond
        g2.setColor(Color.WHITE); // couleur du champ
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), rayon, rayon);
        
        super.paintComponent(g); // IMPORTANT : permet d’afficher le texte
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.LIGHT_GRAY); // couleur de la bordure
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, rayon, rayon);

        g2.dispose();
    }
}
