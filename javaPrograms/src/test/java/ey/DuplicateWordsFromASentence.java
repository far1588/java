package ey;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class DuplicateWordsFromASentence {

	public static void main(String[] args) {
		 String s="My name is masiha name is";
		    String  [] str=s.split(" ");
		        LinkedHashMap<String,Integer> hash=new LinkedHashMap();
		        for(int i=0;i<str.length;i++){
		          String ch=str[i];
		       // char    ch=s.charAt(i);
		            if(hash.containsKey(ch)){
		                hash.put(ch,hash.get(ch)+1);
		            }else{
		                hash.put(ch,1);
		            }
		        }
		        for(Entry<String,Integer> map:hash.entrySet()){
		            if(map.getValue()>1){
		                System.out.println(map.getKey()+"   "+map.getValue());
		            }
		        }

	}

}
