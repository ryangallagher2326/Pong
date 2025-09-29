

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.Timer;


public class Ball extends JPanel implements ActionListener {
	
	int ballX = 230;
	int ballY = 190;
	
	int xDirection = 4;
	int yDirection = 4;
	
	Timer timer;
	
	
	

	Ball() {	
		this.setBounds(ballX, ballY, 10, 10);
		this.setBackground(Color.black);
		this.setOpaque(true);
		
		timer = new Timer(2, this);
		
		}
	
	public void reset() {
		ballX = 230;
		ballY = 190;
	}
	
	
	public void start() {
		timer.start();
	}
	
	
	public void changeX() {
		xDirection *= -1;
		
	}
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {		
		ballY += -yDirection;
		ballX += xDirection;
		if (ballY <= 0 || ballY >= 457) {
			yDirection *= -1;			
		}		
		if (ballX <= 20 || ballX >= 448) {
			timer.stop();
			
		}
		repaint();
		
		
	}
	

	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		this.setBounds(ballX, ballY, 10, 10);
	}

	


	
	

	
	
	

}
