
//compose method of Function interface

import java.util.function.Function;

public class App014 {
    public static void main(String[] args) {

        Function<Integer, Integer> mul = (no) -> no * 2;
        Function<Integer, Integer> square = (no) -> no * no;
        Function<Integer, Integer> mulSquare = mul.compose(square);
        IO.print(mulSquare.apply(5));
    }
}
/*
 * 50
 */
