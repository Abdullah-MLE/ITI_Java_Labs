import java.awt.BorderLayout;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class DateAndTime extends JFrame {
    Thread th;
    Date d= new Date();
    JLabel timJLabel=new JLabel();
    public DateAndTime(){
        this.setTitle("Date&Time App");
        timJLabel.setHorizontalAlignment(JLabel.CENTER);
        this.add(timJLabel,BorderLayout.CENTER);
        th=new Thread(new DateTimeThread());
        th.start();
    }
    class DateTimeThread implements Runnable{
        public void run(){
            while (true) {
                d=new Date();
                timJLabel.setText(d.toString());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
    public static void main(String[] args) {
        DateAndTime app = new DateAndTime();
        app.setBounds(50,50,600,400);
        app.setVisible(true);
    }
    
}