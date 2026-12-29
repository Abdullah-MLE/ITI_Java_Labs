import java.util.Date;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class DateTimeApp extends JFrame {
Thread th;
Date d =new Date();
JLabel timeLabel=new JLabel();

public DateTimeApp(){
    this.setTitle("Date & Time Frame Application");
    timeLabel.setHorizontalAlignment(JLabel.CENTER);
    timeLabel.setText(d.toString());
    this.add(timeLabel,BorderLayout.CENTER);
    th=new Thread(new DateTimeThread());
    th.start();
}

public static void main(String[] args){
    DateTimeApp app=new DateTimeApp();
    app.setBounds(50,50,600,400);
    app.setVisible(true);
}

private class DateTimeThread implements Runnable{

public void run(){
    while(true){
        try{
        d=new Date();
        timeLabel.setText(d.toString());
        Thread.sleep(1000);
    }
    catch(InterruptedException error){
System.out.println(error);
    }
}
}}

}