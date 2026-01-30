package arrays;

public class DuplicatesWithoutCollections {

	public static void main(String[] args) {
	
	
		int []a={1,5,5,3,3,5,2,1};
		boolean []b=new boolean[a.length];
		for(int i=0;i<a.length;i++) {
			if(b[i]==false) {
				int count=1;
				for(int j=i+1;j<a.length;j++) {
					if(a[i]==a[j]) {
						count++;
						b[j]=true;
					}
				}
				if(count>1)
					System.out.println(a[i]+" --"+count);
			}
		}
		

	}

}
