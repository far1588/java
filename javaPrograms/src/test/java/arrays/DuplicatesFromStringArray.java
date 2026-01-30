package arrays;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class DuplicatesFromStringArray {

	public static void main(String[] args) {

		  String [] s={"abc","cde","abc"};
	        LinkedHashMap<String,Integer> hash=new LinkedHashMap();
	        for(int i=0;i<s.length;i++){
	        String ch=s[i];
	        if(hash.containsKey(ch)){
	            hash.put(ch,hash.get(ch)+1);
	        }else{
	            hash.put(ch,1);
	        }
	        }
	        for(Entry<String,Integer> map:hash.entrySet()){
	            if(map.getValue()>1){
	                System.out.println(map.getKey());
	            }
	        }
	        
	    }
	
	}


