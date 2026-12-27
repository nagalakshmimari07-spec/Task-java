import java.util.Scanner;
class Armstrong{
    static boolean isArmstrong(int number){
        int temp=number;
        int digits=0;
        int sum=0;
        do{
            digits++;
            temp=temp/10;
        } while(temp>0);
        temp=number;
        do{
            int digit=temp % 10;
            int power=1;

            for(int i=1;i<=digits;i++){
                power=power*digit;
            }

            sum=sum+power;
            temp=temp/10;
        } while(temp>0);

        return sum==number;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();

        if(isArmstrong(number)){
            System.out.println(number+"is an Armstrong Number");
        } else {
            System.out.println(number+"is Not an Armstrong Number");
        }
    }
}