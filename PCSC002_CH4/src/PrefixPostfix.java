
public class PrefixPostfix {
	public static void main(String[]args) {
		int myNumber, answer;
		myNumber = 17;
		System.out.println("Before incrementing, myNumber is "+ myNumber);
		answer = ++myNumber;
		System.out.println("After prefix inccrement, myNumber is "+myNumber + " and answer is "+answer);
		
		myNumber = 17;
		System.out.println("Before incrementing, myNumber is "+ myNumber);
		answer = myNumber++;
		System.out.println("After postfix inccrement, myNumber is "+myNumber + " and answer is "+answer);
	}
}
