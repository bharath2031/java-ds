import java.util.*;

public class productofelement{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        int res[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            int ans=1;
            for(int j=0;j<arr.length;j++){
                if(i==j){
                    continue;
                }
                ans=ans*arr[j];
            }
            res[i]=ans;
        }
        for(int i=0;i<res.length;i++){    
            System.out.print(res[i]+" ");
        }
    }
}