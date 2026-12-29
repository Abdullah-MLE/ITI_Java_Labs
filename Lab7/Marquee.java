import javax.swing.*;
import java.awt.*;
public class Marquee extends JFrame implements  Runnable
{

    Panel panel;
    Thread th;
    public Marquee()
    {
        this.setTitle("Marquee Task");


         panel= new Panel();


        th=new Thread(this);
        th.start();

        this.add(panel);


    }


    class Panel extends JPanel
    {

        int x =1;
        @Override
        protected void paintComponent(Graphics g)
        {
            super.paintComponent(g);
            g.drawString("Hello World",x,200);

        }



    }


    @Override
    public void run ()
        {
        while(true)
        {
        panel.x+=1;
        panel.repaint();
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            if (panel.x==550)
            {
                panel.x=1;
            }
        }


        }










    public static void main(String[] args)

    {

        Marquee M =new Marquee();
        M.setBounds(50,50,600,400);
        M.setVisible(true);
    }

}
