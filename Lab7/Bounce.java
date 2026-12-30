
import java.awt.*;
import javax.swing.*;

public class Bounce extends JFrame {

    private static final int BALL_SIZE = 60;
    private final JPanel ball;
    private int x = 100;
    private int y = 100;
    private int xSpeed = 6;
    private int ySpeed = 4;

    public Bounce() {
        setTitle("Moving Ball App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        ball = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.fillOval(0, 0, BALL_SIZE, BALL_SIZE);
            }
        };
        ball.setBounds(x, y, BALL_SIZE, BALL_SIZE);
        add(ball);
        setVisible(true);

        Thread thread = new Thread(new BallMover());
        thread.start();
    }

    private class BallMover implements Runnable {

        @Override
        public void run() {
            while (true) {
                int xBoundary = getContentPane().getWidth() - BALL_SIZE;
                int yBoundary = getContentPane().getHeight() - BALL_SIZE;

                x += xSpeed;
                y += ySpeed;

                if (x <= 0 || x >= xBoundary) {
                    xSpeed = -xSpeed;
                    x = Math.max(0, Math.min(x, xBoundary));
                }
                if (y <= 0 || y >= yBoundary) {
                    ySpeed = -ySpeed;
                    y = Math.max(0, Math.min(y, yBoundary));
                }

                ball.setLocation(x, y);
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        new Bounce();
    }
}
