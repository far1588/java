package patterns1;

public class PrintAllPossibleSubString {

	public static void main(String[] args) {
		String s="Hello";
		//re-initialization
		s=new StringBuilder(s).reverse().toString();
        for(int i=1;i<=s.length();i++)
        {
        	System.out.println(s.substring(0,i));
        }
	}

}
