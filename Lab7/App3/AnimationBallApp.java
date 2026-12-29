
import java.util.Date;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

class AnimationBallApp extends JFrame {
    // private static String sentence;
    private static class Holder {
        private final static AnimationBallApp instance = new AnimationBallApp();
    }

    public static AnimationBallApp getInstance(){
        return Holder.instance;
    }

    
    private AnimationBallApp(){
        this.setTitle("Animation Ball");
        this.setLayout(null);
        this.setBounds(50, 50, 600, 400);
        Thread thread1 = new Thread(new DateThread(), "DateThread1");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        thread1.setDaemon(true);
        thread1.start();
    }

    private ImageIcon getResizedIcon(String path, int width, int height) {
    ImageIcon original = new ImageIcon(path);

    Image image = original.getImage().getScaledInstance(
        width,
        height,
        Image.SCALE_SMOOTH
    );

    return new ImageIcon(image);
    }
    
    private class DateThread implements Runnable{
        boolean toggleX = true;
        boolean toggleY = true;
        private int currentX = 0;
        private int currentY = 150;
        private final JLabel label = new JLabel(getResizedIcon("ball.png", 40, 40));
        private DateThread(){
            label.setLocation(currentX,currentY);
            label.setSize(40, 40);
            AnimationBallApp.this.add(label);
        }
        @Override
        public void run(){
            while(true) {
                SwingUtilities.invokeLater(() -> label.setLocation(currentX, currentY));
                // label.setLocation(currentX, currentY);

                int maxX = AnimationBallApp.this.getContentPane().getWidth() - label.getWidth();
                int maxY = AnimationBallApp.this.getContentPane().getHeight() - label.getHeight();

                if (currentX >= maxX) toggleX = false;
                if (currentX <= 0) toggleX = true;

                if (currentY >= maxY) toggleY = false;
                if (currentY <= 0) toggleY = true;

                currentX += toggleX ? 1 : -1;
                currentY += toggleY ? 1 : -1;
                try{
                    Thread.sleep(10);
                } catch(InterruptedException ex){
                    System.out.println(ex.getMessage());
                }
            }
        }
    }
}
