package training class;

public class Maxsumofincreasingelement {
    public static void main(String[] args){
        int arr[]={1,200,4,600,4,900};
        int max=0;
        int sum=0;
        for(int i=1;i<arr.length;i++){
            
            if(arr[i]>arr[i-1]){
                sum=arr[i-1]+arr[i];
                if(sum>max){
                    max=sum;
                }
            }
            else{
                sum=0;
            }
        }
        System.out.println(max);
    }
}
