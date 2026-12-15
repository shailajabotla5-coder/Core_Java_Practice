package Collections;

import java.util.ArrayList;
import java.util.List;

public class EvenOddCount {

    public static void main(String[] args) {

        List<Integer> eoc = new ArrayList<>();

        eoc.add(10);
        eoc.add(20);
        eoc.add(30);
        eoc.add(40);
        eoc.add(50);
        eoc.add(3);

        int evencount = 0;
        int oddcount = 0;

        for (Integer num : eoc) {

            if (num % 2 == 0) {
                evencount++;
            } else {
                oddcount++;
            }
        }

        System.out.println("ArrayList Elements: " + eoc);
        System.out.println("Even numbers count: " + evencount);
        System.out.println("Odd numbers count: " + oddcount);
    }
}