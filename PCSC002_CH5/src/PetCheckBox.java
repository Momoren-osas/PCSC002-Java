import javax.swing.*;
import java.awt.*;

public class PetCheckBox {
	public static void main(String[]args) {
		JFrame frame = new JFrame("Favourite Pet");
		JPanel pane = new JPanel();
		frame.add(pane);
		
		//create and label new check boxes
		JCheckBox cb1 = new JCheckBox("Dog");
		cb1.setSelected(true); //set this box as pre-checked
		JCheckBox cb2 = new JCheckBox("Cat");
		JCheckBox cb3 = new JCheckBox("Other");
		JCheckBox cb4 = new JCheckBox("Not related");
		
		//add label and boxes to window
		pane.add(new JLabel("Favourite Pets"));
		pane.add(cb1);
		pane.add(cb2);
		pane.add(cb3);
		pane.add(cb4);
		
		//set window properties
		frame.setSize(300,100);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
