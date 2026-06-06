public class SecondmaxProductofsubarray {
    public static void main(String[] args) {
		int arr[]={1,2,3,4};
		int n=arr.length;
		int x=10;
		int count=0;
		for(int i=0;i<n;i++){
		    for(int j=i;j<n;j++){
		        int prod=1;
		        for(int k=i;k<=j;k++){
		            prod*=arr[k];
		        }
		        if(prod<x){
		            count+=1;
		        }
		    }
		}
		System.out.println(count);
	}
}
