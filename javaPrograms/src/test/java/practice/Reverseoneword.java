package practice;



public class Reverseoneword {

	public static void main(String[] args) {
		
		
		
		String s="today is thrusday";
		String[]	st =s.split(" ");
		
	String str=st[2];
	String r="";
	for(int j=str.length()-1;j>=0;j--) {
		r=r+str.charAt(j);
	}
	String t = s.replace(st[2], r);
	System.out.print(t);
		}
	}
		
	