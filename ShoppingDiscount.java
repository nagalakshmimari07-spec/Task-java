import java.util.Scanner;
class ShoppingDiscount{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int amount=sc.nextInt();
        boolean premium=sc.nextBoolean();
        int discount;
        int premiumDiscount=0;
        double finalAmount;
        if(amount<1000){
            discount=0;
        }
        else if(amount<5000){
            discount=10;
        }
        else if(amount<10000){
            discount=20;
        }
        else{
            discount=30;
        }

        finalAmount=amount-(amount*discount/100.0);
        if(premium){
            premiumDiscount=5;
            finalAmount=finalAmount-(finalAmount*5/100);
        }

        System.out.println("Purchase Amount:"+amount);
        System.out.println("Discount: "+discount+"%");
        System.out.println("Premium Discount: " +premiumDiscount+"%");
        System.out.println("Final Amount: "+finalAmount);
    }
}