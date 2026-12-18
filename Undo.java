import java.util.Scanner;
class Undo{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:");
        String str = sc.nextLine();
        int position = str.lastIndexOf(" ");
        String result = str.substring(0, position);
        System.out.println(result);
    }
}