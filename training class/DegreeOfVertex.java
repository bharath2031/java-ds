import java.util.*;
public class DegreeOfVertex {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int ver = s.nextInt();
        int edg = s.nextInt();
        List<List<Integer>> lst = new ArrayList<>();
        for(int i=0; i<ver; i++){
            lst.add(new ArrayList<>());
        }
        for(int i=0; i<edg; i++){
            int src = s.nextInt();
            int des = s.nextInt();
            lst.get(src).add(des);
            lst.get(des).add(src);
        }
        for(int i=0; i<ver; i++){
            System.out.println(i+":"+lst.get(i).size());
        }
    }
}
