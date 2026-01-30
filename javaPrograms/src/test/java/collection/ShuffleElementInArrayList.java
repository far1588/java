package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ShuffleElementInArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        System.out.println("before shuffling");
        
        Iterator it= al.iterator();
        while(it.hasNext()) {
        	System.out.println(it.next());
        }
        System.out.println();
        
        	Collections.shuffle(al);
        	
        	System.out.println("after shuffling");
        	
        	Iterator itt= al.iterator();
            while(itt.hasNext()) {
            	System.out.println(itt.next());
        }
	}

}

