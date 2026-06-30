package listexample;

import java.util.ArrayList;
import java.util.Stack;

public class StackExample {
    public static void main(String[] args)
    {
        Stack<String> stck1 = new Stack<>();

        stck1.push("Guava");
        stck1.push("Eraser");
        stck1.push("Aradhya");
        stck1.push("Kishor");
        stck1.push("Shubhada");
        stck1.push("Pencil");
        stck1.push("Manish");
        stck1.push(null);

        System.out.println("stck1 is : "+stck1);

        stck1.pop();
        System.out.println("stck1 after 1st pop : "+stck1);

        for(String stk : stck1)
        {
            System.out.println(stk);
        }
    }
}
