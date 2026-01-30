package assign;

import java.util.HashMap;
import java.util.Map.Entry;

public class OccurofNumInarray2 {

	public static void main(String[] args) {
		int a[]= {1,2,3,2,3,4};
		HashMap<Integer, Integer> map=new HashMap<Integer, Integer>();
		for(int i=0;i<a.length;i++) {
			if(map.containsKey(a[i]))
			{
				map.put(a[i], map.get(a[i])+1);
			}else
			{
				map.put(a[i], 1);
			}
			
		}
//System.out.println(map);
       for(Entry<Integer, Integer> m:map.entrySet()) {
    	   if(m.getValue()==1) {
    		   System.out.println(m.getKey()+"=="+m.getValue());
    	   }
       }
	}
	

}
