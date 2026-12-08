import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Plate4x4Frame extends JFrame{
	private Color [] color = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN,
	        Color.CYAN, Color.BLUE, Color.MAGENTA, Color.GRAY,
	        Color.PINK, Color.LIGHT_GRAY, Color.WHITE, Color.DARK_GRAY,
	        Color.BLACK, Color.ORANGE, Color.BLUE, Color.MAGENTA};
	
	public Plate4x4Frame() {
		super("4x4 Color 프레임 22011668 김윤호");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.setLayout(new GridLayout(4, 4));
		
		JLabel [] label = new JLabel [16];
		for(int i = 0;i<label.length;i++) {
			label[i] = new JLabel(Integer.toString(i));
			label[i].setOpaque(true);
			label[i].setBackground(color[i]);
			label[i].addMouseListener(new TileClickListener());
			c.add(label[i]);
		}
		setSize(500, 300);
		setVisible(true);
	}
	
	private class TileClickListener extends MouseAdapter {
		public void mousePressed(MouseEvent e) {
			JLabel clickedLabel = (JLabel) e.getSource();

			int r = (int) (Math.random() * 256);
			int g = (int) (Math.random() * 256);
			int b = (int) (Math.random() * 256);

			clickedLabel.setBackground(new Color(r, g, b));
		}
	}
	
	public static void main(String[] args) {
		new Plate4x4Frame();
	}
}