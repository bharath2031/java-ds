import java.util.*;
public class OccuranceOfI {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = s.nextInt();
        }
        int i = s.nextInt();
        int j = s.nextInt();
        int count = 0;
        for(int k=0; k<n; k++){
            if(arr[k]== i) count++;
            if(arr[k]==j) break;
        }
        System.out.println(count);
    }
}
