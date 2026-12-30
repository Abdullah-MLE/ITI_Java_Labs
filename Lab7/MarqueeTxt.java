
import java.awt.*;
import javax.swing.*;

public class MarqueeTxt extends JFrame {

    private final JLabel txt;
    private int x;

    public MarqueeTxt() {
        setTitle("Banner Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLayout(null);
        txt = new JLabel("I hate Java");
        txt.setFont(txt.getFont().deriveFont(50f));
        Dimension size = txt.getPreferredSize();
        x = -size.width;
        txt.setBounds(x, 200, size.width + 40, size.height);
        add(txt);
        setVisible(true);
        Thread thread = new Thread(new Marquee());
        thread.start();
    }

    private class Marquee implements Runnable {

        @Override
        public void run() {
            while (true) {
                x += 10;
                x = x > getWidth() ? -txt.getWidth() : x;
                txt.setLocation(x, txt.getY());
                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        new MarqueeTxt();
    }
}
