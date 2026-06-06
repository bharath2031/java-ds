
public class BinarySearch {
    public static void main(){
        int[] arr={1,2,3,4,5,6,7,8,9};
        int l=0;
        int r=arr.length-1;
        int k=7;
        while(l<=r){
            int mid = (l+r)/2;
            if(arr[mid]==k){
                System.out.println(mid);
                return;
            }
            else if(arr[mid]<k){
                l=mid+1;
            }
            else if(arr[mid]>k){
                r=mid-1;
            }
        }System.out.println("k is not found");
    }
}
