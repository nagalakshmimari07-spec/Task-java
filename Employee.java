import java.util.Scanner;
class Employee{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int s1=sc.nextInt();
        int s2=sc.nextInt();
        int s3=sc.nextInt();
        int total=s1+s2+s3;
        double average=total/3.0;
        String grade;

        if(s1<35||s2<35||s3<35){
            grade="Fail";
        }
        else if(average>=90){
            grade="A";
        }
        else if(average>=80){
            grade="B";
        }
        else if(average>=70){
            grade="C";
        }
        else if(average>=60){
            grade="D";
        }
        else{
            grade="Fail";
        }

        System.out.println("Total: "+total);
        System.out.printf("Average: %.2f%n",average);
        System.out.println("Grade: "+grade);
    }
}