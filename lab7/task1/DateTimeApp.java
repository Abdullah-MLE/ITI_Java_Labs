import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.util.Date;
public class DateTimeApp extends JFrame{
    Thread th;
    Date d =new Date();
    JLabel timeLabel = new JLabel();
    public DateTimeApp(){
         this.setTitle("Date & Time Frame Application");
        timeLabel.setHorizontalAlignment(JLabel.CENTER);
        timeLabel.setText(d.toString());
        this.add(timeLabel,BorderLayout.CENTER);
        th =new Thread(new DateTimeAppThread() );
        th.start();
    }
    public class DateTimeAppThread implements Runnable{
        
         public void run(){
        try{
            while(true){
        d=new Date();
        timeLabel.setText(d.toString());
        Thread.sleep(1000);
       }
        }catch(Exception e){
              Thread.currentThread().interrupt();
        }
     


    }

    }
     public static void main(String[] args){
    DateTimeApp app = new DateTimeApp();
    app.setBounds(50, 50, 600, 400);
    app.setVisible(true);
    
   }
   
    
}
