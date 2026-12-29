
import java.awt.*;
import javax.swing.*;

public class BallApplication extends JFrame {

    public BallApplication() {
        setTitle("Moving Ball Application");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BallPanel panel = new BallPanel();
        add(panel);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    class BallPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.setColor(Color.BLACK);
            g.fillOval(100, 100, 30, 30);
        }
    }

    public static void main(String[] args) {
        new BallApplication();
    }
}
