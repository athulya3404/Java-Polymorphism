class Employee{
    public void calculateSalary(){
        System.out.println("Calculating Salary..");
    }
}
class Manager extends Employee{
    public void calculateSalary(){
        System.out.println("Manager salary: 50000");
    }
}
class Developer extends Employee{
    public void calculateSalary(){
        System.out.println("Developer Salary: 30000");
    }
}
class Intern extends Employee{
    public void calculateSalary(){
        System.out.println("Intern salary: 15000");
    }
}
public class SalaryDisplay{
    public static void main(String args[]){
        Employee e;
        e = new Manager();
        e.calculateSalary();

        e = new Developer();
        e.calculateSalary();

        e = new Intern();
        e.calculateSalary();

    }
}