package stringsforaword;

public class CompressString {

	public static void main(String[] args) {

		String s="aabbbbfde";
		int count=0;
		for(int i=0;i<s.length()-1;i++) {
		char	ch=s.charAt(i);
		if(s.charAt(i)==s.charAt(i+1)) {
			//System.out.println(s.charAt(i));
			count++;
		}
		else {
			System.out.println(s.charAt(i)+"  "+count);
			count=1;
		}
			
		}
		System.out.println(s.charAt(s.length()-1) +"  "+ count);
	}

}
