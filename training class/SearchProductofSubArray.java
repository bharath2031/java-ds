public class SearchProductofSubArray {
	public static void main(String[] args) {
		int arr[]={2,0,4,5};
		int x=20;
		int n=arr.length;
		boolean t=false;
		for(int i=0;i<n;i++){
		    for(int j=i;j<n;j++){
		        int prod=1;
		        for(int k=i;k<=j;k++){
		            prod*=arr[k];
		        }
		        if(prod==x){
		            t=true;
		        }
		    }
		}
		if(t==true){
		    System.out.println("Yes");
		}
		else{
		    System.out.println("No");
		}
		
	}
}