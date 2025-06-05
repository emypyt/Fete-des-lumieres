package lecturecoordonees.model;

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

public class GradientLabel extends JLabel {

    public GradientLabel(String text) {
        super(text);
        setForeground(Color.WHITE);
        setFont(new Font("Century Gothic", Font.BOLD, 40));
        setBorder(createEmptyBorder(20, 20, 20, 20));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        int width = getWidth();
        int height = getHeight();

        GradientPaint gradient = new GradientPaint(0, 0, new Color(0, 0, 0, 250), width, 0, new Color(0, 0, 0, 0));

        g2.setPaint(gradient);
        g2.fillRect(0, 0, width, height);

        g2.dispose();
        super.paintComponent(g);
    }
}
