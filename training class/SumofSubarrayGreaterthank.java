public class SumofSubarrayGreaterthank {
    public static void main(String[] args){
        int[] arr={3,3,3};
        int l=arr.length;
        int x=5;
        int count=0;
        for(int i=0;i<l;i++){
            for(int j=i;j<l;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    sum+=arr[k];
                }
                if(sum>=x){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
