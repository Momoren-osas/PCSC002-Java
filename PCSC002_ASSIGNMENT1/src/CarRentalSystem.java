import javax.swing.JOptionPane;
import java.text.DecimalFormat;

public class CarRentalSystem {
	public static void main(String[]args) {
		
		DecimalFormat df = new DecimalFormat("0.00");

		String[] carType = {"Compact","Sedan","SUV"};
		
		Object selectedCarType = JOptionPane.showInputDialog(null, "Please select the car type that you want to rent", "Select Car Type",JOptionPane.QUESTION_MESSAGE, null, carType, carType[0]);
		
		String[] rentalDuration = {"Daily","Weekly","Monthly"};
		
		Object selectedRentalDuration = JOptionPane.showInputDialog(null, "Please select the rental duration", "Select rental duration",JOptionPane.QUESTION_MESSAGE, null, rentalDuration, rentalDuration[0]);
		
		double baseRentalPrice = 0.00;//had to initialize a value since sometimes it doesn't detect any value
		
		//.tostring() converts the data type from object into a string data type
		switch(selectedCarType.toString()) {
			case "Compact":
				baseRentalPrice = 30.50;
				
				JOptionPane.showMessageDialog(null, "Your base rental price for a "+selectedCarType.toString()+" is $"+df.format(baseRentalPrice),"Base Rental Price for car", JOptionPane.INFORMATION_MESSAGE);
				break;
				
			case "Sedan":
				baseRentalPrice = 50.00;
				
				JOptionPane.showMessageDialog(null, "Your base rental price for a "+selectedCarType.toString()+" is $"+df.format(baseRentalPrice),"Base Rental Price for car", JOptionPane.INFORMATION_MESSAGE);
				break;
				
			case "SUV":
				baseRentalPrice = 80.96;
				
				JOptionPane.showMessageDialog(null, "Your base rental price for a "+selectedCarType.toString()+" is $"+df.format(baseRentalPrice),"Base Rental Price for car", JOptionPane.INFORMATION_MESSAGE);
				break;
		}
		
		double totalRentPrice = 0.00;
		final double WEEKLYPLANDISCOUNT = 0.15, MONTHLYPLANDISCOUNT = 0.30;
		
		//.tostring() converts the data type from object into a string data type
		switch(selectedRentalDuration.toString()){
			case "Daily":
				String enterRentedDays = JOptionPane.showInputDialog(null, "Please input how many days do you want to rent","Input renting days",JOptionPane.QUESTION_MESSAGE);
				int rentedDays = (int)Double.parseDouble(enterRentedDays);
				
				if (rentedDays >= 0) {
					totalRentPrice = rentedDays * baseRentalPrice;
					
					JOptionPane.showMessageDialog(null, "Your total renting price for "+rentedDays+" days is $"+df.format(totalRentPrice),"total rent price",JOptionPane.INFORMATION_MESSAGE);
				}
				else {
					JOptionPane.showMessageDialog(null, "Please try not to put NEGATIVE numbers","Warning",JOptionPane.WARNING_MESSAGE);
				}
				break;
				
			case "Weekly":
				String enterRentedWeeks = JOptionPane.showInputDialog(null, "Please input how many weeks do you want to rent","Input renting weeks",JOptionPane.QUESTION_MESSAGE);
				
				int rentedWeeks = (int)Double.parseDouble(enterRentedWeeks);
				
				if (rentedWeeks >= 0) {
					totalRentPrice = (7 * rentedWeeks * baseRentalPrice) * (1 - WEEKLYPLANDISCOUNT);
					
					JOptionPane.showMessageDialog(null, "Your total renting price for "+ rentedWeeks+" weeks is $"+df.format(totalRentPrice),"total rent price",JOptionPane.INFORMATION_MESSAGE);
				}
				else {
					JOptionPane.showMessageDialog(null, "Please try not to put NEGATIVE numbers", "Warning",JOptionPane.WARNING_MESSAGE);
				}
				break;
				
			case "Monthly":
				String enterRentedMonths = JOptionPane.showInputDialog(null, "Please input how many months do you want to rent","Input renting months",JOptionPane.QUESTION_MESSAGE);
				
				int rentedMonths = (int)Double.parseDouble(enterRentedMonths);
				
				if(rentedMonths >= 0) {
					totalRentPrice = (30 * rentedMonths * baseRentalPrice) * (1 - MONTHLYPLANDISCOUNT);
					JOptionPane.showMessageDialog(null, "Your total renting price for "+rentedMonths+" months is $"+df.format(totalRentPrice),"total rent price",JOptionPane.INFORMATION_MESSAGE);
				}
				else {
					JOptionPane.showMessageDialog(null, "Please try not to put NEGATIVE numbers","Warning",JOptionPane.WARNING_MESSAGE);
				}
				break;
		}
	}
}
