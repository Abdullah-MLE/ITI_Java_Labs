
import java.util.*;
import javax.swing.*;

public class LiveTimer extends JFrame {

    private final JLabel timeLabel;

    public LiveTimer() {
        setTitle("Time & Date Application Thread");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        timeLabel = new JLabel(new Date().toString(), SwingConstants.CENTER);
        timeLabel.setFont(timeLabel.getFont().deriveFont(30f));
        add(timeLabel);
        setVisible(true);
        Thread thread = new Thread(new TimeUpdater());
        thread.start();
    }

    private class TimeUpdater implements Runnable {

        @Override
        public void run() {
            while (true) {
                timeLabel.setText(new Date().toString());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        new LiveTimer();
    }
}
