package ey;

import java.util.LinkedHashMap;

import java.util.Map.Entry;

public class DuplicatesInArray {

	public static void main(String[] args) {
		  int [] str={1,2,6,5,1,2,4,5};
	        LinkedHashMap<Integer,Integer> hash=new LinkedHashMap();
	        for(int i=0;i<str.length;i++){
	          int  ch=str[i];
	       // char    ch=s.charAt(i);
	            if(hash.containsKey(ch)){
	                hash.put(ch,hash.get(ch)+1);
	            }else{
	                hash.put(ch,1);
	            }
	        }
	        for(Entry<Integer,Integer> map:hash.entrySet()){
	            if(map.getValue()>1){
	                System.out.println(map.getKey()+"   "+map.getValue());
	            }
	        }
	    }
	

	}


