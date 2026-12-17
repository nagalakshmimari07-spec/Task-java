import java.util.Scanner;
class InverseMatrix{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[][] arr=new int[2][2];
        System.out.println("Enter a Number:");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                arr[i][j]=sc.nextInt();
                }
                }
                int det=(arr[0][0]*arr[1][0])-(arr[1][1]*arr[0][1]);
                System.out.print("Det(A):" +det);
                if(det!=0){
                for(int i=0;i<arr.length;i++){
                    for(int j=0;j<arr.length;j++){
                        if(i==0&&j==0){
                            System.out.print((double)arr[1][1]/det + " ");
                        }
                        else if(i==0&&j==1){
                            System.out.print((double)arr[0][1]/det + " ");
                        }
                        else if(i==1&&j==0){
                            System.out.print((double)arr[1][0]/det + " ");
                        }
                        else{
                            System.out.print((double)arr[0][0]/det + " ");
                        }
                        System.out.println("");
                    }
                }
                }

}
}