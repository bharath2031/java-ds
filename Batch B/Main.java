package Batch B;

import java.util.*;
public class Main
{
	
	public int NumberofToys(int arr[],int k,int n){
		int count=0;
		while(k>0){
		    
            int min=Integer.MAX_VALUE
		    for(int i=0;i<n;i++){
                if(arr[i]<min && arr[i]>0){
                    min=arr[i];
                    arr[i]=0;
                }
            }
            k-=min;
		    count++;
		}
		return count;
	}
	public void main(String[] args) {
		int arr[]={1,12,5,111,200,1000,10,9,12,15};
        int n=arr.length;
		int k=50;
		Arrays.sort(arr);
		System.out.println(CountToys(arr,k,n));
	}
}

