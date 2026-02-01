import java.util.*;

public class CollectionDemo {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Spring");

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Darshan");

        Set<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);

        System.out.println(list);
        System.out.println(map);
        System.out.println(set);
    }
}
