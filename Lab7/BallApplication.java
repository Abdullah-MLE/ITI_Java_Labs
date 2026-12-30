
import java.awt.*;
import javax.swing.*;

public class BallApplication extends JFrame {
    Image ball;
    Panel panel;
    public BallApplication() {

        panel=new Panel();
        setTitle("Moving Ball Application");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         ball = new ImageIcon("ball.png").getImage();

        add(panel);
        setLocationRelativeTo(null);
        setVisible(true);
        new MyThread();
    }


class Panel extends JPanel
{

    int x=50;
    int y=50;
@Override
protected  void paintComponent(Graphics g)
{
    super.paintComponent(g);
    g.drawImage(ball,x,y,100,100,this);
}

}

    class MyThread implements  Runnable
    {

        Thread th ;
        int dx = 3;
        int dy = 2;
        MyThread()
        {
            th=new Thread(this);
            th.start();

        }

        @Override
        public void run() {
            while (true) {

                panel.x += dx;
                panel.y += dy;

                if (panel.x <= 0 || panel.x >= panel.getWidth() - 100) {
                    dx = -dx;
                }

                if (panel.y <= 0 || panel.y >= panel.getHeight() - 100) {
                    dy = -dy;
                }

                panel.repaint();

                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        
        }
    }




    public static void main(String[] args) {
        new BallApplication();
    }
}
