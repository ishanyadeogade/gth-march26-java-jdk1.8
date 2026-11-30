interface A{
    void show();
}
public class App002{
    public static void main(String[] args) {
        A a = ()->IO.println("show method");
        a.show();
    }
}