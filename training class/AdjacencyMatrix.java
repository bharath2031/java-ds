import java.util.*;
// class Node{
//     int data;
//     Node next;
//     Node(int data){
//         this.data = data;
//         this.next = null;
//     }
// }
public class AdjacencyMatrix {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[][] mat = new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                mat[i][j] = 0;
            }
        }
        int edg = s.nextInt();
        for(int i=0; i<edg; i++){
            int src = s.nextInt();
            int des = s.nextInt();
            mat[src][des] = 1;            
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }
}
