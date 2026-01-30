package oops;

public class B extends A{
//to showcase super keyword
	B(){
		System.out.println("hi i am sub class constructor");
	}
	void eat() {
		super.eat();
		System.out.println("i am eating-- sub class");
	}
}
