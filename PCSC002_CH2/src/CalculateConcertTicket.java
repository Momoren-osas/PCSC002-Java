import java.util.Scanner;

public class CalculateConcertTicket {
	public static void main(String[]args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the total amount in RM:");
		double amountMYR = input.nextDouble();
		
		//convert MRY to USD
		double amountUSD = amountMYR / 4.4;
		
		//round of decimal places during conversion from MYR to USD
		
		amountUSD = Math.round(amountUSD * 100) / 100.0; //had to keep decimal when dividing to keep it a double
		
		System.out.println("The amount converted from MRY to USD is:\n$"+amountUSD);
		
		System.out.println("Enter the seat price of the ticket in USD:");
		double ticketPrice = input.nextDouble();
		
		//calculate how many tickets the user can purchase
		double amountTicketsPurchasable = amountUSD / ticketPrice;
		
		//round to nearest purchasable amount of tickets
		amountTicketsPurchasable = (int)amountTicketsPurchasable;
		
		System.out.println("The amount of BlackPink tickets you can purchase is: "+amountTicketsPurchasable);
		
		input.close();
	}
}
