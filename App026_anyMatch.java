
/*

we want to find the collection which contain any even number 

*/

import java.util.List;

public class App026_anyMatch{
    public static void main(String[] args) {
        String message = List.of(2,4,8,16,17,18,19,32,64).stream().anyMatch((no)->no%2==1)?"Collection contain odd numbers":"Collection does not contains any odd number";
        IO.print(message);
    }
}

/*

Collection contain odd numbers

*/