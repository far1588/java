package stringsforaword;

public class AphabetCharacterNumber {

	public static void main(String[] args) {

		String s="ashfkjsdahfkj435425&^%$";
		int alpha=0,num=0,spl=0;
		for(int i=0;i<=s.length()-1;i++) {
		
		  char	ch=s.charAt(i);
		  if((ch>='a' && ch<'z')||(ch>='A' &&  ch<='Z')){
			  alpha++;
		}
		  else if(ch>='0' && ch<='9') {
			  num++;
		  }else
			  spl++;
	}
System.out.println(alpha);
System.out.println(num);
System.out.println(spl);
}

}