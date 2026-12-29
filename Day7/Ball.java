import javax.swing.JFrame;
import javax.swing.JLabel;

public class Ball extends JFrame{
    Thread th;
    JLabel bL=new JLabel();
    Ball(){
        this.setTitle("Ball App");
        bL.setText("Ball");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        bL.setLocation(0, 150);
        bL.setSize(bL.getPreferredSize());
        this.add(bL);
        th=new Thread(new BallThread());
        
    }
    public class BallThread implements Runnable{
        int x=0;
        int y=150;
        int dx=2;
        int dy=2;
        
        public void run(){
            while (true) {
                int maxX = getContentPane().getWidth()- bL.getWidth();
                int maxY = getContentPane().getHeight()-bL.getHeight() ;
                if(maxX>0&&maxY>0){
                    x+=dx;
                    y+=dy;

                    if (x >= maxX) {
                        x = maxX;
                        dx = -dx;
                    } else if (x <= 0) {
                        x=0;
                        dx = -dx;
                    }

                    if (y >= maxY) {
                        y=maxY;
                        dy = -dy;
                    } else if (y <= 0) {
                        y=0;
                        dy = -dy;
                    }
                    bL.setLocation(x, y);
                }
            
                try {
                   Thread.sleep(20);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
    public static void main(String[] args) {
        Ball app=new Ball();
        app.setBounds(50, 50, 600, 400);
        app.setVisible(true);
        app.th.start();
    }
}
