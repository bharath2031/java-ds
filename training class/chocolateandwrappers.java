public class chocolateandwrappers {
    public static void main(String[] args) {
        int money=15;
        int price=1;
        int wrap=3;
        int chocolate=money/price;
        int wrappers=chocolate;
        while(wrappers>=wrap){
            int extra=wrappers/wrap;
            chocolate+=extra;
            wrappers=extra+(wrapper%wrap);
        }
        System.out.println(chocolate);
    }
}
