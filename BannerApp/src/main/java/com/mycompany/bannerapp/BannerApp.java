/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bannerapp;

/**
 *
 * @author lina
 */

import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class BannerApp extends JFrame implements Runnable {

    Thread th;
    JLabel j;
    int x = 0;

    public BannerApp() {
        this.setTitle("Banner Application :)");
        this.setLayout(null); 
        
        j = new JLabel("Java World");
        j.setFont(new Font("Arial", Font.BOLD, 20));
        j.setBounds(x, 150, 200, 40);
        this.add(j);

        th = new Thread(this);
        th.start();
    }

    public static void main(String[] args) {
        BannerApp app = new BannerApp();
        app.setBounds(50, 50, 600, 350);
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.getContentPane().setBackground(new Color(0xbfbfbf));
        app.setVisible(true);
    }

    @Override
    public void run() {
        while (true) {
            int width = this.getContentPane().getWidth();
            if (width > 0) {
                x += 5;
                if (x > width) {
                    x = -j.getWidth();
                }
                j.setLocation(x, this.getContentPane().getHeight() / 2 - 20);
            }

            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                break;
            }
        }
    }
}
