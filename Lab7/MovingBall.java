
import javax.swing.*;
import java.awt.Image;

public class MovingBall extends JFrame implements Runnable {

    Thread th;
    JLabel ballLabel;

    int x = 120;
    int y = 80;

    int dx = 4;
    int dy = 4;

    public MovingBall() {

        ImageIcon icon = new ImageIcon("ball.jpg");

        Image img = icon.getImage();
        Image resizedImg = img.getScaledInstance(60, 60, Image.SCALE_SMOOTH);

        ballLabel = new JLabel(new ImageIcon(resizedImg));

        setLayout(null);
        setSize(700, 450);
        setTitle("Moving Ball Application");

        ballLabel.setBounds(x, y, 60, 60);

        add(ballLabel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        th = new Thread(this);
        th.start();
    }

    @Override
    public void run() {

        while (true) {

            try {

                Thread.sleep(40);

                x += dx;
                y += dy;

                if (x <= 0 || x+ 60 >= getContentPane().getWidth()) {
                    dx = -dx;
                }

                if (y <= 0 || y + 60 >= getContentPane().getHeight()) {
                    dy = -dy;
                }

                ballLabel.setLocation(x, y);

            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        new MovingBall();
    }
}
