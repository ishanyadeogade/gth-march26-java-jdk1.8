import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class App030 {
    public static void main(String[] args) {

        try {
            Optional
                    .of(getList()
                            .get()
                            .stream()
                            .filter((Integer val) -> val % 2 == 0))
                    .orElseThrow(() -> new RuntimeException("No data found"))
                    .forEach((data) -> System.out.println(data));
        } catch (Exception ex) {
            System.out.println("Error is " + ex);
        }

    }

    public static Optional<List<Integer>> getList() {
        List<Integer> list = List.of(10, 15, 20, 25, 30);
        Optional<List<Integer>> optional = Optional.ofNullable(list);
        return optional;
    }
}

/*
 * 
 * 10
 * 20
 * 30
 * 
 */
