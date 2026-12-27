import java.util.Scanner;
class Student{
    private int rollNumber;
    private String studentName;
    private int marks;
    void setDetails(int roll,String name){
        rollNumber=roll;
        studentName=name;
    }
    void setMarks(int m){
        if(m>=0&&m<=100){
            marks=m;
        }
    }
    int getMarks(){
        return marks;
    }
    String calculateGrade(){
        int m=getMarks();
        if(m>=90){
            return "A";
        }
        else if (m>=75){
            return "B";
        } 
        else if(m>=60){
            return "C";
        }
        else{
            return "Fail";
        }
    }

    void displayDetails(){
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + getMarks());
        System.out.println("Grade: " + calculateGrade());
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Student s1=new Student();
        int roll=sc.nextInt();
        sc.nextLine();
        String name=sc.nextLine();
        int marks=sc.nextInt();
        s1.setDetails(roll,name);
        s1.setMarks(marks);
        s1.displayDetails();
    }
}