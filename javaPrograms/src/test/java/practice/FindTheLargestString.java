package practice;

public class FindTheLargestString {

	public static void main(String[] args) {
		String s="java is a programming language";
String	[]	str=s.split(" ");
         String longest=str[0];
         for(int i=0;i<str.length;i++) {
        	 if(str[i].length()>longest.length()) {
        		 longest=str[i];
        		 
        	 }
         }
         System.out.println(longest);
	}

}
