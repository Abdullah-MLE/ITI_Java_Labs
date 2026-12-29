/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.datetimeapp;

import java.awt.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.*;

/**
 *
 * @author Jerry
 */
public class DateTimeApp extends JFrame{
    
    Thread th;
    Date d= new Date();
    JLabel l = new JLabel();
    public DateTimeApp(){
        this.setTitle("Date and Time app");
        l.setHorizontalAlignment(JLabel.CENTER);
        l.setText(d.toString());
        this.add(l,BorderLayout.CENTER);
        th = new Thread(new TimeThread());
        th.start();
    }
    class TimeThread implements Runnable{
    @Override
    public void run() {
        while(true){
            d = new Date();
            l.setText(d.toString());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                System.out.println("Interrupt happend");
            }
        }
    }
    }
    public static void main(String[] args) {
        DateTimeApp res = new DateTimeApp();
        res.setBounds(40,40,400,400);
        res.setVisible(true);
    }

   
}
