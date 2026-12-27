import java.util.Scanner;
abstract class EmployeeRole{
    protected int empId;
    protected String empName;
    protected double basicSalary;
    EmployeeRole(int id,String name,double salary){
        empId=id;
        empName=name;
        basicSalary=salary;
    }
    abstract double calculateSalary();
}
class Developer extends EmployeeRole{
    Developer(int id,String name,double salary){
        super(id,name,salary);
    }
    @Override
    double calculateSalary(){
        return basicSalary+(basicSalary*20/100);
    }
}
class Manager extends EmployeeRole{
    Manager(int id, String name, double salary){
        super(id, name, salary);
    }

    @Override
    double calculateSalary(){
        return basicSalary + (basicSalary*40/100);
    }
}

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String type=sc.next();
        int id=sc.nextInt();
        sc.nextLine();
        String name=sc.nextLine();
        double salary=sc.nextDouble();
        EmployeeRole e;
        if (type.equalsIgnoreCase("Developer")){
            e=new Developer(id,name,salary);
        } 
        else{
            e=new Manager(id,name,salary);
        }
        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + type);
        System.out.println("Total Salary: " + e.calculateSalary());
    }
}