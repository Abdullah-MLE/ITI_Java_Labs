import javax.swing.JFrame;
import javax.swing.JLabel;

public class TextBanner extends JFrame implements Runnable {
    Thread th;
    JLabel label;
    int x;
    int y;

    public TextBanner(){
        label = new JLabel("Java World");
        setLayout(null);

        x = 100;
        y = 150;
        label.setBounds(x, y, 200, 50);

        setSize(800, 400);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        add(label);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        th = new Thread(this);
        th.start();
    }

    public void run() {
        while (true) {
            
            try{
                Thread.sleep(50);
                x = x + 5;
                if (x >= 800) {
                    x = -200;
                }
                label.setLocation(x, y);
            }catch(InterruptedException e) {
                return;
            }
        }
    }

    public static void main(String[] args) {
    new TextBanner();
}

    
}
