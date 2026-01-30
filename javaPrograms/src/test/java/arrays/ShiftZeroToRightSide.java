package arrays;

import java.util.Arrays;

public class ShiftZeroToRightSide {

	public static void main(String[] args) {
		int []a= {0,0,0,0,1,2,3,0};
		int []b=new int[a.length];
		int index=0;
		for(int i=0;i<a.length-1;i++)		{
			if(a[i]!=0) {
				b[index++]=a[i];
				//System.out.println(a[i]);
				//System.out.println(b[i]);
			}
		}
System.out.println(Arrays.toString(b));
	}

}


	