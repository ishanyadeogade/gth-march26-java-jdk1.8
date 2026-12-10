import java.time.LocalTime;

public class App032_LocalTime {
    public static void main(String[] args) {
        LocalTime localTime = LocalTime.now();
        IO.println(localTime);

        LocalTime localTime2 = LocalTime.of(10, 30, 40);
        IO.println(localTime2);
        IO.println(localTime2.getHour());
        IO.println(localTime2.getMinute());
    }
}
/*
 * 16:29:57.193819
 * 10:30:40
 * 10
 * 30
 */