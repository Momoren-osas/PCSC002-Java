import javax.swing.JFrame; 
import java.awt.Color; 
import java.awt.Font; 
 
import javax.swing.BorderFactory; 
import javax.swing.ImageIcon; 
import javax.swing.JLabel; 
import javax.swing.border.Border; 
 
public class FrameProperties { 
	public static void main (String[] args) { 
		ImageIcon image1 = new ImageIcon("D:\\Flags\\Earth.png");//add image icon 
 
		ImageIcon image2 = new ImageIcon("D:\\Flags\\solar_system.gif");
		Border border = BorderFactory.createLineBorder(Color.white,10); 
			JLabel label = new JLabel(); 
			label.setText("I Eat, Breath and Live to Code"); 
			label.setIcon(image2); 
			label.setHorizontalTextPosition(JLabel.CENTER);//set text LEFT, CENTER, RIGHT of imageicon 
			label.setVerticalTextPosition(JLabel.TOP); // set text TOP, CENTER, BOTTOM of imageicon 
			label.setForeground(new Color(52,73,94)); 
			label.setFont(new Font("8_bit_1_6",Font.PLAIN,20)); 
			label.setIconTextGap(20); 
			label.setBorder(border); 
			label.setVerticalAlignment(JLabel.CENTER);//set vertical position of icon-text within label 
			label.setHorizontalAlignment(JLabel.CENTER);//set horizontal position of icon-text with label 
 
		JFrame frame = new JFrame(); 
			frame.setTitle("Frame Design"); 
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
			frame.setResizable(false);// won't allow the frame to be resized 
			frame.setSize(800, 600); 
			frame.setVisible(true); 
			frame.getContentPane().setBackground(new Color(175,122,197));//customize background colour 
			frame.add(label); 
			frame.setIconImage(image1.getImage()); // change frame title icon 
	} 
}
