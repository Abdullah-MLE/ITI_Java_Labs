import javax.swing.*;
/**
 * Text Banner App
 */
public class TextBannerApp extends JFrame {

  JLabel label = new JLabel();
  Thread th;
  int x = 0;

  public TextBannerApp() {
    this.setTitle("Text Banner Application");
    this.setSize(500, 400);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setVisible(true);
    this.setLayout(null);

    this.add(label);
    label.setText("Basel The Flavio");
    label.setBounds(x, 100, 250, 30);

    th = new Thread(new TextBanner());
    th.start();
  }

  class TextBanner implements Runnable {
    @Override
    public void run() {
      while (true) {
        x++;
        SwingUtilities.invokeLater(() -> {
          label.setLocation(x, 100);
        });
        if (x > 500) {
          x = -label.getWidth();
        }
        try {
          Thread.sleep(10);
        } catch (InterruptedException e) {
          System.out.println("Interrupt happend");
          Thread.currentThread().interrupt();
          break;
        }
      }
    }
  }
}