import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Image;
public class BallGame extends JFrame{
     Thread th;
     int placeX;
     int placeY;
     int dirX;
     int dirY;
      JLabel ball ;
      int ballWidth;
int ballHeight;
    BallGame(){
        dirX =2;
        dirY= -2;
        placeX=1;
        placeY =200;
       ImageIcon originalIcon = new ImageIcon("ball.png");

Image scaledImage = originalIcon.getImage().getScaledInstance(
    40, 40,
    Image.SCALE_SMOOTH
);

ImageIcon ballIcon = new ImageIcon(scaledImage);

ball = new JLabel(ballIcon);
         this.setLayout(null);
        ballWidth = ballIcon.getIconWidth();
ballHeight = ballIcon.getIconHeight();

ball.setBounds(placeX, placeY, ballWidth, ballHeight);
         
        
     
        this.add(ball);
        th = new Thread(new BallGameThread());
         
        th.start();
    }
    class BallGameThread implements  Runnable{
        public void run(){
            try{
                while (true) {
                    if(placeX <=0||placeX+ballWidth>=600){
                        dirX =-dirX;
                    }
                    if(placeY<=0 || placeY+ballHeight >=400){
                        dirY=-dirY;
                    }
                   
                    placeX+=dirX;
                        placeY+=dirY;
                   ball.setBounds(placeX, placeY, ballWidth, ballHeight);
       
                     
                     Thread.sleep(50);

                    
                }

            }catch(Exception e){
              Thread.currentThread().interrupt();
        }

        }
       
    }
    public static void main(String[] args){
    BallGame app = new BallGame();
    app.setBounds(50, 50, 600, 400);
    app.setVisible(true);
    
   }
}
