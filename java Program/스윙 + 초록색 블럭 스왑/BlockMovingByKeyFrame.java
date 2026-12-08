import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockMovingByKeyFrame extends JFrame{
	public BlockMovingByKeyFrame() {
		super("10장_스윙_김윤호_22011668");
		setSize(300, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.add(new JLabel("상하좌우 키로 블록 이동시킬 수 있습니다. (김윤호)"), BorderLayout.NORTH);
		MyPanel gridPanel = new MyPanel();
		c.add(gridPanel, BorderLayout.CENTER);
		setVisible(true);
		
		gridPanel.setFocusable(true);
		gridPanel.requestFocus();
	}
	
	static class MyPanel extends JPanel{
		private final static int ROWS = 5, COLS = 5;
		private JLabel labels [][] = new JLabel [ROWS][COLS];
		
		private int curCol = 2, curRow = 2;
		private final static Color BLOCKCOLOR = Color.BLUE;
		private final static Color LINECOLOR = Color.PINK;
		private final static Color BASECOLOR = Color.WHITE;
		
		public MyPanel() {
			setLayout(new GridLayout(ROWS, COLS, 1, 1));
			setBackground(LINECOLOR);
			
			for(int i = 0;i<labels.length;i++)
			{
				for(int j = 0;j<labels[i].length;j++)
				{
					labels[i][j] = new JLabel();
					labels[i][j].setOpaque(true);
					labels[i][j].setBackground(BASECOLOR);
					add(labels[i][j]);
				}
			}
			
			labels[4][4].setBackground(Color.GREEN);
			labels[curRow][curCol].setBackground(BLOCKCOLOR);
			
			this.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent e) {
					int key = e.getKeyCode();
					int prevRow = curRow;
					int prevCol = curCol;
					switch(key) {
						case KeyEvent.VK_LEFT:
							if(curCol == 0)
								break;
							curCol--;
							break;
						case KeyEvent.VK_RIGHT:
							if(curCol == COLS - 1)
								break;
							curCol++;
							break;
						case KeyEvent.VK_UP:
							if(curRow == 0)
								break;
							curRow--;
							break;
						case KeyEvent.VK_DOWN:
							if(curRow == ROWS - 1)
								break;
							curRow++;
							break;
						default:
							return;
					}
					
					Color tempColor = labels[prevRow][prevCol].getBackground();
					labels[prevRow][prevCol].setBackground(labels[curRow][curCol].getBackground());
					labels[curRow][curCol].setBackground(tempColor);
					((Component)e.getSource()).repaint();
				}
			});
		}
		
		private int getArrayIndex(int x, int y) {
			return COLS*y + x;
		}
	}
	
	public static void main(String[] args) {
		new BlockMovingByKeyFrame();
	}
}