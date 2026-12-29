package DateTimeApp;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Ball extends JFrame {

	private static final int BALL_SIZE = 60;
	private final JLabel ball;
	private int x = 100;
	private int y = 100;
	private int dx = 5;
	private int dy = 4;
	ImageIcon icon;

	Ball() {
		this.setVisible(true);
		setTitle("Moving Ball Application");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(600, 400);
		setLocationRelativeTo(null);
		setLayout(null);
		var url = getClass().getResource("/DateTimeApp/images/ball.png");
		ImageIcon icon = new ImageIcon(url);
		Image scaled = icon.getImage().getScaledInstance(BALL_SIZE, BALL_SIZE, Image.SCALE_SMOOTH);
		System.out.println(url);

		ImageIcon mod = new ImageIcon(scaled);
//		ball = new JPanel() {
//			@Override
//			protected void paintComponent(Graphics g) {
//				super.paintComponent(g);
//				g.fillOval(0, 0, BALL_SIZE, BALL_SIZE);
//			}
//		};

//		
//		ball.setOpaque(false);
//		ball.setBounds(x, y, BALL_SIZE, BALL_SIZE);

		ball = new JLabel(mod);
		ball.setBounds(x, y, BALL_SIZE, BALL_SIZE);
		add(ball);

		Thread thread = new Thread(new Move());
		thread.start();
	}

	private class Move implements Runnable {

		@Override
		public void run() {
			// TODO Auto-generated method stub
			while (true) {
				int maxX = getContentPane().getWidth() - BALL_SIZE;
				int maxY = getContentPane().getHeight() - BALL_SIZE;

				x += dx;
				y += dy;

				if (x <= 0 || x >= maxX) {
					dx = -dx;
					x = Math.max(0, Math.min(x, maxX));
				}
				if (y <= 0 || y >= maxY) {
					dy = -dy;
					y = Math.max(0, Math.min(y, maxY));
				}

				ball.setLocation(x, y);
				try {
					Thread.sleep(20);
				} catch (InterruptedException e) {
					e.printStackTrace();
					break;
				}
			}
		}

	}

	public static void main(String[] args) {

		new Ball();

	}

}
