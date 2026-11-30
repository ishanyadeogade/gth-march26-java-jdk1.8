
interface A{
    void show();
}
public class App001{
    public static void main(String[] args) {
        A a = new A(){
            public void show(){
                IO.println("Show Method");
            }
        };
        a.show();
    }
}