package oops;

public class MethodOverLoading {

	public static int add(int a, int b,int c){
	   return a+b+c;
	}
	
	public static int add(int a, int b) {
		return a+b;
	}
	
	public static void main(String[] args) {
		
		System.out.println(add(10,20));
	}

}
