import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class DateTime extends JFrame{
    JLabel label;
    Thread th;

    public DateTime(){
        label = new JLabel();
        add(label);
        setSize(800, 400);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        th = new Thread(new DateTimeThread());
        th.start();
    }

    class DateTimeThread implements Runnable{
     @Override
    public void run() {
        while (true) {
            Date date = new Date();
            label.setText(date.toString());
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e) {
                return;
            }
        }  
    }
}
public static void main(String[] args) {
    new DateTime();
}

}
