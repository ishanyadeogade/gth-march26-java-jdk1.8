
//implementing Consumer interface using anonymous inner class

import java.util.function.Consumer;

public class App008 {
    
    public static void main(String ...args){


        //using anonymous inner class

        

      /*   Consumer<Integer> c = new Consumer<Integer>(){
            public void accept(Integer no){
                IO.println("Square is "+(no*no));
            }
        };

        c.accept(5); */

        //using lambda expression

        Consumer<Integer> c = (no)-> IO.println("Square is "+(no*no));
        c.accept(6);

    }
}
/*
Square is 36
*/
