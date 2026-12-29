import java.awt.Color;
import javax.swing.*;

public class TextBannerApp extends JFrame implements Runnable {
  Thread th;
  JLabel label;

  public TextBannerApp() {
    this.setTitle("Text Banner App");

    label = new JLabel();
    label.setText("Welcome to ITI! :)");
    label.setForeground(Color.RED);
    label.setSize(150, 30);
    label.setHorizontalAlignment(JLabel.CENTER);
    label.setVerticalAlignment(JLabel.CENTER);

    setLayout(null);
    add(label);

    setSize(400, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    th = new Thread(this);
    th.start();
  }

  @Override
  public void run() {
    int x = 0;
    while (true) {
      x = x + 5;
      if (x > 400) {
        x = -150;
      }
      label.setLocation(x, 100);
      try {
        Thread.sleep(50);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        return;
      }
    }
  }

  public static void main(String args[]) {
    TextBannerApp app = new TextBannerApp();

    app.setVisible(true);
  }
}