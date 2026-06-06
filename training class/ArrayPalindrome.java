import java.util.Scanner;

public class ArrayPalindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={1,2,3,1};
        int i=0;
        int j=arr.length-1;
        int n=0;
        while(i!=j){
            if(arr[i]==arr[j]){
                n=1;
                i++;
                j--;
            }
            else{
                n=0;
                break;
            }
        }
        if(n==1){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
	}
}
