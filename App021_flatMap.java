
// flatMap(): this method help us to convert nested collection into the singe collection 

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App021_flatMap {
    public static void main(String[] args) {

        /*

        List<List<Integer>> list = List.of( List.of(1,2,3,4), List.of(5,6,7), List.of(8,9,10) );
        Stream<List<Integer>> s1 =  list.stream();
        
        Function<List<Integer>,Stream<Integer>> mapper = new Function<List<Integer>,Stream<Integer>>() {
            public Stream<Integer> apply(List<Integer> list){
                return   list.stream();
            }
        };

        Stream<Integer> s2 = s1.flatMap(mapper);

        s2.collect(Collectors.toList()).forEach((no)->IO.println(no));

        */

      List.of( List.of(1,2,3,4), List.of(5,6,7), List.of(8,9,10) ).stream().flatMap((list)->list.stream()).forEach((no->IO.println(no)));

    }
}
/*

1
2
3
4
5
6
7
8
9
10

*/
