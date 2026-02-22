import javax.swing.JFrame; 
import javax.swing.JScrollPane; 
import javax.swing.JTable; 
 
public class FrameTable extends JFrame { 
	JTable table; 
 
	FrameTable(){ 
		super ("Order Details"); 
		String headers[] = { "Code", "Product Name", "Quantity" }; 
		String data[][] = {{ "1101", "Hello Kitty", "3"}, 
					{"1102", "Power Ranger", "4"}, 
					{"1103", "Bumblebee", "10"}, 
					{"1104", "Mickey Mouse", "15"}, 
					{"1105", "Frozen", "21"}, 
					{"1106", "Sonic Hedgehog", "13"}}; 
 
       table = new JTable(data, headers);       
 
       getContentPane().add(new JScrollPane(table));  
       setSize(500, 150); 
       setVisible(true);  
       setLocationRelativeTo(null);  
	} 
 
public static void main (String[] args) { 
	new FrameTable(); 
	} 
}
