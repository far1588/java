package oops;

public class MethodShadowing {

	public static void main(String[] args) {
        bb b =new bb();
        aa a=(aa)b;
		System.out.println(a.add());
		
	}

}
class aa{
	public static int add() {
		System.out.println("hi");
		return 10;
	}}
	class bb extends aa{
		public static int add() {
		System.out.println("bye");
		return 10;
	}}

