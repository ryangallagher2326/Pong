

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class StartScreen extends JPanel implements ActionListener {
	JButton startButton = new JButton();
	JLabel label = new JLabel("PONG");
	
	
	
	StartScreen() {
		
		this.setBounds(0, 0, 500, 500);
		this.setBackground(Color.black);
		this.setLayout(null);
		
		
		label.setFont(new Font("Arial", Font.PLAIN, 50));
		label.setForeground(Color.MAGENTA);
		label.setBounds(178, 140, 200, 70);
		this.add(label);
		
		startButton.setFont(new Font("Arial", Font.PLAIN, 24));
		startButton.setBackground(Color.white);
		startButton.setText("Play");
		startButton.setBounds(200, 230, 100, 50);
		startButton.setBorderPainted(false);
		startButton.setFocusPainted(false);
		startButton.addActionListener(this);
		
		this.add(startButton);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == startButton && startButton.isVisible()) {
			this.setVisible(false);
		}
		
	}
}
