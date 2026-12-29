import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JFrame;
public class TextBanner extends JFrame implements Runnable  {
    private JTextField textField ;
    int counter;
    public TextBanner(){
           this.setTitle("java Banner");
           counter=0;
             this.setLayout(null);
     textField=new JTextField(30);
    //  textField.setHorizontalAlignment(JTextField.CENTER);
     this.add(textField);
    this.setBounds(50,50,600,700);
       this.setVisible(true);
       this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       Thread th=new Thread(this);




       th.start();
    }
 public void run() {
    while (true) {
        try {
            if (counter < 70)
                counter++;
            else
                counter = 0;

            int x = counter * 10;

            SwingUtilities.invokeLater(() -> {
                textField.setBounds(x, 200, 80, 40);
                textField.setText("java World");
            });

            Thread.sleep(1000);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            break;
        }
    }
}
    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new TextBanner());
}
}
