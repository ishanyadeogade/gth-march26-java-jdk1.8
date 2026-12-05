
/*

WAP to create list collection store unsorted data in it and sort using a Stream API

*/

import java.util.List;
import java.util.stream.Stream;

public class App020 {
    public static void main(String[] args) {
        /*
        List<Integer> list =List.of(1,6,3,4,2,5);
        Stream<Integer> stream1 = list.stream();
        Stream<Integer> stream2 =  stream1.sorted();
        stream2.forEach((no)->IO.println(no));
         */

        List.of(1,6,3,4,2,5).stream().sorted().forEach((no)->IO.println(no));

    }
}

/*

1
2
3
4
5
6

*/
