import java.util.List;

public class App009 {
    public static void main(String[] args) {
        List<Integer> list = List.of(10,20,30,40,50);
        list.forEach( (no)->IO.println(no) );
    }
}
