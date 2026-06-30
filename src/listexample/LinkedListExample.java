package listexample;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {
    public static void main(String[] args)
    {
        //wrapper class
//        int a = 10; int b = 10; int c = 0;
//        int d = null;
//        Integer m = null;

        //declaring list
//      List<?> list1 = new LinkedList<>();
        List<Integer> list1 = new LinkedList<>();

        //adding data
        list1.add(25);
        list1.add(33);
        list1.add(47);
        list1.add(12);
        list1.add(27);
        list1.add(30);
//        list1.add(null);
        list1.add(70);
        list1.add(31);

        System.out.println("List1 is : "+list1);

        //removing data
        list1.remove(5);
        System.out.println("List1 after removing 5th index : "+list1);

        //search/get
        System.out.println("List1 3rd index element is : "+list1.get(3));
        System.out.println("List1 5th index element is : "+list1.get(5));

        //size
        System.out.println("List1 size is : "+list1.size());

        //sort
        Collections.sort(list1); //sorting in ascending order
        System.out.println("List1 after sorting in ascending order : "+list1);
        Collections.sort(list1, Collections.reverseOrder()); //sorting in descending order
        System.out.println("List1 after sorting in ascending order : "+list1);

        //traversing using foreach
        System.out.println("Traversing using foreach");
        for(int l1 : list1)
        {
            System.out.println(l1);
        }
    }
}
