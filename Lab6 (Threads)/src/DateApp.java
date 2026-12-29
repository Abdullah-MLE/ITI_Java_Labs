import javax.swing.*;
import java.awt.*;
import java.util.Date;


public class DateApp extends JFrame
{
    Thread th;
    JLabel timeLabel = new JLabel();
    Date date = new Date();

    public DateApp()
    {
        this.setTitle("Date & Time Frame Application");

        timeLabel.setHorizontalAlignment(JLabel.CENTER);
        timeLabel.setText(date.toString());
        this.add(timeLabel, BorderLayout.CENTER);
        th = new Thread(new innerDateApp());
        th.start();
    }

    class innerDateApp implements Runnable
    {
        @Override
        public void run()
        {
            while(true){
                date= new Date();
                timeLabel.setText(date.toString());
                try {
                    Thread.sleep(1000); // you’ll need to catch an exception
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        }
    }

}
