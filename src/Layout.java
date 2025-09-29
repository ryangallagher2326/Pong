

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Layout extends JPanel implements KeyListener, ActionListener{
	
	Block left = new Block(10, 175);
	Block right = new Block(10, 175);
	Ball ball = new Ball();
	
	int count = 0;
	JLabel score = new JLabel();
	
	int yPos = 100;
	int moveSpeed = 3;
	Timer timer;
	
	boolean upIsPressed = false;
	boolean downIsPressed = false;
	
	int counter = 0;
	
	JLabel label = new JLabel("Press the space bar to begin");
	
	int highest = 0;
	
	JLabel end = new JLabel();
	JLabel text = new JLabel("Your final score is: " + count);
	JButton play = new JButton("Play Again");
	JLabel high = new JLabel("High Score: " + highest);
	

	
	
	Layout() {
		
		
		left.setBounds(20, yPos, 10, 175);
		right.setBounds(455, yPos, 10, 175);
		ball.setBounds(230, 190, 10, 10);
		
		this.add(left);
		this.add(right);
		this.add(ball);
		
		this.addKeyListener(this);
		this.setFocusable(true);
		this.requestFocus();
		this.setLayout(null);
		
		
		timer = new Timer(1, this);
		timer.start();
		
		score.setText("Score: " + count);
		this.add(score);
		score.setBounds(215, 1, 80, 20);
		score.setForeground(Color.black);
		
		this.add(label);
		label.setBounds(90, 50, 340, 30);
		label.setBackground(Color.white);
		label.setForeground(Color.black);
		label.setFont(new Font("Arial", Font.PLAIN, 24));
		
		end.setBackground(Color.black);
		end.setBounds(0, 0, 500, 500);		
		end.add(text);
		end.add(play);
		end.add(high);
		end.setLayout(null);
		
		
		text.setBounds(140, 145, 300, 50);
		text.setForeground(Color.white);
		text.setFont(new Font("Arial", Font.PLAIN, 24));
		
		play.setBounds(148, 230, 200, 50);
		play.setForeground(Color.white);
		play.setBackground(Color.magenta);
		play.setFont(new Font("Arial", Font.PLAIN, 24));
		play.setBorder(null);
		play.setFocusPainted(false);
		play.addActionListener(this);
		
		high.setBounds(185, 290, 200, 50);
		high.setForeground(Color.gray);
		high.setBackground(Color.black);
		high.setFont(new Font("Arial", Font.ITALIC, 20));
		
		
		
		end.setVisible(false);
		play.setVisible(false);
		text.setVisible(false);
		high.setVisible(false);
		end.setOpaque(true);
		
		
		
		this.add(end);
		
		
		
		
		
	}                  
	
	public void setHighest() {
		if (count > highest) {
			highest = count;
			high.setText("High Score: " + highest);
		}
	}
	
	
	public int getTopValue() {
		return left.getY();
	}
	public int getBottomValue() {
		return left.getY() + 175;
	}
	

	public void actionPerformed(ActionEvent e) {
		if (((ball.getX() > 442 && ball.getX() <= 446) || (ball.getX() <= 32 && ball.getX() >= 28)) && (ball.getY() >= this.getTopValue() && ball.getY() <= this.getBottomValue())) {
			ball.changeX();
			count += 1;
			setHighest();
			repaint();
		}
		if (upIsPressed && yPos > 0) {
			yPos -= moveSpeed;
			repaint();
		}
		
		else if (downIsPressed && yPos < 287) {
			yPos += moveSpeed;
			repaint();
		}
		
		if (ball.getX() <= 20 || ball.getX() >= 448) {
			text.setText("Your final score is: " + count);
			end.setVisible(true);
			play.setVisible(true);
			text.setVisible(true);
			high.setVisible(true);
			timer.stop();
			revalidate();
			repaint();
		}
		
		if (e.getSource() == play && play.isVisible()) {
			yPos = 100;
			left.setBounds(20, yPos, 10, 175);
			right.setBounds(455, yPos, 10, 175);
			ball.setBounds(230, 190, 10, 10);
			ball.reset();
			label.setVisible(true);
			count = 0;
			end.setVisible(false);
			play.setVisible(false);
			text.setVisible(false);
			high.setVisible(false);
			
			
			repaint();
			
			timer.start();
		}
		
		
		
	}
		
	

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_UP  && yPos > 0) {
			upIsPressed = true;
			yPos -= moveSpeed;
			repaint();
		}
		else if (e.getKeyCode() == KeyEvent.VK_DOWN && yPos < 287) {
			downIsPressed = true;
			yPos += moveSpeed;
			repaint();
		}
		
		if (e.getKeyCode() == KeyEvent.VK_SPACE) {
			ball.start();
			label.setVisible(false);
		}

		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		upIsPressed = false;
		downIsPressed = false;
		
	}


	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		left.setBounds(20, yPos, 10, 175);
		right.setBounds(455, yPos, 10, 175);
		score.setBounds(215, 0, 80, 20);
		score.setText("Score: " + count);
		
	}
		
	}
