package collections.java21;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.SequencedMap;

public class SequencedMapExample {
    public static void main(String[] args){
        SequencedMap<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Java");
        map.put(2, "Spring");
        map.put(3, "Angular");

        System.out.println(map.firstEntry());
        System.out.println(map.lastEntry());

        System.out.println(map.reversed());

        map.putFirst(1,".Net");
        map.putLast(3,"GoLang");

        map.pollFirstEntry(); //Retrieve and remove first entry
        map.pollLastEntry();  //Retrieve and remove last entry


        Collections.unmodifiableSequencedMap(map);

        SequencedMap<Integer, Boolean> map2 = new LinkedHashMap<>();

        Collections.newSequencedSetFromMap(map2);
    }
}
