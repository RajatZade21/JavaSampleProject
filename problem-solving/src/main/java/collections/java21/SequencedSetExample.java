package collections.java21;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.SequencedSet;

public class SequencedSetExample {

    public static void main(String[] args){
        SequencedSet<Integer> numbers = new LinkedHashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers.getFirst()); // 10
        System.out.println(numbers.getLast());  // 30

        System.out.println(numbers.reversed());
        // [30, 20, 10]

        Collections.unmodifiableSequencedSet(numbers);
    }
}
