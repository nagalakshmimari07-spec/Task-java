import java.util.Scanner;
abstract class Metro{
    abstract double calculateFare(int age,int distance,int peak);
}

class Passenger extends Metro{
    double calculateFare(int age,int distance,int peak){
        double fare=distance*10;
        if(age<12){
            fare=fare-(fare*0.50);
        }
        else if(age>=60){
            fare=fare-(fare*0.30);
        }
        if (peak==1){
            fare=fare+(fare*0.10);
        }
        return fare;
    }
}
public class FareCalculator{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Metro m=new Passenger();
        System.out.print("Enter number of passengers:");
        int n=sc.nextInt();
        double totalFare=0;
        int discountCount=0;
        for (int i=1;i<=n;i++){
            System.out.println("Passenger"+i);
            System.out.print("Enter age:");
            int age=sc.nextInt();
            System.out.print("Enter distance:");
            int distance=sc.nextInt();
            System.out.print("Enter peak hour (1 or 0):");
            int peak=sc.nextInt();
            double fare=m.calculateFare(age,distance,peak);
            System.out.println("Passenger Fare:"+fare);
            totalFare+=fare;
            if(age<12 || age>=60){
                discountCount++;
            }
        }
        System.out.printf("Total Fare: %.2f%n",totalFare);
        System.out.println("Discount Passengers: "+discountCount);
        sc.close();
    }
}