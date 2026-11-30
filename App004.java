
//implementing Runnable interface using lambda expression.

interface A{
    void show();
}
public class App004{
    public static void main(String[] args) {
       Runnable r = ()-> {
			 try{
				 for(int i=0;i<5;i++){
					 IO.println(i);
					 Thread.sleep(100);
				 }
			 }catch(Exception e){
				 IO.println(e);
			 }
		 };
	   
	   Thread t = new Thread(r);
	   t.start();
    }
}

/*
0
1
2
3
4
*/