package oops;

public class Abstraction {

	public static void main(String[] args) {
    calculator c=new calculator();
    System.out.println(c.add(10,20));
		
	}

}

abstract class claci{
	abstract public int add(int a, int b);
	abstract public int sub(int a, int b);
}
class calculator{
	public int add(int a,int b) {
		return a+b;
	}
	public int sub(int a,int b) {
		return a-b;
	}
}
