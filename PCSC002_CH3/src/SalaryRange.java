import java.util.Scanner; //to enter value from the keyboard

public class SalaryRange {
	public static void main(String[] args){
	
	int salary; // variable declaration
	
	Scanner keyboard = new Scanner(System.in);
	System.out.println("Please enter your salary.  ");
	salary = keyboard.nextInt();  // to accept input for user's salary
	
	if((salary >= 1000) && (salary <=1500)){ // salary range must be >= 1000 and <= 1500
		System.out.println("Clerical Staff");
	}
	
	else if((salary > 1500)&& (salary <= 2500)){ // salary range must be >1500 and <=2500
		System.out.println("Executive level");
	}
	
	else if((salary > 2500) && (salary <= 4500)){ //salary range must be >2500 and <=4500
		System.out.println("Senior Executive");
	}
	else if((salary > 4500) && (salary <= 6500)){ //salary range must be >4500 and <=6500
		System.out.println("Manager");
	}
	
	else if(salary > 6500){ //salary range which is above 6500
		System.out.println("Senior Manager or Top Management");
					}
	
	else {
					
		System.out.println("Time to find new job");
					}
					
		keyboard.close();
					
  }
}
