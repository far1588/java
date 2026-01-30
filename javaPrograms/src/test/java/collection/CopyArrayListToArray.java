package collection;

import java.util.ArrayList;

public class CopyArrayListToArray {

	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		
	Object[]	objs= al.toArray();
	
	for(Object obj:objs) {
		System.out.println(obj);
	}

	}

}
