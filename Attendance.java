import java.util.Scanner;
import java.util.ArrayList;
class Attendance{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer>attendance=new ArrayList<>();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            attendance.add(sc.nextInt());
        }
        int newRoll=sc.nextInt();
        int removeRoll=sc.nextInt();
        int searchRoll=sc.nextInt();
        attendance.add(newRoll);
        System.out.println("Student Added: " + newRoll);
        if(attendance.remove(Integer.valueOf(removeRoll))){
            System.out.println("Student Removed: " + removeRoll);
        }
        if(attendance.contains(searchRoll)){
            System.out.println("Student " + searchRoll + " is Present");
        } 
        else{
            System.out.println("Student " + searchRoll + " is Absent");
        }
        System.out.println("Final Attendance: " + attendance);
    }
}