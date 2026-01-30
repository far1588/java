package assign;

public class zopsmart {

	public static void main(String[] args) {
String c = null;
		String s="abcccba";
	for(int i=0;i<s.length();i++) {
	char ch=s.charAt(i);
		c=s.replace("c", "");
	}
	System.out.println(c+","+" "+s.charAt(0)+s.charAt(0));
	}
}
