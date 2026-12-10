import java.time.LocalDate;

public class App034 {
    public static void main(String[] args) {
        LocalDate l1 = LocalDate.now();

        // plusDays
        LocalDate l2 = l1.plusDays(2);
        IO.println(l2);

        // isBefore | isAfter | isEquals
        LocalDate l3 = LocalDate.of(2026, 12, 07);
        LocalDate l4 = LocalDate.now();
        IO.println(l3.isBefore(l4));

    }
}

/*
 * 
 * 2026-12-12
 * true
 * 
 */
