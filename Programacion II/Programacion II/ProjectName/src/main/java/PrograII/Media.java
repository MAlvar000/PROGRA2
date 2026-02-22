import java.util.ArrayList;

public class Media{
    public static void main(String[] args) {
        
    ArrayList<Integer> al = new ArrayList<>();
    al.add(6);
    al.add(7);
    al.add(8);
    al.add(4);

   double media=  al.stream().reduce(0, (x,y) -> {
        return x + y;
    }) / al.size();
    System.out.println(media);
    }
}
    