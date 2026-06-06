public class MaxProductSubarray {
    public static void main(String[] args) {
		int arr[]={-1, -3, -10, 0, 6};
		int n=arr.length;
		int max=0;
		for(int i=0;i<n;i++){
		    int prod=1;
		    for(int j=i;j<n;j++){
		        prod*=arr[j];
		        if(prod>max){
		            max=prod;
		        }
		    }
		}
		System.out.println(max);
	}
}
