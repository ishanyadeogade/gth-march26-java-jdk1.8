
// Example using findFirst() method of  Stream API

//47 page number.

import java.util.List;
import java.util.Optional;

public class App024_findFirst {
    public static void main(String[] args) {
        Optional<Integer> optional = List.of(10, 20, 30, 40, 50, 60).stream().findFirst();
        if (optional.isPresent()) {
            IO.print(optional.get());
        } else {
            IO.print("Collection has no data");
        }
    }
}
/*
 * 10
 */