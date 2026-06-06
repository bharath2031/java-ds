import java.util.*;
public class LongestKWord {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] l = s.nextLine().split(" ");
        int k = s.nextInt();
        for(int i=0; i<l.length-1; i++){
            for(int j=i+1; j<l.length; j++){
                if(l[i].length() < l[j].length()){
                String temp = l[i];
                l[i] = l[j];
                l[j] = temp;
            }
        }
        }
        for(int i=0; i<k; i++){
            System.out.print(l[i]+" ");
        }

    }
}
