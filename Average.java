import java.util.*;
public class Main{
    public static void main(String[] args) {
        List<Employee> li=Arrays.asList(new Employee("Suchi",200000),
                                        new Employee("Anushka", 100000),
                                        new Employee("Sambhavi", 123000));
        double highestSalary=li.stream().mapToLong(Employee::getSalary).average().orElse(0);
        System.out.println("the average salary is: "+highestSalary);
        
    }
}
class Employee{
    private String name;
    private long salary;
    Employee(String name, long salary){
        this.name=name;
        this.salary=salary;
    }
    public long getSalary(){
        return salary;
    }
}
