
/*

Example: we want to implement example using map() and filter() method at time

WAP to create collection and store 5 10 values in it and multiply every by 2 and find the values greater than 60

*/

import java.util.List;
import java.util.stream.Collectors;

public class App019 {
    
    public static void main(String[] args) {


        /*
       List<Integer> list = List.of(10,20,30,40,50,60,70,80,90,100).stream().map((no)->no*2).filter((no)->no>60).collect(Collectors.toList());
       list.forEach((no)->IO.println(no));
        */

       //List.of(10,20,30,40,50,60,70,80,90,100).stream().map((no)->no*2).filter((no)->no>60).collect(Collectors.toList()).forEach((no)->IO.println(no));

       List.of(10,20,30,40,50,60,70,80,90,100).stream().map((no)->no*2).filter((no)->no>60).forEach((no)->IO.println(no));

    }
}
/*
80
100
120
140
160
180
200
*/
