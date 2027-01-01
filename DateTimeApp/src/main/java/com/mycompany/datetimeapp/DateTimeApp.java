/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.datetimeapp;

/**
 *
 * @author lina
 */

import java.awt.Color;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class DateTimeApp extends JFrame implements Runnable {

    Thread th;
    Date d;
    JLabel j;

    public DateTimeApp() {
        this.setTitle("Time & Date Application Thread");
        j = new JLabel();
        j.setHorizontalAlignment(JLabel.CENTER);
        this.add(j);

        th = new Thread(this);
        th.start();
    }

    public static void main(String[] args) {
        DateTimeApp app = new DateTimeApp();
        app.setBounds(50, 50, 550, 350);
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        app.getContentPane().setBackground(new Color(0xbfbfbf));
        app.setVisible(true);
    }

    @Override
    public void run() {
        while (true) {
            d = new Date();
            j.setText(d.toString());

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                break;
            }
        }
    }
}
