package assign;

public class RemoveConsecutiveCharacters {

	public static void main(String[] args) {

		String s="aabbabc";
		String res="";
	     boolean flag;
		
		for(int i=0;i<s.length();i++) {
			if(i<s.length()-1 && s.charAt(i)==s.charAt(i+1)) {
				flag = false;
			}else
			{
				flag=true;
				res=res+s.charAt(i);
			}
		}
		System.out.println(res);
	}

}
