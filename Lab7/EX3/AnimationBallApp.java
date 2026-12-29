import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class AnimationBallApp extends JFrame implements Runnable {
  Thread th;
  JLabel label;
  int x = 200, y = 200, dx = 5, dy = 5;
  Random rand = new Random();

  public AnimationBallApp() {
    this.setTitle("Animation Ball App");

    ImageIcon img = new ImageIcon("ball_test.png");
    Image resized = img.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
    ImageIcon resizedIcon = new ImageIcon(resized);
    label = new JLabel(resizedIcon);
    label.setBounds(x, y, 50, 50);

    add(label);
    setLayout(null);

    setSize(400, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    setVisible(true);

    th = new Thread(this);
    th.start();
  }

  @Override
  public void run() {
    while (true) {
      x += dx;
      y += dy;

      if (x <= 0 || x >= 350) {
        dx = rand.nextInt(11) - 5;
        if (dx == 0)
          dx = 1;
      }

      if (y <= 0 || y >= 350) {
        dy = rand.nextInt(11) - 5;
        if (dy == 0)
          dy = 1;
      }

      label.setLocation(x, y);
      try {
        Thread.sleep(50);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        return;
      }
    }
  }

  public static void main(String args[]) {
    AnimationBallApp app = new AnimationBallApp();
    app.setVisible(true);
  }
}