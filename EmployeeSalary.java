import java.util.Scanner;
class EmployeeSalary{
    private int empId;
    private String empName;
    private double basicSalary;
    private double bonus;
    void acceptDetails(int id, String name, double salary, double b) {
        empId=id;
        empName=name;
        basicSalary=salary;
        bonus=b;
    }
    double calculateSalary(){
        return basicSalary+bonus;
    }
    void displayDetails(){
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Basic Salary: " + (int)basicSalary);
        System.out.println("Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)calculateSalary());
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        EmployeeSalary e1=new EmployeeSalary();
        int id=sc.nextInt();
        sc.nextLine();
        String name=sc.nextLine();
        double salary=sc.nextDouble();
        double bonus=sc.nextDouble();
        e1.acceptDetails(id,name,salary,bonus);
        e1.displayDetails();
    }
}