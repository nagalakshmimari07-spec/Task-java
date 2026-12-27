import java.util.Scanner;
class Wallet{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int deposits=0;
        int withdrawals=0;
        for(int i=0;i<n;i++){
            int amount=sc.nextInt();
            if(amount>0){
                deposits=deposits+amount;
            }
            else if(amount<0){
                withdrawals=withdrawals-amount;
            }
        }
        int net=deposits-withdrawals;
        System.out.println("Total Deposits: " +deposits);
        System.out.println("Total Withdrawals: " +withdrawals);
        System.out.println("Net Amount: " +net);
    }
}