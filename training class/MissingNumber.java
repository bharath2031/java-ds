import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]={0,1,2,4,5};
        for(int i=0;i<n;i++){
            if(arr[i]!=i){
                System.out.println(i);
                break;
            }
        }
	}
}
