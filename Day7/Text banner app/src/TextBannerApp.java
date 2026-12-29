import javax.swing.*;

public class TextBannerApp extends JFrame {

  JLabel label = new JLabel("Basel The Flavio");
  Thread th;
  int x = 0;

  public TextBannerApp() {
    this.setTitle("Text Banner Application");
    this.setBounds(100, 100, 500, 300);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLayout(null);

    label.setBounds(x, 100, 250, 30);
    this.add(label);

    th = new Thread(new TextBanner());
    th.start();
  }

  class TextBanner implements Runnable {

    @Override
    public void run() {
      while (true) {
        x += 2;

        SwingUtilities.invokeLater(() -> {
          label.setLocation(x, 100);
        });

        if (x > 500) {
          x = -label.getWidth();
        }

        try {
          Thread.sleep(20);
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          break;
        }
      }
    }
  }
}