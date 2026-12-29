import javax.swing.JFrame;
import javax.swing.JLabel;

public class marquee extends JFrame {
     Thread th;
    int place;
    JLabel Label1 = new JLabel();
    
    marquee(){
        place=0;
         this.setTitle("Date & Time Frame Application");
        Label1.setHorizontalAlignment(JLabel.CENTER);
        Label1.setText("java world");
        
        this.setLayout(null);
        Label1.setBounds(place, 50, 150, 25);
       
        this.add(Label1);
       
        th =new Thread(new marqueeThread() );
        th.start();
    }
   public class marqueeThread implements Runnable{
         public void run(){
              try{
            while (true) {
               if(place>=600){
                     
                place=-150;
                }else{
                     place=place+10;
                }
               
            Label1.setBounds(place, 50, 150, 25);
             marquee.this.add(Label1);
               
              Thread.sleep(1000);
              }
        }catch(Exception e){
              Thread.currentThread().interrupt();
        }

            }

         }
    
     public static void main(String[] args){
    marquee app = new marquee();
    app.setBounds(50, 50, 600, 400);
    app.setVisible(true);
    
   }
    
}
