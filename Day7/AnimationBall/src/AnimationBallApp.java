
import javax.swing.*;
import java.awt.*;

public class AnimationBallApp extends JFrame {

  BallPanel ballPanel = new BallPanel();

  public AnimationBallApp() {
    this.setTitle("Animation Ball Application");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    this.add(ballPanel);

    this.pack();
    this.setLocationRelativeTo(null);
    this.setVisible(true);

    ballPanel.start();
  }

  class BallPanel extends JPanel implements Runnable {

    int x = 100;
    int y = 100;

    int dx = 4;
    int dy = 3;

    final int BALL_SIZE = 30;
    final int WIDTH = 500;
    final int HEIGHT = 400;

    Thread th;

    public BallPanel() {
      this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
      this.setBackground(Color.WHITE);
    }

    public void start() {
      th = new Thread(this);
      th.start();
    }

    @Override
    public void run() {
      while (true) {
        x += dx;
        y += dy;

        if (x <= 0 || x >= WIDTH - BALL_SIZE) {
          dx = -dx;
        }

        if (y <= 0 || y >= HEIGHT - BALL_SIZE) {
          dy = -dy;
        }

        repaint();

        try {
          Thread.sleep(30);
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          break;
        }
      }
    }

    @Override
    protected void paintComponent(Graphics g) {
      super.paintComponent(g);

      g.setColor(Color.YELLOW);
      g.fillOval(x, y, BALL_SIZE, BALL_SIZE);
    }
  }

}
