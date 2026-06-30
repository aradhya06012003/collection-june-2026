package setexample;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {
    public static void main(String[] args){

        Set<String> set1 = new HashSet<>();
        set1.add("Guava");
        set1.add("Eraser");
        set1.add("Aradhya");
        set1.add("Kishor");
        set1.add("Shubhada");
        set1.add("Pencil");
        set1.add("Manish");
        set1.add(null);

        System.out.println("set1 is : "+set1);

        set1.remove(null);
        set1.remove("Aradhya");
        System.out.println("set1 after removing 2 elements : "+set1);

        System.out.println("traverse set1 using foreach");
        for(String s1 : set1){
            System.out.println(s1);
        }
    }
}
