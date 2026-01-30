package stringsforaword;

public class PalindromWithOutUsingThirdVariable {

	public static void main(String[] args) {
		String s="mom";
		for(int i=0;i<s.length();i++) {
		if(s.charAt(i)==s.charAt(s.length()-1-i)) {
			System.out.println("is  pal");
		}else {
			System.out.println("is not pal");
		}
		}
	}
}
