import java.time.LocalDate;
import java.time.Period;

public class App035_Period {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate joindingDate = LocalDate.of(2027, 01, 01);
        Period p = Period.between(today, joindingDate);
        IO.println(p.getYears());
        IO.println(p.getMonths());
        IO.println(p.getDays());
    }
}

/*
 * 
 * 0
 * 0
 * 22
 * 
 */
