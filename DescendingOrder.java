import java.util.*;
public class Main{
    public static void main(String[] args) {
        List<Employee> li=Arrays.asList(new Employee("Suchi",200000),
                                        new Employee("Anushka", 100000),
                                        new Employee("Shambhavi", 22000));
        li.stream().sorted(Comparator.comparingLong(Employee::getSalary).reversed())
            .forEach(x -> System.out.println(x));
        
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
    public String toString(){
        return name+ ":"+salary;
    }
}
