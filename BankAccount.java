import java.util.Scanner;
class BankAccount{
    private String name;
    private String accountNumber;
    private double balance;
    BankAccount(String name,String accountNumber,double balance) {
        this.name=name;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
    public String getName() {
        return name;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        balance+=amount;
    }

    public void withdraw(double amount) {
        balance-=amount;
    }
}
class PaymentMethod{
    public boolean pay(BankAccount sender,BankAccount receiver,double amount){
        if (amount > 0 && sender.getBalance() >= amount){
            sender.withdraw(amount);
            receiver.deposit(amount);
            return true;
        }
        return false;
    }
}
class UPI 
extends PaymentMethod {

    private String pin;

    UPI(String pin) {
        this.pin = pin;
    }

    public boolean verifyPin(String enteredPin) {
        return pin.equals(enteredPin);
    }
}
class DebitCard extends PaymentMethod{
    private String cardNumber;
    DebitCard(String cardNumber) {
        this.cardNumber = cardNumber;
    }
}

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name1 = sc.nextLine();
        String acc1 = sc.nextLine();
        double balance1 = sc.nextDouble();
        String pin1 = sc.next();
        
        String name2 = sc.next();
        String acc2 = sc.next();
        double balance2 = sc.nextDouble();
        String pin2 = sc.next();

        BankAccount b1 = new BankAccount(name1, acc1, balance1);
        BankAccount b2 = new BankAccount(name2, acc2, balance2);

        UPI upi = new UPI(pin1);

        String enteredPin = sc.next();
        double amount = sc.nextDouble();

        if (!upi.verifyPin(enteredPin)) {

            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");

        }
        else {

            PaymentMethod payment = new PaymentMethod();

            if (payment.pay(b1, b2, amount)) {

                System.out.println("UPI Transaction Successful");
                System.out.println();
                System.out.println("Sender: " + b1.getName());
                System.out.println("Receiver: " + b2.getName());
                System.out.println("Transferred Amount: " + amount);
                
            }
            else {
                System.out.println("UPI Transaction Failed");
                System.out.println("Reason: Insufficient Balance or Invalid Amount");
            }
        }

        System.out.println();
        System.out.println("Sender Balance: " + b1.getBalance());
        System.out.println("Receiver Balance: " + b2.getBalance());

        sc.close();
    }
}
