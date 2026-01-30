package collection;

import java.util.LinkedList;

public class CopyLinkedListToArray {

	public static void main(String[] args) {
		LinkedList<Integer> l=new LinkedList();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		System.out.println(l);
		
		Integer[] it=new Integer[4];
		
		l.toArray(it);
	for(Integer	itt:it) {
		System.out.println(itt);
	}
	}
}
