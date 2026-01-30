package arrays;

public class Duplicate2WithoutUsingCollections {

	public static void main(String[] args) {
	int []a= {1,2,5,2,1,4,5,6,1,1};
	
	for(int i=0;i<a.length;i++) {
		int count=1;
		for(int j=i+1;j<a.length;j++) {
			if(a[i]==a[j]) {
				count++;
				a[j]=-1;
			}
		}
		if(count>1 && a[i]!=-1) {
		 System.out.println(a[i]+" --> "+count);
	}

	}

}}
