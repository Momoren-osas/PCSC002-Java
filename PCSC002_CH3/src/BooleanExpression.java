
public class BooleanExpression {
	public static void main (String[] args) {
		int y =2, x = -4, z = 300, w = 2;
		
		System.out.println((y > x)&&!(y>=z));
		System.out.println((z > 100)||(z < w));
		System.out.println((y * 100 - x + 100)< z);
		System.out.println((y == w && z > x)||!(x <10));
	}
}
