import java.util.*;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
public class DateAndTime extends JFrame implements Runnable{
// Thread th=new Thread();
private Date d=new Date();
private JTextField textField ;
public DateAndTime(){
    // th.start();
    this.setTitle(d.toString());
     textField=new JTextField(30);
     textField.setHorizontalAlignment(JTextField.CENTER);
     this.add(textField);
    this.setBounds(50,50,600,700);
       this.setVisible(true);
       Thread th=new Thread(this);
       th.start();
}
@Override
public void run(){
    // Thread myThread=new Thread();
  while(true){
    try{
    Date theCurrDate=new Date();
    
             SwingUtilities.invokeLater(() -> {
                textField.setText(theCurrDate.toString());
            });
  Thread.sleep(1000);
    }catch(Exception e){
     e.getMessage();
    }
  }
    
}
public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new DateAndTime());
}
}