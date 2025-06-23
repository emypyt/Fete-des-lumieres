package lecturecoordonees.vue.composants;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author leiaquilichini
 */
import java.awt.*;
import javax.swing.*;
import static javax.swing.BorderFactory.createEmptyBorder;

public class LabelGradient extends JLabel {

    public LabelGradient(String texte) {
        super(texte);
        setForeground(Color.WHITE);
        setFont(new Font("Century Gothic", Font.BOLD, 40));
        setBorder(createEmptyBorder(20, 20, 20, 20));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        int largeur = getWidth();
        int hauteur = getHeight();

        GradientPaint gradient = new GradientPaint(0, 0, new Color(0, 0, 0, 250), largeur, 0, new Color(0, 0, 0, 0));

        g2.setPaint(gradient);
        g2.fillRect(0, 0, largeur, hauteur);

        g2.dispose();
        super.paintComponent(g);
    }
}
