import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionDemo1 {
    public static void main(String[] args) {

        List<Integer> l1 = List.of(); // created immutable list object
        List<Integer> l2 = List.of(1, 3, 5, 7, 9); // created immutable list object with some elements

        Set<Integer> s1 = Set.of(10, 101);

        Map<Integer, String> map = Map.of(1, "Prudhvi", 2, "PRaveen", 3, "Ramesh");

        System.out.println(l1.size());
        System.out.println(l2.size());
        System.out.println(s1.size());
        System.out.println(map.size());
        map.remove(1);

        /*
         * ArrayList<Integer> al = new ArrayList<>();
         * al.add(10);
         * al.add(20);
         * al.add(30);
         * 
         * System.out.println("Size of Collection :" + al.size());
         * System.out.println(al);
         * 
         * al.remove(1);
         * System.out.println("Size of Collection :" + al.size());
         * System.out.println(al);
         * 
         */
    }
}
