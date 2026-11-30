
//implementing Thread class using lambda expression.

interface A{
    void show();
}
public class App005{
    public static void main(String[] args) {
       Thread t = new Thread( ()-> {
			 try{
				 for(int i=0;i<5;i++){
					 IO.println(i);
					 Thread.sleep(100);
				 }
			 }catch(Exception e){
				 IO.println(e);
			 }
		 }
	   );
	   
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