import javax.swing.JOptionPane;
import java.text.DecimalFormat;

public class GeometryCalculator {
	public static void main(String[]args) {
		DecimalFormat df = new DecimalFormat("0.00");
		
		String numberSelected = JOptionPane.showInputDialog("Geometry Calculator:\r\n"
				+ "1. Calculate the Volume of a Cone\r\n"
				+ "2. Calculate the Volume of a Hemisphere\r\n"
				+ "3. Calculate the Volume of a Cube\r\n"
				+ "4. Quit\r\n");
		
		final double PI = 3.14;
		String radius, height;
		switch (numberSelected) {
			case "1":
				radius = JOptionPane.showInputDialog("Please eneter the radius in cm");
				height = JOptionPane.showInputDialog("Please eneter the height in cm");
				
				double formulaCone = Double.parseDouble(radius) * Double.parseDouble(radius) * Double.parseDouble(height) * PI * 1 / 3 ;
				JOptionPane.showMessageDialog(null, "The Volume of the Cone is "+ df.format(formulaCone));
				break;
			case "2":
				radius = JOptionPane.showInputDialog("Please eneter the radius in cm");
				
				double formulaHemisphere = Double.parseDouble(radius) * Double.parseDouble(radius) * Double.parseDouble(radius) * PI * 2 / 3 ;
				JOptionPane.showMessageDialog(null, "The Volume of the Hemisphere is "+ df.format(formulaHemisphere));
				break;
			case "3":
				height = JOptionPane.showInputDialog("Please eneter the height in cm");
				
				double formulaCube = 2 / 3 * Double.parseDouble(height) * Double.parseDouble(height) * Double.parseDouble(height) * PI;
				JOptionPane.showMessageDialog(null, "The Volume of the Cube is "+ df.format(formulaCube));
				break;
			case "4":
				JOptionPane.showMessageDialog(null, "Quitting the program");
				break;
			default:
				JOptionPane.showMessageDialog(null, "Not a valid input!", "Invalid", JOptionPane.ERROR_MESSAGE);
		}
	}
}
