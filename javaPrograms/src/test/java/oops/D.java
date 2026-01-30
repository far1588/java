package oops;

public class D {

	int id;
	D(int id){
		this.id=id;
	}
	void display() {
		System.out.println(id+" id");
	}
	
	
	public static void main(String[] args) {

		D d=new D(102);
		d.display();
		
		
	}

}
