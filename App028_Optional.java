
// How to handle the Null check after JDK 8?

import java.util.Optional;

public class App028_Optional {
    public static void main(String ...args){
        String s = null;
        Optional<String> optional = Optional.ofNullable(s);
        String result = optional.orElse("String is null");
        IO.print(result);

    }
}
/*
String is null
*/
