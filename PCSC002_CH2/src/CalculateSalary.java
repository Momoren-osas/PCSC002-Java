import java.util.Scanner;

public class CalculateSalary {
	public static void main(String[]args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter your hourly pay rate($):");
		double hourlyPayRate = input.nextDouble() ;
		
		System.out.println("Enter your hours worked in a month:");
		double hoursWorked = input.nextDouble();
		
		double salary = hourlyPayRate * hoursWorked;
		System.out.println("Your total salary for the month is: $"+ salary);
		
		input.close();
	}
}
