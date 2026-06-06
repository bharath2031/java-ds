public class MaxinSubarray {
    public static void main(String[] args) {
		int arr[]={3,2,-8,7,-1,2,3};
		int n=arr.length;
		int max=0;
		for(int i=0;i<n;i++){
		    for(int j=i;j<n;j++){
		        int sum=0;
		        for(int k=i;k<=j;k++){
		            sum+=arr[k];
		        }
		        if(sum>max){
		            max=sum;
		        }
		    }
		}
		System.out.println(max);
	}
}
