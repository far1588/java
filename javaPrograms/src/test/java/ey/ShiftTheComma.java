package ey;

public class ShiftTheComma {

	public static void main(String[] args) {
		//o/p:- My name is , masiha
		String str="My , name is masiha";
		String[] s = str.split(" ");
		
		String output=" ";
          for(int i=0;i<s.length;i++) {
        	  String temp=s[i];
        	  System.out.println(temp);
        	  if(temp.equals(",")) {
        		  output+=temp+" "+s[s.length-1];
        		  break;
        	  }
        	  else 
        	  {
        		  output+=temp+" ";
        	  }
          }
          System.out.println(output);
	}

	}
