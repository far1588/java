package arrays;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class PrintOnlyDuplicatesInArray {

	public static void main(String[] args) {

		 int[] a= {1,2,3,1,2,3,4};
		 LinkedHashMap<Integer,Integer> hash=new LinkedHashMap();
		 for(int i=0;i<a.length;i++) {
			 int ch=a[i];
			 if(hash.containsKey(ch)) {
				 hash.put(ch, hash.get(ch)+1);
			 }else {
				 hash.put(ch, 1);
			 }
		 }
		 for(Entry<Integer,Integer> map:hash.entrySet()) {
			 if(map.getValue()>1) {
				 System.out.println(map.getKey()+"--- "+ map.getValue());
			 }
		 }
		 
		 
	}

}
