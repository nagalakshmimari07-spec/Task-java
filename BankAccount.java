import java.util.Scanner;
class BankAccount{
    private int accountNumber;
    private String accountHolder;
    private double balance;
    void acceptDetails(int number,String name,double amount){
        accountNumber=number;
        accountHolder=name;
        balance=amount;
    }
    void deposit(double amount){
        if(amount>0){
            balance=balance+amount;
            System.out.println("Deposit Successful");
        }
    }
    void withdraw(double amount){
        if(amount>balance){
            System.out.println("Insufficient Balance");
        } else if(amount>0){
            balance=balance-amount;
            System.out.println("Withdrawal Successful");
        }
    }
    double getBalance() {
        return balance;
    }
    void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Final Balance: " + (int)getBalance());
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        BankAccount b1=new BankAccount();
        int number=sc.nextInt();
        sc.nextLine();
        String name=sc.nextLine();
        double balance=sc.nextDouble();
        double deposit=sc.nextDouble();
        double withdraw=sc.nextDouble();
        b1.acceptDetails(number,name,balance);
        b1.deposit(deposit);
        b1.withdraw(withdraw);
        b1.displayDetails();
    }
}