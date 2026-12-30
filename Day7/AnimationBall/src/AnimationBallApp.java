import javax.swing.*;
import java.awt.Image;

public class AnimationBallApp extends JFrame {

  ImageIcon originalImage = new ImageIcon("Images/Ball.png");
  Image scaledImage = originalImage.getImage().getScaledInstance(
      40,
      40,
      Image.SCALE_SMOOTH);

  ImageIcon ballImage = new ImageIcon(scaledImage);

  JLabel ball = new JLabel(ballImage);

  int x = 0;
  int y = 0;

  int dx = 2;
  int dy = 2;

  Thread th;

  public AnimationBallApp() {
    this.setTitle("Animation Ball Application");
    this.setSize(500, 400);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLayout(null);

    ball.setBounds(x, y, 40, 40);
    this.add(ball);

    this.setVisible(true);

    th = new Thread(new BallAnimation());
    th.start();
  }

  class BallAnimation implements Runnable {
    @Override
    public void run() {
      while (true) {
        x += dx;
        y += dy;

        int maxX = getContentPane().getWidth() - ball.getWidth();
        int maxY = getContentPane().getHeight() - ball.getHeight();

        if (x <= 0 || x >= maxX) {
          dx = -dx;
        }

        if (y <= 0 || y >= maxY) {
          dy = -dy;
        }

        x = Math.max(0, Math.min(x, maxX));
        y = Math.max(0, Math.min(y, maxY));

        int currentX = x;
        int currentY = y;

        SwingUtilities.invokeLater(() -> {
          ball.setLocation(currentX, currentY);
        });

        try {
          Thread.sleep(10);
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          break;
        }
      }
    }
  }
}