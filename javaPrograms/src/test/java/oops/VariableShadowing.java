package oops;

public class VariableShadowing {

	public static void main(String[] args) {
 box bo=new box();
 System.out.println(bo.a1);
 apple ap=bo;
// System.out.println(ap.a1);
		
	}

}
class apple{
	public int add() {
		int a1=10;
		return 10;
	}
}
class box extends apple{
	public int add1() {
		int a1=20;
		return 10;
	}
}