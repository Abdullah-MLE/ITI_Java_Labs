import javax.swing.SwingUtilities;

/**
 * Main
 */

public class Main {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      TextBannerApp app = new TextBannerApp();
      app.setVisible(true);
    });
  }
}