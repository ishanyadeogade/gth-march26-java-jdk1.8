
// last example
import java.time.Duration;
import java.time.LocalTime;

public class App036_Duration {
    public static void main(String[] args) {
        LocalTime currentTime = LocalTime.now();
        LocalTime allocatedTime = LocalTime.of(12, 00, 00);
        Duration duration = Duration.between(currentTime, allocatedTime);
        IO.println(duration.getSeconds());
        IO.println(duration.toHours());
        IO.println(duration.toMinutes());
    }
}

/*
 * 1481
 * 0
 * 24
 */
