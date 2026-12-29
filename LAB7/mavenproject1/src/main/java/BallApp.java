/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ahmed
 */
import javax.swing.*;
import java.awt.*;

public class BallApp extends JFrame {

    public BallApp() {
        setTitle("Animation Ball");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        BallPanel panel = new BallPanel();
        add(panel);

        Thread th = new Thread(panel);
        th.setDaemon(true);
        th.start();
    }

    static class BallPanel extends JPanel implements Runnable {
        private static final int SIZE = 40;
        private volatile int x = 100, y = 100;
        private int dx = 4, dy = 3;

        BallPanel() {
            setBackground(Color.WHITE);
        }

        @Override
        public void run() {
            while (true) {
                if (x + dx < 0)                  dx = Math.abs(dx);
                if (x + dx + SIZE > getWidth())  dx = -Math.abs(dx);
                if (y + dy < 0)                  dy = Math.abs(dy);
                if (y + dy + SIZE > getHeight()) dy = -Math.abs(dy);
                x += dx;
                y += dy;
                repaint();
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.ORANGE);
            g.fillOval(x, y, SIZE, SIZE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BallApp app = new BallApp();
            app.setBounds(50, 50, 600, 400);
            app.setVisible(true);
        });
    }
}
