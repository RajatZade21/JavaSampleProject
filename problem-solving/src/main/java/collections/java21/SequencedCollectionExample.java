package collections.java21;

import java.util.ArrayList;
import java.util.Collections;
import java.util.SequencedCollection;

public class SequencedCollectionExample {

    public static void main(String[] args){
        SequencedCollection<String> names = new ArrayList<>();

        names.addFirst("Java");
        names.addLast("Python");
        names.addLast("Angular");

        System.out.println(names.getFirst()); // Java
        System.out.println(names.getLast());  // Angular

        System.out.println(names.reversed());
        // [Angular, Python, Java]

        names.removeFirst();

        Collections.unmodifiableSequencedCollection(names);
    }
}
