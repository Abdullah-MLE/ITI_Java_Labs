/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.movingballapp;

/**
 *
 * @author lina
 */

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MovingBallApp extends JFrame implements Runnable {

    Thread th;
    BallPanel panel;
    int x = 100;
    int y = 100;
    int dx = 4;
    int dy = 3;
    int diameter = 40;
    Random rand = new Random();

    class BallPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            
            g.setColor(Color.WHITE);
            g.fillOval(x, y, diameter, diameter);

            g.setColor(Color.BLACK);
            g.drawOval(x, y, diameter, diameter);
            g.fillOval(x + 14, y + 14, 12, 12);
        }
    }

    public MovingBallApp() {
        this.setTitle("Moving Ball Application");
        panel = new BallPanel();
        panel.setBackground(new Color(0xbfbfbf));
        this.add(panel);

        th = new Thread(this);
        th.start();
    }

    public static void main(String[] args) {
        MovingBallApp app = new MovingBallApp();
        app.setBounds(50, 50, 550, 400);
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.setVisible(true);
    }

    @Override
    public void run() {
        while (true) {
            int w = panel.getWidth();
            int h = panel.getHeight();

            if (w > 0 && h > 0) {
                x += dx;
                y += dy;

                if (x <= 0 || x + diameter >= w) {
                    dx = -dx;
                    x = Math.max(0, Math.min(x, w - diameter));
                    if (rand.nextBoolean()) {
                        dy += rand.nextInt(3) - 1;
                    }
                }

                if (y <= 0 || y + diameter >= h) {
                    dy = -dy;
                    y = Math.max(0, Math.min(y, h - diameter));
                    if (rand.nextBoolean()) {
                        dx += rand.nextInt(3) - 1;
                    }
                }

                panel.repaint();
            }

            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                break;
            }
        }
    }
}

