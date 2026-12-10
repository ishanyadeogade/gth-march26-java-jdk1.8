
// count method of Stream API

import java.util.List;

public class App023_count {
    public static void main(String[] args) {
        IO.print(List.of(5, 6, 7, 8, 9, 15, 16, 17, 18, 19).stream().count());
    }
}
/*
 * 10
 */
