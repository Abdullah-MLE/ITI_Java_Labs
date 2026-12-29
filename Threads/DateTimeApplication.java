package Threads;

import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.time.format.*;
import java.util.Date;

public class DateTimeApplication extends JFrame{
    JLabel label = new JLabel();
    Date  d = new Date();

    public DateTimeApplication() {
        this.setTitle("Date & Time Application");
        this.setSize(500, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        label.setText(d.toString());
        label.setHorizontalAlignment(JLabel.CENTER);

        this.add(label);
        this.setVisible(true);

        Thread th = new Thread(new DateTimeThread());
        th.start();
    }

    class DateTimeThread implements Runnable {
        @Override
        public void run() {
            while(true){
                d = new Date();
                SwingUtilities.invokeLater(()->{
                    label.setText(d.toString());
                });
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }

    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(DateTimeApplication::new);
    }

}