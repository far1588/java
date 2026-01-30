package numbers;

public class TwoNumWithOutUsinThirdVariable {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		
		System.out.println("Before swaping");
		System.out.println( "value of a "+a);
		System.out.println("value of b "+b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("After swapping");
		System.out.println( "value of a "+a);
		System.out.println("value of b "+b);
	}

}
