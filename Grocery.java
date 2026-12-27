import java.util.Scanner;
import java.util.ArrayList;
class Grocery{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer>prices=new ArrayList<>();
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            int price=sc.nextInt();
            prices.add(price);
        }
        int total=0;
        int highest=prices.get(0);
        int lowest=prices.get(0);
        for (int i=0;i<prices.size();i++){
            int value=prices.get(i);
            total=total+value;
            if (value>highest){
                highest=value;
            }
            if (value<lowest){
                lowest=value;
            }
        }
        System.out.println("Product Prices: " + prices);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + highest);
        System.out.println("Lowest Price: " + lowest);
    }
}