
/*
Example using reduce() method
Scenario: we want to calculate sum of all list of integer

*/

import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;

public class App027_reduce {
    public static void main(String[] args) {
        /*
        List<Integer> list = List.of(1, 2, 3, 4, 5);
        Stream<Integer> s1 = list.stream();

        BinaryOperator<Integer> b = new BinaryOperator<Integer>() {
            public Integer apply(Integer first, Integer second) {
                return first + second;   // logic to find the sum of all elements in list
            }
        };

        Integer result = s1.reduce(0, b); // 0 is initial value means for  1st time first=0 and second=1  if initial value is 1 then sum will total_sum+1 i.e 1+15
        IO.print(result);
         */

         Integer result = List.of(1, 2, 3, 4, 5).stream().reduce(0, (first,second)->first+second);
         IO.print(result);


    }
}

/*
15
*/
