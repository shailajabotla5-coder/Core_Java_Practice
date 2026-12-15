package Arrays_exp;

public class MaxSumOf_SubArray {

	public static void main(String[] args) {
		int[] a= {5,-1,5,7,9,8};
		int k=3;
		 int sum=0;
		 
		for(int i=0;i<k;i++) {
		sum=sum+a[i];
		}
		int max=sum;
		
		for(int i=k;i <a.length;i++) {
			sum=sum-a[i-k]+a[i];
			if(sum>max) {
				max=sum;
			}
				
			
		}
		System.out.println("Maximum sum  :"+max);
	}

}
