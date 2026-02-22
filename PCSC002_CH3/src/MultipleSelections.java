import java.util.Scanner;
public class MultipleSelections {

	public static void main(String[] args){
		
		String level;
		int salary;
		
		Scanner keyboard = new Scanner (System.in);
		
		System.out.println("Please enter level");
		level = keyboard.nextLine();
		
		System.out.println("Please enter salary");
		salary = keyboard.nextInt();
		
		keyboard.close();
		switch (level){
		case "Top Management":
		case "Senior Manager":
			if (salary > 8000){
				System.out.println("High income earner");
				
			}
			break;
		
		case "Manager":
		case "Senior Executive":
			if ((salary <8000) && (salary > 5000)){
				System.out.println("Time to earn more");
			}
			else
				System.out.println();
			break;
			
		default: System.out.println("How to survive like this?");
			}
	}
}
