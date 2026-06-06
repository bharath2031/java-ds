public class RecursiveSubset {
    public static void Subset(int arr[],int index,int res[],int size){
        if(index==arr.length){
            for(int i=0;i<size;i++){
                System.out.print(res[i]);
            }
            System.out.println();
            return;
        }
        res[size]=arr[index];
        Subset(arr,index+1,res,size+1);
        Subset(arr,index+1,res,size);
    }
	public static void main(String[] args) {
		int arr[]={1,2,3};
		int res[]=new int[arr.length];
		Subset(arr,0,res,0);
	}
}