package assign;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class ReverseOneWordFromSentence {

	public static void main(String[] args) {
		String s="my name is masiha masiha";
		String	[]st=s.split(" ");
		LinkedHashMap<String,Integer> hash=new LinkedHashMap();

		for(int i=0;i<st.length;i++) {
	String	ch=st[i];
		if(hash.containsKey(ch)) {
			hash.put(ch, hash.get(ch)+1);
		}else {
			hash.put(ch, 1);
		}
		}
		for(Entry<String,Integer> map:hash.entrySet()) {
			if(map.getValue()>=1) {
				System.out.println(map.getKey()+"-----"+map.getValue());
			}
		}
	

	}
	

}
