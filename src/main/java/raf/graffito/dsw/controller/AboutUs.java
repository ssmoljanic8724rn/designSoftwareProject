package raf.graffito.dsw.controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class AboutUs extends AbstractGraffAction{
    public AboutUs() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_I, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/icons8-info-50.png"));
        putValue(NAME, "About Us");
        putValue(SHORT_DESCRIPTION, "About Us");
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        // Glavni panel (vertikalni raspored)
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        // Panel za slike (horizontalno poredane)
        JPanel imagesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        ImageIcon icon1 = new ImageIcon(getClass().getResource("/images/bogdan.jpeg"));
        Image scaled1 = icon1.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel pic1 = new JLabel(new ImageIcon(scaled1));

        ImageIcon icon2 = new ImageIcon(getClass().getResource("/images/sasa1.jpg"));
        Image scaled2 = icon2.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel pic2 = new JLabel(new ImageIcon(scaled2));

        imagesPanel.add(pic1);
        imagesPanel.add(pic2);

        // Tekst ispod
        JLabel text = new JLabel("<html><center>Studenti koji rade na projektu:<br>"
                + "1. Bogdan Djurović RN 92/2024<br>"
                + "2. Saša Smoljanić RN 87/2024</center></html>",
                SwingConstants.CENTER);

        // Dodaj u glavni panel
        mainPanel.add(imagesPanel, BorderLayout.CENTER);
        mainPanel.add(text, BorderLayout.SOUTH);

        // Prikaži u JOptionPane
        JOptionPane.showMessageDialog(null, mainPanel, "About Us", JOptionPane.INFORMATION_MESSAGE);
    }
}

