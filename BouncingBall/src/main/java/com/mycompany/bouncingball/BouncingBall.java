
package com.mycompany.bouncingball;

import java.awt.Image;
import java.net.URL;
import javax.swing.*;

public class BouncingBall extends JFrame implements Runnable {

    ImageIcon originalIcon;
    Image scaledImage;
    Image resize;
    JLabel l;

    Thread th;

    public BouncingBall() {
        this.setTitle("Bouncing Ball");
        URL url = getClass().getResource("/ball.png");
        originalIcon = new ImageIcon(url);
        scaledImage = originalIcon.getImage();
        resize = scaledImage.getScaledInstance(
            40, 40,
            Image.SCALE_SMOOTH
        );
        l = new JLabel(new ImageIcon(resize));
        
        l.setHorizontalAlignment(JLabel.LEFT);
        l.setBounds(100, 100, 50, 50);

        System.out.println(l.getIcon().getIconWidth());
        System.out.println(l.getIcon().getIconHeight());

        this.setLayout(null);
        this.add(l);

        th = new Thread(this);
        th.start();
    }

    public static void main(String[] args) {
        BouncingBall b = new BouncingBall();
        b.setBounds(40, 40, 400, 400);
        b.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        b.setVisible(true);
    }

    @Override
    public void run() {
        int x = 0;
        int y = 165;
        int dx = 2;
        int dy = 2;

        while (true) {
            x += dx;
            y += dy;
            int width = getContentPane().getWidth();
            int height = getContentPane().getHeight();
            if (x+40 >= width || x <= 0) {
                dx = -dx;
            }
            if (y + 30 >= height || y <= 0) {
                dy = -dy;
            }
            l.setBounds(x, y, 40, 40);
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                break;
            }
        }
    }
}
