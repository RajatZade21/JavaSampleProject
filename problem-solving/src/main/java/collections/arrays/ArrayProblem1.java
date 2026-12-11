package collections.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class ArrayProblem1 {

    public static void main(String[] args){
        List<Integer> list1 = Arrays.asList(1,9,6,5,4,5,7,8,2,6,3,4);

        /*
        *   remove duplicate while preserve the order
        * */
        List<Integer> list2 = new ArrayList<>(new LinkedHashSet<>(list1));

        System.out.println(list2);
    }
}
