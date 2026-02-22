import java.util.Scanner;

public class CalculatePartTimeSalary {
	public static void main(String[]args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter your hourly pay rate(Rm):");
		double hourlyPayRate = input.nextDouble() ;
		
		System.out.println("Enter your hours worked in a month:");
		double hoursWorked = input.nextDouble();
		
		double salary = hourlyPayRate * hoursWorked;
		
		System.out.println("total salary is: RM"+salary);
		if (salary < 2000) {
			System.out.println("\nneed to work more");
		}
		
		input.close();
	}
}
