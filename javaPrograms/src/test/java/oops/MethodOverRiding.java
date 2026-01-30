package oops;

public class MethodOverRiding {

	
	public static void main(String[] args) {
  b bb=new b();
		System.out.println(bb.add(50,20));
		a aboj=bb;
		System.out.println(aboj.add(90, 30));
	}

}

class a{
public int add(int a,int b) {
	return a*b;
}}
class b extends a{

public int add(int a,int b) {
	return a-b;
}}
