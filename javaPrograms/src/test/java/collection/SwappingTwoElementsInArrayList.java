package collection;

import java.util.ArrayList;
import java.util.Collections;

public class SwappingTwoElementsInArrayList {

	public static void main(String[] args) {
		ArrayList<String> al=new ArrayList();
        al.add("apple");
        al.add("mango");
        al.add("orange");
        System.out.println("before shuffling");
        System.out.println(al);
        System.out.println();
        Collections.swap(al, 0,2 );
        System.out.println(al);

	}

}
