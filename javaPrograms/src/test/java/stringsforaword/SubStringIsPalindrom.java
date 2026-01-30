package stringsforaword;


public class SubStringIsPalindrom {

	public static void main(String[] args) {

		String s="farheen";
		String s3="";
		int length=0;
		for(int i=0;i<s.length();i++) {
			for(int j=i+1;j<=s.length();j++) {
			String	s1=s.substring(i, j);
			//System.out.println(s1);
		String	s2=new StringBuilder(s1).reverse().toString();
		//System.out.println(s2);
		if(  s1.equals(s2) && length<s1.length()) {
			length=s1.length();
			s3=s1;
		}
			
			}
		}
		System.out.println(s3);
	}
}

