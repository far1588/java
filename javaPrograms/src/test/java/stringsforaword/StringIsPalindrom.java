package stringsforaword;


public class StringIsPalindrom {

	public static void main(String[] args) {
		String s="Mom";
	    String rev="";
	    for(int i=s.length()-1;i>=0;i--) {
	    	char ch=s.charAt(i);
	    	rev=rev+ch;
	    }
         if(s.equalsIgnoreCase(rev)) {
        	 System.out.println("it is a palindrom");
         }else
        	 System.out.println("it is not a palindrom");
	}

}
