/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author ahmed
 */
import javax.swing.*;
import java.awt.*;

public class TextBannerApp extends JFrame {
    private final BannerPanel panel = new BannerPanel();

    public TextBannerApp() {
        setTitle("Banner Application :)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(panel);

        Thread th = new Thread(() -> {
            while (true) {
                SwingUtilities.invokeLater(panel::step);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    return;
                }
            }
        });
        th.setDaemon(true);
        th.start();
    }

    static class BannerPanel extends JPanel {
        private final String text = "Java World";
        private final Font font = new Font("SansSerif", Font.BOLD, 14);
        private int x = 0;

        void step() {
            x += 3;
            if (x > getWidth()) {
                x = -getFontMetrics(font).stringWidth(text);
            }
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setFont(font);

            FontMetrics fm = g.getFontMetrics();
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g.drawString(text, x, y);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TextBannerApp app = new TextBannerApp();
            app.setBounds(50, 50, 600, 400);
            app.setVisible(true);
        });
    }
}