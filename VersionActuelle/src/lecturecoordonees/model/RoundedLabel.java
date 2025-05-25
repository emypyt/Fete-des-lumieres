package lecturecoordonees.model;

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

public class RoundedLabel extends JLabel {
    private int radius;
    private Color backgroundColor;
    private Color borderColor;

    public RoundedLabel(String text, int radius, String color) {
    Color bgColor;
    if (color.equals("FFBEBB")) {
        bgColor = Color.decode("#FFBEBB");
    } else {
        bgColor = Color.WHITE;
    }
    this(text, radius, bgColor, Color.LIGHT_GRAY);
}

    public RoundedLabel(String text, int radius, Color backgroundColor, Color borderColor) {
        super(text);
        this.radius = radius;
        this.backgroundColor = backgroundColor;
        this.borderColor = borderColor;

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
        g2.setColor(backgroundColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        
        super.paintComponent(g); // texte
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(borderColor);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

        g2.dispose();
    }

    // Optionnel : setters pour changer la couleur dynamiquement
    public void setBackgroundColor(Color color) {
        this.backgroundColor = color;
        repaint();
    }

    public void setBorderColor(Color color) {
        this.borderColor = color;
        repaint();
    }
}
