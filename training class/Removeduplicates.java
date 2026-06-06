import java.util.Scanner;

public class Removeduplicates {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={0,1,1,2,2,3,3};
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                arr[i+1]=-1;
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=-1){
                System.out.print(arr[i]+" ");
        
            }    
        }
	}
}
