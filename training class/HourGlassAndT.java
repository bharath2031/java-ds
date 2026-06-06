import java.util.*;
public class HourGlassAndT{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int m = s.nextInt();
        int[][] arr = new int[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                arr[i][j] = s.nextInt();
            }
        }
        int maxSand = 0;
        for(int i=0; i<n-3; i++){
            for(int j=0; j<m-3; j++){
                int sum = arr[i][j]+arr[i][j+1]+arr[i][j+2]+
                                    arr[i+1][j+1]+
                          arr[i+2][j]+arr[i+2][j+1]+arr[i+2][j+2];
                if(sum>maxSand) maxSand = sum;
            }
        }
        //System.out.println(maxSand);
        int maxT = 0;
        for(int i=0; i<n-3; i++){
            for(int j=0; j<m-3; j++){
                int sum = arr[i][j]+arr[i][j+1]+arr[i][j+2]+
                                    arr[i+1][j+1]+
                                    arr[i+2][j+1];
                if(sum>maxT) maxT = sum;
            }
        }
        System.out.println("Sand: "+maxSand);
        System.out.println("T: "+maxT);
        System.out.println("Difference: "+(maxSand-maxT));
    }
}