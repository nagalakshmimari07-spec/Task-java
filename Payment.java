import java.util.Scanner;
abstract class Payment{
    abstract void processPayment(double amount);
}
class UPIPayment extends Payment{
    @Override
    void processPayment(double amount){
        double charge=amount*1/100;
        double total=amount+charge;
        System.out.println("Payment Method: UPI");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + total);
    }
}
class CardPayment extends Payment{
    @Override
    void processPayment(double amount){
        double charge=amount*2/100;
        double total=amount+charge;
        System.out.println("Payment Method: CARD");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + total);
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String type=sc.next();
        double amount=sc.nextDouble();
        Payment p;
        if (type.equalsIgnoreCase("UPI")){
            p=new UPIPayment();
        } 
        else{
            p=new CardPayment();
        }
        p.processPayment(amount);
    }
}