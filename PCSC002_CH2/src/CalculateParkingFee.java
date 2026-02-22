import java.text.DecimalFormat;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**The program will prompt the customer to enter their car number, 
 date, time entered into the parking lot and time exiting and calculate the parking fee
 */
public class CalculateParkingFee {
	public static void main(String[]args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Input your car plate number:");
		String carPlate = input.nextLine();
		
		System.out.println("Input the current date(DD/MM/YYYY):");
		String date = input.nextLine();
		
		System.out.println("Input the time that you entered the parking lot in 24 hour system:");
		double timeEntered = input.nextDouble();
		
		System.out.println("Input the time that you exited the parking lot in 24 hour system:");
		double timeExited = input.nextDouble();
		
		input.close();
		
		//convert the time into minutes for easier calculation
		double minEntered = (timeEntered - (int)timeEntered) * 100+ (int)timeEntered * 60;
		double minExited = (timeExited - (int)timeExited) * 100 + (int)timeExited * 60;
		
		
		double totalTimeInParking = (minExited - minEntered) / 60;
		
		//calculate the parking fee
		double parkingFee = 2.00 + ((int)totalTimeInParking - 1.00);
		
		//created a new instance and declared a variable for it for formatting decimals
		DecimalFormat df = new DecimalFormat("#.00");
		
		String displayMessage = "CAR NUMBER : "+carPlate+"\nDATE : "+date+"\nTIME(ENTER) : "+df.format(timeEntered)+"\nTIME(EXIT) : "+df.format(timeExited)+"\nTOTAL PAYMENT : RM"+df.format(parkingFee)+"\n________________________"+"\nThank You, Come Again";
		
		JOptionPane.showMessageDialog(null, displayMessage, "ABC PRIVATE PARKING", JOptionPane.INFORMATION_MESSAGE);
		
		
	}
}
