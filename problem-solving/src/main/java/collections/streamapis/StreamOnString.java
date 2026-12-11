package collections.streamapis;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StreamOnString {

    public static void main(String[] args){

        String str = "Hello World";

        Arrays.stream(str.split(" "))
                .map(x -> new StringBuilder(x).reverse())
                .collect(Collectors.joining(" "))
                .toString();
    }
}
