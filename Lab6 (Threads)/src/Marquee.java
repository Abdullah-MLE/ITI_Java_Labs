import javax.swing.*;
import java.awt.*;

public class Marquee extends JFrame
{
    Thread th;
    JLabel label = new JLabel();
    static int x = 0;

    public Marquee()
    {
        this.setLayout(null);
        this.setTitle("Marquee Lab");
        //label.setHorizontalAlignment(JLabel.CENTER);
        label.setBounds(x, 50,100,200);
        label.setText("Java World");
        this.add(label);

        th = new Thread(new innerMarquee());
        th.start();
    }

    class innerMarquee implements Runnable
    {
        @Override
        public void run()
        {
            while(true) {
                x += 10;
                if(x==600) x =0;
                System.out.println("called");
                label.setBounds(x, 50, 100, 200);

                try {
                    Thread.sleep(50); // you’ll need to catch an exception
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
