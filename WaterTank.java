import java.util.Scanner;
abstract class WaterSystem{
    abstract int calculateRefill(int water,int refill);
}
class Tank extends WaterSystem{
    int calculateRefill(int water,int refill){
        int available=100-water;
        return Math.min(refill,available);
    }
}
public class WaterTank{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        WaterSystem w=new Tank();
        System.out.print("Enter initial water quantity:");
        int water=sc.nextInt();
        System.out.print("Enter number of days:");
        int days=sc.nextInt();
        System.out.print("Enter daily consumption:");
        int consumption=sc.nextInt();
        System.out.print("Enter minimum water threshold:");
        int threshold=sc.nextInt();
        System.out.print("Enter refill quantity:");
        int refill=sc.nextInt();
        int count=0;
        for(int i=1;i<=days;i++){
            water=water-consumption;
            if(water<=threshold){
                int amount=w.calculateRefill(water,refill);
                water=water+amount;
                count++;
            }
        }
        System.out.println("Final Water Quantity:"+water);
        System.out.println("Total Refills:"+count);
        sc.close();
    }
}