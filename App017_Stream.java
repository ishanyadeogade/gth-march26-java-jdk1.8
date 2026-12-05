
/*
WAP to create List collection and store 5 integer values in it and multiply every element by 2 without modifying existing collection means using a stream 
*/

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

public class App017_Stream {
    public static void main(String[] args) {

        /*
         * 
         * List<Integer> list = List.of(5,10,15,20,25);
         * Stream<Integer> stream1 = list.stream();
         * Function<Integer,Integer> function= (no)->no*2;
         * Consumer<Integer> consumer = (no)->System.out.println(no);
         * Stream<Integer> stream2 = stream1.map(function);
         * stream2.forEach(consumer);
         * 
         */

        ((List.of(5, 10, 15, 20, 25).stream()).map(
                (no) -> no * 2)).forEach(
                        (no) -> System.out.println(no));

    }
}

/*
 * 
 * 10
 * 20
 * 30
 * 40
 * 50
 * 
 * 
 */