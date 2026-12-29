import javax.swing.*;
import java.awt.*;

public class MovingBall extends JFrame
{
    Thread th;
    JLabel ballLabel;
    ImageIcon i;

    // y = 300 -> bottom border
    // y = 0 -> up border
    // x = 0 -> left border
    // x = 525 -> right border
    static int x = 0 ,y = 150;

    boolean x_dir = true; // right
    boolean y_dir = true; // up

    MovingBall()
    {
       this.setLayout(null);
        this.setTitle("Moving Ball");
        ballLabel = new JLabel();

        ImageIcon originalIcon = new ImageIcon("/home/maria/Desktop/Java/Task6/Lab6/images/ball.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(75, 75, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(scaledImage);
        ballLabel.setIcon(resizedIcon);
        ballLabel.setSize(75, 75);
        ballLabel.setLocation(x, y);

        //ballLabel.setBounds(x, y, 100, 100);
        this.add(ballLabel);

        th = new Thread(new innerMovingBall());
        th.start();
    }

    class innerMovingBall implements Runnable
    {
        @Override
        public void run()
        {
            while (true)
            {
                if(x <10)
                    x_dir = true;
                if(x > 500)
                    x_dir = false;
                if(y > 300)
                    y_dir = true;
                if(y <10)
                    y_dir = false;
                updateCord();
                ballLabel.setLocation(x, y);

                System.out.println("x Dir " + x_dir);
                System.out.println("y Dir " + y_dir);

                System.out.println("x " + x);
                System.out.println("y " + y);

                try {
                    Thread.sleep(50); // you’ll need to catch an exception
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        private void updateCord()
        {
            if(x_dir && y_dir) // fo2 ymyn
            {
                x+=5;
                y-=5;
            }
            else if(!x_dir && !y_dir) // t7t shmal
            {
                x-=5;
                y+=5;
            }
            else if(!x_dir && y_dir) // fo2 shmall
            {
                x-=5;
                y-=5;
            }
            else // t7t ymyn
            {
                x+=5;
                y+=5;
            }
        }


    }

}
