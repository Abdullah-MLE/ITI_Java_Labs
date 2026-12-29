package Threads;

import javax.swing.*;
public class BannerApplication extends JFrame {
    JLabel label =  new JLabel();
    JPanel panel = new JPanel();

    int x = 0;
    int y = 200;

    public BannerApplication() {
        this.setTitle("Banner Application");
        this.setSize(500 , 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel.setLayout(null);

        label.setText("Ayoooh");
        label.setBounds(x, y, 100, 30);

        panel.add(label);
        this.add(panel);

        this.setVisible(true);

        Thread th = new Thread(new BannerThread());
        th.start();
    }

    class BannerThread implements Runnable {
        @Override
        public void run() {
            while (true){
                x += 5;
                SwingUtilities.invokeLater(() -> {
                    label.setLocation(x, y);
                });
                if (x > panel.getWidth())
                    x = -label.getWidth();
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(BannerApplication::new);
    }

}