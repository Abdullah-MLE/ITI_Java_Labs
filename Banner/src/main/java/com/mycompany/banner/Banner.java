/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.banner;

import java.awt.BorderLayout;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

/**
 *
 * @author Jerry
 */
public class Banner extends JFrame implements Runnable {
    JLabel l = new JLabel("Jerry G.O.A.T");
    
    Thread th;
    public Banner(){
        this.setTitle("Banner App");
        l.setHorizontalAlignment(JLabel.LEFT);
        this.add(l);
        this.setLayout(null);
        th = new Thread(this);
        th.start();
        
        }
    public static void main(String[] args) {
        Banner b = new Banner();
        b.setBounds(40,40,400,400);
        b.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        b.setVisible(true);
        
    }

    @Override
    public void run() {
        int x=0;
        int y=165;
//        int d=1;
        while(true){
            l.setBounds(x,y,150,30);
            x+=2;
            if(x>=400){
                x=-70;
            }
//            if(d==1) x+=2;
//            else x-=2;
            try {
                Thread.sleep(20);
            } catch (InterruptedException ex) {
                break;
            }
//            if(x+150 >=400){
//                    d=0;
//            }else if(x<=0) d=1;
        }
    
    }
}
