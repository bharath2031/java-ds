import java.util.*;
class Stack{
    int maxsize;
    int[] arr;
    int top;
    Stack(int size){
        maxsize=size;
        arr=new int[size];
        top=-1;
    }
    void push(int data){
        if(top==maxsize){
            System.out.println("Stack full");
        }
        arr[++top]=data;
    }
    void 
}
public class Balancingstack {
    
}
