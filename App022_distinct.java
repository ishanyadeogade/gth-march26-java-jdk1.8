
// WAP to create collection store 10 values in it and remove the duplicated from collection using distinct() method 

import java.util.List;

public class App022_distinct{
    public static void main(String[] args) {
        
        List.of(1,2,3,2,4,5,5,6,7,6).stream().distinct().forEach((no)->IO.println(no));
    }
}

/*

1
2
3
4
5
6
7

*/