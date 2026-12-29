import javax.swing.JFrame;
import javax.swing.JLabel;
import java.io.IOException;
import java.util.Date;
import javax.swing.SwingConstants;


public class DateTime extends JFrame{
    Thread dateThread;   
    Date d=new Date();
    JLabel label=new JLabel();
    DateTime(){
        dateThread=new Thread(new InnerDateTime());
        this.setTitle(d.toString());
        label.setText(d.toString());
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);
        this.add(label);
        dateThread.start();
    }


public class InnerDateTime implements  Runnable{
 
    @Override
    public void run(){
     while(true){
        d=new Date();
        DateTime.this.setTitle(d.toString());
        label.setText(d.toString());
                try{
        Thread.sleep(10000);
        }catch(InterruptedException e){
        e.printStackTrace();
        }

     }
    }
}


public static  void main(String args[]){
DateTime currentDate=new DateTime();
currentDate.setBounds(20,30,500,300);
currentDate.setVisible(true);

}

}
