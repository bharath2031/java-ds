import java.util.Scanner;

public class BusTicketBooking {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]= new int[n];
        while(true){
            System.out.print("Book:");
            int i=sc.nextInt();
            if(arr[i]!=1){
                arr[i]=1;
                System.out.println("Seat "+i+" booked");
            }else{
                System.out.println("Seat "+i+" already booked");
                break;
            }
        }
        System.out.print("Final seats: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
	}
}
