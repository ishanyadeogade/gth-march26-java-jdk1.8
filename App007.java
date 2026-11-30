
//implementing Consumer interface using class

import java.util.function.Consumer;

class Test implements Consumer<Integer>{
	public void accept(Integer no){
		IO.println("Square is "+no*no);
	}
}


public class App007{
    public static void main(String[] args) {
		Consumer<Integer> c  = new Test();
		c.accept(5);
    }
}

/*
Square is 25
*/