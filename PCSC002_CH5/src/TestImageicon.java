import javax.swing.*;
import java.awt.*;

public class TestImageicon extends JFrame {

//pls save 4 images and put the file path that you have saved them 
//the below image name and file path are based on the images that I have saved on my desktop

	private ImageIcon usIcon = new ImageIcon("D:\\Flags\\China.jpg"); 
	private ImageIcon myIcon = new ImageIcon("D:\\Flags\\france.jpg");
	private ImageIcon frIcon = new ImageIcon("D:\\Flags\\Germany.jpg");
	private ImageIcon ukIcon = new ImageIcon("D:\\Flags\\Russia.jpg");
	
	public TestImageicon() {
		setLayout(new GridLayout(1, 4, 5, 5));
		add(new JLabel(usIcon));
		add(new JLabel(myIcon));
		add(new JButton(frIcon));
		add(new JButton(ukIcon));	
	}

		/**Main method */
	public static void main(String[] args) {
		TestImageicon frame = new TestImageicon();
		frame.setTitle("TestImageIcon");
		frame.setSize(200, 200);
		frame.setLocationRelativeTo(null); // Center the frame
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}
