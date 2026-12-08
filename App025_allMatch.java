
/*
we want to check the collection contains all even numbers.
If collection contain all eleven numbers then show the message collection with even values otherwise show the message collection contain some odd numbers 

*/

import java.util.List;

public class App025_allMatch{
    public static void main(String[] args) {
        
        boolean result = List.of(2,4,8,16,32,64).stream().allMatch((no)->no%2==0);
        if(result){
            IO.print("Collection contains all even numbers");
        }else{
            IO.print("Collection contains some odd numbers");
        }
    }
}
/*

PS D:\Workspace\workspace-java\gth-march26-java-jdk1.8> java App025_allMatch.java
Collection contains all even numbers

*/