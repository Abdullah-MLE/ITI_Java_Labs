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
import java.util.Date;

public class DateTimeApp extends JFrame implements Runnable {
    private final JLabel timeLabel = new JLabel();

    public DateTimeApp() {
        setTitle("Date & Time");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        timeLabel.setHorizontalAlignment(JLabel.CENTER);
        timeLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        timeLabel.setText(new Date().toString());
        add(timeLabel);

        Thread th = new Thread(this);
        th.setDaemon(true);
        th.start();
    }

    @Override
    public void run() {
        while (true) {
            String now = new Date().toString();
            SwingUtilities.invokeLater(() -> timeLabel.setText(now));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DateTimeApp app = new DateTimeApp();
            app.setBounds(50, 50, 600, 400);
            app.setVisible(true);
        });
    }
}
