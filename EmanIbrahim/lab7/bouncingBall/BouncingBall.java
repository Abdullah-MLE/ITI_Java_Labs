package bouncingBall;

import javax.swing.*;
import java.awt.*;

public class BouncingBall extends JFrame{
    JLabel ball;
    Thread bouncingThread;

    BouncingBall() {
        this.setTitle("BouncingBall");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setSize(420,420);
        this.setLayout(null);

        ImageIcon icon = new ImageIcon("bouncingBall/ball.png");
        Image icon1 = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        ImageIcon icon2 = new ImageIcon(icon1);

        ball = new JLabel(icon2);
        ball.setBounds(100, 100,50,50);
        this.add(ball);

        bouncingThread = new Thread(()-> {
            int x = 100, y = 100;
            boolean xDirection = true, yDirection = true;
           while (!bouncingThread.isInterrupted()) {
               if (!xDirection && yDirection) {x -= 5; y += 5;}
               else if (!xDirection && !yDirection) {x -= 5; y -= 5;}
               else if (xDirection && !yDirection) {x += 5; y -= 5;}
               else if (xDirection && yDirection) {x += 5; y += 5;}

               if (x >= 370) {xDirection = false;}
               if (x <= 20) {xDirection = true;}
               if (y >= 340) {yDirection = false;}
               if (y <= 20) {yDirection = true;}


               System.out.println("x:  " + x + " Y: " + y);

               ball.setBounds(x, y,50,50);

               try {
                   Thread.sleep(50);
               } catch (InterruptedException exception) {
                   bouncingThread.interrupt();
                   break;
               }
           }
        });

        this.setVisible(true);

        bouncingThread.start();
    }
}
