package Batch B;
import java.util.*;
public class FirstRepeatChar {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String st=sc.next();
		char arr[]=st.toCharArray();
		int n=arr.length;
		for(int i=0;i<n;i++){
		    int count=1;
		    for(int j=0;j<n;j++){
		        if(arr[i]==arr[j]&&i!=j){
		            count++;
		        }
		    }
		    if(count==1){
		        System.out.println(arr[i]);
		        return;
		    }
		}
	}
}
