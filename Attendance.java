import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] attendance = new int[1000];
        for (int i = 0; i < n; i++) {
            attendance[i]=sc.nextInt();
        }
        int newRoll = sc.nextInt();
        int removeRoll = sc.nextInt();
        int searchRoll = sc.nextInt();
        attendance[n] = newRoll;
        n++;

        System.out.println("Student Added: " + newRoll);
        boolean removed = false;

        for (int i = 0; i < n; i++) {
            if (attendance[i] == removeRoll) {

                for (int j = i; j < n - 1; j++) {
                    attendance[j] = attendance[j + 1];
                }

                n--;
                removed = true;
                break;
            }
        }

        if (removed) {
            System.out.println("Student Removed: " + removeRoll);
        }
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (attendance[i] == searchRoll) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Student " + searchRoll + " is Present");
        } else {
            System.out.println("Student " + searchRoll + " is Absent");
        }

        // Display attendance
        System.out.print("Final Attendance: [");

        for (int i = 0; i < n; i++) {
            System.out.print(attendance[i]);

            if (i < n - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
