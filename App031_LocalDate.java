import java.time.LocalDate;

public class App031_LocalDate {
    public static void main(String[] args) {

        LocalDate localDate = LocalDate.now();
        IO.println("Today's Date : " + localDate);
        IO.println(localDate.getYear());
        IO.println(localDate.getMonth());
        IO.println(localDate.getDayOfMonth());
        IO.println(localDate.getDayOfWeek());

        // customize date
        LocalDate localDate2 = LocalDate.of(2026, 12, 01);
        IO.println("Customized Date : " + localDate2);

    }
}

/*
 * 
 * Today's Date : 2026-12-09
 * 2026
 * DECEMBER
 * 9
 * WEDNESDAY
 * Customized Date : 2026-12-01
 * 
 */
