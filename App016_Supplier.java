import java.util.Date;
import java.util.function.Supplier;

public class App016_Supplier {
    public static void main(String[] args) {
        Supplier<Date> s = ()->new Date();
        IO.println(s.get());
    }
}
/*

Mon Nov 30 12:17:07 IST 2026

*/
