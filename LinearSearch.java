import java.util.*;
public class LinearSearch {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr={4,5,6,2,8,9};
        int x=9;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                System.out.println(i);
            }
        }
    }
}
