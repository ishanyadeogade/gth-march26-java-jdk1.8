
//WAP to create collection and store 5 employee object in it and fetch or show employee data whose salary is greater than 10000 

import java.util.List;
import java.util.function.Predicate;

class Employee {
    private int id;
    private String name;
    private int sal;

    public Employee(int id, String name, int sal) {
        this.id = id;
        this.name = name;
        this.sal = sal;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", sal=" + sal + "]";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSal() {
        return sal;
    }

}

public class App012 {
    public static void main(String[] args) {

        // initializing employee data

        List<Employee> empList = List.of(
                new Employee(1, "Ajay", 40000),
                new Employee(2, "Sharukh", 60000),
                new Employee(3, "Akshay", 9000),
                new Employee(4, "Ronit", 35000),
                new Employee(5, "Johny ", 5000));

        // employee having greater than 10000 salary

        Predicate<Employee> p = (emp) -> emp.getSal() > 10000;

        empList.forEach(
                (emp) -> {
                    if (p.test(emp))
                        IO.println(emp);
                });

    }
}
