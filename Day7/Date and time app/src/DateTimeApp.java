
import javax.swing.*;
// import java.awt.*;
import java.util.Date;

public class DateTimeApp extends JFrame {

  Thread th;
  Date date = new Date();

  JLabel timeLabel = new JLabel();

  public DateTimeApp() {
    this.add(timeLabel);
    timeLabel.setText(date.toString());
    timeLabel.setHorizontalAlignment(JLabel.CENTER);
    this.setTitle("Date and Time App");
    th = new Thread(new TimeUpdater());
    th.start();
  }

  /**
   * TimeUpdater
   */
  class TimeUpdater implements Runnable {

    @Override
    public void run() {
      while (true) {
        date = new Date();
        timeLabel.setText(date.toString());
        try {
          Thread.sleep(1000);
        } catch (InterruptedException e) {
          System.out.println("Interrupt happend");
          Thread.currentThread().interrupt();
          break;
        }
      }
    }

  }

}