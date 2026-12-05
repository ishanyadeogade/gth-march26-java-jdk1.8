/*

WAP to create list of collection and find the even values from list collection using a Stream API
Note: for solve this example we have to use filter() method 


*/

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class App018 {
    public static void main(String[] args) {

        /* 
        List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8);

        Stream<Integer> stream1 = list.stream();

        Stream<Integer> stream2 = stream1.filter((no) -> no % 2 == 0);

        // now stream2 contains only even elements

        stream2.forEach((no) -> IO.println(no));

        */

        List.of(1,2,3,4,5,6,7,8).stream().filter((no)->no%2==0).forEach((no)->IO.println(no));

    }
}

/*

2
4
6
8

*/
