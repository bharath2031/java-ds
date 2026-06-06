import java.util.*;
public class MaxAndMinRange {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int n = s.nextInt();
        int[] arr1 = new int[n];
        for(int i=0; i<n; i++){
            arr1[i] = s.nextInt();
        }
        int m = s.nextInt();
        int[] arr2 = new int[m];
        for(int i=0; i<m; i++){
            arr2[i] = s.nextInt();
        }
        for(int i=0; i<n; i++){
            if(arr1[i]<min){
                min = arr1[i];
            }
            if(arr1[i]>max){
                max = arr1[i];
            }
        }
        boolean range = true;
        for(int i=0; i<m; i++){
            if(arr2[i]<min || arr2[i]>max){
                range = false;
                break;
            }
        }
        System.out.print(range);

    }
}
