// WAP to input number and check number is even or odd using Predicate

import java.util.Scanner;
import java.util.function.Predicate;

public class App011_Predicate{
    public static void main(String[] args) {
         Predicate<Integer> p = (no)->no%2==0;
         IO.print("Enter a number : ");
         if(p.test((new Scanner(System.in)).nextInt()))
            IO.println("No is even");
        else
            IO.println("No is odd");
        
    }
   
}
/*
Enter a number : 18
No is even

Enter a number : 19
No is odd
*/
