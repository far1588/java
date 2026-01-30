package arrays;

public class SecondMax {

	public static void main(String[] args) {
		int a[]= {200,56,60,150};
		int max=Integer.MIN_VALUE;      //-2*10^10  TO 2*10^10 OR -2*10^-31
		int smax=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				smax=max;
				max=a[i];
			}else if(a[i]>smax && a[i]!=max) {  //TO avoid if we have max 2 times
				smax=a[i];
			}
		}
  System.out.println(max);
  System.out.println(smax);
	}

}
