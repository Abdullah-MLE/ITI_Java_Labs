import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.util.*;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.ImageIcon;

public class AnimatingBall extends JFrame implements Runnable {
    private Date d=new Date();
private JTextField textField ;
private JLabel imageLabel;
private Random r;
public AnimatingBall() {
    this.setTitle("Animating Ball");
    r= new Random();
    ImageIcon image = new ImageIcon("Minimalist Black-and-White Soccer Ball(1).png");

    Image scaled = image.getImage()
            .getScaledInstance(100, 100, Image.SCALE_SMOOTH);

    imageLabel = new JLabel(new ImageIcon(scaled));

    imageLabel.setBounds(100, 100, 100, 100);

    this.setLayout(null);
    this.add(imageLabel);

    this.setBounds(50, 50, 1000, 1000);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setVisible(true);

    Thread th = new Thread(this);
    th.start();
}
     public void run() {
     while (true) {
        try {
          
        // Generate random integers in range 0 to 999
        int r1 = r.nextInt(900);
        int r2 = r.nextInt(900);
            SwingUtilities.invokeLater(() -> {
                 imageLabel.setBounds(r1, r2, 100, 100);

            });
            Thread.sleep(500);
        }catch(Exception e){

        }
    }
    }
    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new AnimatingBall());
}
}
