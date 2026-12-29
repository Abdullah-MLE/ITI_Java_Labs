package timer;

import javax.swing.*;
import java.util.Date;

class TimeFrame extends JFrame {
    JLabel timeLabel;

    TimeFrame() {
        this.setTitle("Timer");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(420,420);
        this.setResizable(false);

        timeLabel = new JLabel(new Date().toString(), SwingConstants.CENTER);
        this.add(timeLabel);

        this.setVisible(true);

        Time timeThread = new Time();
        timeThread.start();
    }

    class Time extends Thread {
        Date now;

        @Override
        public void run() {
            while (!interrupted()) {
                now = new Date();
                timeLabel.setText(now.toString());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    interrupt();
                    break;
                }
            }
        }
    }

}