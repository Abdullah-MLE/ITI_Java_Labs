package marquee;

import javax.swing.*;

class MarqueeFrame extends JFrame{
    Thread threadMarquee;
    JLabel marqueeLable;

    MarqueeFrame() {
        this.setTitle("Marquee");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setSize(420,420);
        this.setLayout(null);

        marqueeLable = new JLabel("ITI");
        this.add(marqueeLable);

        threadMarquee = new Thread( () -> {
            int x = 0;
            while (!threadMarquee.isInterrupted()) {
                x++;
                if (x == 420) x = 0;
                marqueeLable.setBounds(x, 210, 100, 30);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    threadMarquee.interrupt();
                    break;
                }
            }
        });

        threadMarquee.start();

        this.setVisible(true);
    }
}
