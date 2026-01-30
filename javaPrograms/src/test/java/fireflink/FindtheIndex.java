package fireflink;

public class FindtheIndex {

	public static void main(String[] args) {
		int []a= {1,2,3,5,1,2};
		int index=0;
		for(int i=0;i<a.length-1;i++) {
			if(a[i]<a[i+1]) {
				index=i;
			}else {
				break;
			}
		}
		System.out.println(index);

	}

}
