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

public class BoutonArrondi extends JButton {

    private int rayon;

    public BoutonArrondi(String texte, int rayon, String couleur) {
        super(texte);
        this.rayon = rayon;
        setOpaque(false);
        setFocusPainted(false);
        if (couleur.equals("D44239")) {
            setForeground(Color.BLACK);
            setBackground(Color.WHITE);
        } else if (couleur.equals("D637A9")) {
            setForeground(Color.WHITE);
            setBackground(Color.decode("#D44239"));
        }

    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), rayon, rayon);

        super.paintComponent(g);
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        g.setColor(getBackground().darker());
        ((Graphics2D) g).drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, rayon, rayon);
    }
}
