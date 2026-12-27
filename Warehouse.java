import java.util.Scanner;
class Warehouse{
    static int calculateBoxes(int n){
        if(n==0){
            return 0;
        }
        return n+calculateBoxes(n-1);
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int total=calculateBoxes(n);
        System.out.println("Total Boxes: " + total);
    }
}