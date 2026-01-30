package collection;

import java.util.LinkedList;
import java.util.List;

public class SublistFromLinkedList {

	public static void main(String[] args) {
		
			LinkedList<String> l=new LinkedList();
			l.add("apple");
			l.add("mango");
			l.add("orange");
			l.add("peach");
			
			int start=1,end=3;
			
			List<String> ll = l.subList(start, end);

	}

}
