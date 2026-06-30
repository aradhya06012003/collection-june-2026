package mapexample;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args)
    {
        Map<Integer, String> map1 = new TreeMap<>();

        map1.put(105, "Grapes");
        map1.put(108, "Mango");
        map1.put(103, "Apple");
        map1.put(109, "Watermelon");
        //map1.put(null, "Orange"); //null key will throw an exception
        map1.put(101, "Orange");
        map1.put(102, "Banana");
        map1.put(100, "Chickoo");
        map1.put(104, null);
        map1.put(107, "Papaya");
        map1.put(110, "Pineapple");

        System.out.println("map1 is : "+map1);

        map1.remove(107);
        System.out.println("map1 after removing 107 key"+map1);

        System.out.println("Traverse using foreach - entryset");
        for(Map.Entry m1 : map1.entrySet())
        {
            System.out.println(m1.getKey()+"-"+m1.getValue());
        }
    }
}
