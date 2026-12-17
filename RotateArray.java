public class RotateArray{
    public static void main(String[]args){
        int[][] a = {
            {1,2,3},{4,5,6},{7,8,9}
        };
        int[][] rotate = new int[3][3];
        for(int i = 0;i<a.length;i++){
            for(int j =0;j<a[0].length;j++){
                rotate[j][a.length -1 - i] =a [i][j];
            }
        }
        for(int i = 0; i < rotate.length; i++){
        for(int j = 0; j < rotate[0].length; j++){
            System.out.print(rotate[i][j]+ " ");
           }
           System.out.println();
        }
    }
}