
//implementing Runnable interface using innner class.

interface A{
    void show();
}
public class App003{
    public static void main(String[] args) {
       Runnable r = new Runnable(){
		 public void run(){
			 try{
				 for(int i=0;i<5;i++){
					 IO.println(i);
					 Thread.sleep(100);
				 }
			 }catch(Exception e){
				 IO.println(e);
			 }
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