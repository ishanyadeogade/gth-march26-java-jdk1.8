
//  WAP to pass number as parameter to Function interface and get its cube 

import java.util.Scanner;
import java.util.function.Function;

public class App013_Function{
    public static void main(String[] args) {
        
        Function<Integer,Integer> f = (no)->no*no*no;

        IO.print("Enter a number : ");
        IO.println("Cube of number is : "+f.apply(new Scanner(System.in).nextInt()));
    }
}
/*
Enter a number : 3
Cube of number is : 27
*/