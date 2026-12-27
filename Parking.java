import java.util.Scanner;
class Parking{
    static int calculateParkingFee(int hours){
        int fee=0;
        for(int i=1;i<=hours;i++){
            if(i<=2){
                fee+=20;
            }
            else if(i<=5){
                fee+=15;
            }
            else{
                fee+=10;
            }
        }
        return fee;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int hours=sc.nextInt();
        int fee=calculateParkingFee(hours);
        System.out.println("Parking Fee: "+fee);
    }
}