package day7.Package;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Image;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class day7 {

    public static void main(String[] args) {
        task1 t1 = new task1();
        task2 t2 = new task2();
        task3 t3 = new task3();
        t1.show();
        t2.show();
        t3.show();
    }
}

// Task 1: date and time
class task1 {

    private JLabel label = new JLabel("", SwingConstants.CENTER);

    class DateAndTime implements Runnable {

        public static String DateTime() {
            LocalDateTime Date_Time = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss a");
            String TD = Date_Time.format(formatter);
            return TD;
        }

        @Override
        public void run() {
            while (true) {
                String text = DateTime();
                label.setText(text);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }
    }

    public void show() {
        JFrame frame = new JFrame("My Window");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(label, BorderLayout.CENTER);
        frame.setVisible(true);
        Thread thread = new Thread(new DateAndTime());
        thread.start();
    }
}

// Task 2: marquee string
class task2 {

    private JLabel label = new JLabel("lololol");

    public void show() {
        Runnable job = new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame("My Window");
                frame.setSize(400, 400);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.add(label);
                int x = 0;
                label.setBounds(x, 50, 200, 30);
                frame.setVisible(true);
                while (true) {
                    x += 1;
                    label.setBounds(x, 50, 200, 30);
                    if (x == 400) {
                        x = 0;
                        label.setBounds(x, 50, 200, 30);
                    }
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        return;
                    }
                }
            }
        };
        new Thread(job).start();
    }
}

// Task 3: moving ball
class task3 {

    public void show() {
        Runnable job = new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame("My Window");
                ImageIcon icon = new ImageIcon("Pokemon png images.jpeg");
                Image small = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                JLabel ball = new JLabel(new ImageIcon(small));
                frame.setLayout(null);
                frame.setSize(400, 400);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.add(ball);
                int x = 0;
                int y = 0;
                int dx = 2;
                int dy = 2;
                ball.setBounds(x, y, 50, 50);
                frame.setVisible(true);
                while (true) {
                    x += dx;
                    y += dy;
                    int maxX = frame.getContentPane().getWidth() - 50;
                    int maxY = frame.getContentPane().getHeight() - 50;

                    if (x <= 0 || x >= maxX) {
                        dx = -dx;
                    }
                    if (y <= 0 || y >= maxY) {
                        dy = -dy;
                    }
                    ball.setLocation(x, y);
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        return;
                    }
                }
            }
        };
        new Thread(job).start();
    }
}
