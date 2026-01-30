package ey;

public class reverseParticularWordiNASentence {

	public static void main(String[] args) {
		String s="my name is masiha";
		
		String[] str = s.split(" ");
		//System.out.println(str);
     String r="";
			String s3 = str[3];
			for(int i=s3.length()-1;i>=0;i--) {
				//char sub = s3.charAt(i);
				r=r+s3.charAt(i);
				//System.out.println(r);
				
			}
		String	t=s.replace(str[3], r);
			System.out.println(t);
		}
	
	}


