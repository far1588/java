package arrays;


import java.util.TreeSet;

public class SortArrayInAscendingAndRemoveDuplicate {

	public static void main(String[] args) {

		 int[] a= {1,2,3,1,2,3,4};
		 TreeSet<Integer> set=new TreeSet();
		 for(int i=1;i<a.length;i++) {
			int s=a[i];
			 set.add(s);
	}
System.out.println(set);
}
}
