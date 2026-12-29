import java.awt.Image;
import java.awt.Point;
import java.util.HashMap;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
public class Ball extends  JFrame{
     record point <String,Point> (){};
     HashMap <String,Point> borders=new HashMap<>();
     int x;
     int y;
      JLabel imgL;

    Ball(){
      
       ImageIcon img=new ImageIcon("ball.png");
       Image scaledLabel=img.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
      imgL=new JLabel(new ImageIcon(scaledLabel));
       x=0;
        y=100;
      this.imgL.setBounds(x,y,150, 150);
      this.setLayout(null);
        this.add(imgL);
         
        Thread ballThread=new  Thread(new InnerBall());
        borders.put("left",new Point(0,0));
        borders.put("right",new Point(0,1000));
        borders.put("upper",new Point(0,0));
        borders.put("lower",new Point(0,120));
        this.setSize(1000,1000);
        this.setResizable(false);
        ballThread.start();
    }


   public class InnerBall implements Runnable{
   
    @Override
    public  void run(){
      while (true) {
        int dx=0;
        int dy=0;
    
        if((x<=500 &&y<=500  ) ){
           dx=2;
           dy=-2;
         

        }else if(x>=500&& y<=500 ){
          
          dx=2;
           dy=2;
        }else if( x>=500 && y>=500){
           dx=-2;
           dy=2;
        }else if(x<=500 &&y>=500){
           dx=-2;
           dy=-2;
         
        }
        
        if(x+dx+150<0 || x+dx+150>1000  ){
       
          dx=-dx;
        }
        if((y+dy+150)<0|| (y+dy+150)>1000){
           dy=-dy;
        }
        x+=dx;
        y+=dy;
      // System.out.print(x + " "+y);
        SwingUtilities.invokeLater(()->imgL.setLocation(x,y));
        try{
            Thread.sleep(5);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
      }
    }
    
   }

    public static void main(){
        Ball ball=new Ball();
        ball.setVisible(true);
        ball.setBounds(20,20,1000,800);
    }
}
