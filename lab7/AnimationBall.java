import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Image;

public class AnimationBall extends JFrame implements Runnable{
    Thread th;
    JLabel ball;
    int x = 100;
    int y = 100;

    int dx = 2;
    int dy = 2;

    public AnimationBall(){
        ImageIcon ballicon = new ImageIcon("ball.png");
        Image img = ballicon.getImage();

        Image resized = img.getScaledInstance(50, 50, Image.SCALE_SMOOTH);

        ball = new JLabel(new ImageIcon(resized));

        setLayout(null);
        ball.setBounds(x, y, 50, 50);
        setSize(800, 400);
        //ball.setHorizontalAlignment(JLabel.CENTER);
        //ball.setVerticalAlignment(JLabel.CENTER);

        add(ball);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        th = new Thread(this);
        th.start();

    }
    @Override
    public void run(){
        while(true){
           try {
            Thread.sleep(20);

            x = x + dx;
            y = y + dy;
            if (x <= 0 || x + 50 >= getContentPane().getWidth()) {
                dx = -dx;
            }
            if (y <= 0 || y + 50 >= getContentPane().getHeight()) {
                dy = -dy;
            }

            ball.setLocation(x,y);
            }catch(InterruptedException e) {
                return;
            }

        }
    }

    public static void main(String[] args) {
    new AnimationBall();
}
}
