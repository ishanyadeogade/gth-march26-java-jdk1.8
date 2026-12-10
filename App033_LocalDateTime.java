import java.time.LocalDateTime;

public class App033_LocalDateTime {
    public static void main(String[] args) {
        LocalDateTime localDateTime = LocalDateTime.now();
        IO.println(localDateTime);

        LocalDateTime localDateTime1 = LocalDateTime.of(2026, 10, 23, 04, 00, 00);
        IO.println(localDateTime1);

    }
}

/*
 * 2026-12-10T11:18:10.982553500
 * 2026-10-23T04:00
 */
