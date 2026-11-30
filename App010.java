
// WAP to create List collection and store 5 employee object in it and fetch data by using forEach() method 

import java.util.List;

class Employee{
    private int id;
    private String name;
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }


}

public class App010 {
    public static void main(String[] args) {
        
            Employee emp1=new Employee(1,"Ajay");
            Employee emp2=new Employee(2,"Akshay");
            Employee emp3=new Employee(3,"Lara");
            Employee emp4=new Employee(4,"Sonakshi");
            Employee emp5=new Employee(4,"Vidya");

            List<Employee> empList = List.of(emp1,emp2,emp3,emp4,emp5);
            empList.forEach( (emp)->IO.println(emp.getName()) );

    }
}
/*
Ajay
Akshay
Lara
Sonakshi
Vidya
*/
