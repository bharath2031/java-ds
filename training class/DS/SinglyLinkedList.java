import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class SLL{
    Node head;
    Node temp;
    public void display(){
        temp=head;
        while(temp.next!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public void create(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
        }
        else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newnode;
        }
    }
    public void insertmid(int data,int pos){
        Node newnode=new Node(data);
        temp=head;
        for(int i=1;i<pos;i++){
            temp=temp.next;
        }
        newnode.next=temp.next;
        temp.next=newnode;
    }
    public void insertfront(int data){
        Node newnode=new Node(data);
        newnode.next=head;
        head=newnode;
    }
    public void deletefront(){
        head=head.next;
    }
    public void deletemid(int pos){
        temp=head;
        for(int i=0;i<pos;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    public void deleteatend(){
        temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
    }
}public class SinglyLinkedList{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        SLL obj=new SLL();
        while(true){
            System.out.println("\nEnter ur choice: ");
            int ch=sc.nextInt();
            if(ch==1){
                System.out.println("Enter the data:");
                int data=sc.nextInt();
                obj.create(data);
            }
            else if(ch==2){
                System.out.println("Enter the data:");
                int data=sc.nextInt();
                System.out.println("Enter the position:");
                int pos=sc.nextInt();
                obj.insertmid(data,pos);
            }
            else if(ch==3){
                System.out.println("Enter the data:");
                int data=sc.nextInt();
            }
            else if(ch==4){
                obj.deletefront();
            }
            else if(ch==5){
                System.out.println("Enter the position:");
                int pos=sc.nextInt();
                obj.deletemid();
            }
            else if(ch==6){
                obj.deleteatend();
            }
            else if(ch==7){
                obj.display();
            }
            else break;
        }
    }
}