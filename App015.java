// andThen method of Function interface 
// caller lambda get executed first 

import java.util.function.Function;

public class App015 {
    public static void main(String[] args) {
        Function<Integer, Integer> f = ((Function<Integer, Integer>) ((no) -> no * 2))
                .andThen((Function<Integer, Integer>) ((no) -> no * no));

        IO.println(f.apply(5));


        //identify() method  return the passed result as it is

        Function<Integer,Integer> f2 = Function.identity();
        IO.println(f2.apply(10));
    }
}

/*

100
10

 */