
import java.util.Date;
import javax.swing.*;

public class DateTimeApp extends JFrame {
  Thread th;
  Date d = new Date();
  JLabel j = new JLabel();

  public DateTimeApp() {
    // set title, label
    this.setTitle("Time & Date Application Thread");
    j.setText(d.toString());
    // add label to JFrame
    j.setHorizontalAlignment(JLabel.CENTER);
    j.setVerticalAlignment(JLabel.CENTER);

    add(j);

    setSize(400, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    // create and start the thread
    th = new Thread(new DateTimeThread());
    th.start();
  }

  class DateTimeThread implements Runnable {
    @Override
    public void run() {
      while (true) {
        // create current date/time
        d = new Date();
        // update jlabel setText()
        j.setText(d.toString());
        // wait 1s sleep
        try {
          Thread.sleep(1000);
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          return;
        }
      }
    }
  }
  public static void main(String args[]) {
    DateTimeApp app = new DateTimeApp();

    app.setVisible(true);
  }
}
