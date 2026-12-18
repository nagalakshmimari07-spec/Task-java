import java.util.Scanner;
class Anagram{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Sentence1:");
        String str1=sc.nextLine();
        System.out.println("Enter a Sentence2:");
        String str2=sc.nextLine();
        str1=str1.toLowerCase().replace(" ", "");
        str2 = str2.toLowerCase().replace(" ", "");
        int count=0;
        if(str1.length()==str2.length()){
            for(int i=0;i<str1.length();i++){
                for(int j=0;j<str2.length();j++){
                    if(str1.charAt(i)==str2.charAt(j)){
                        count++;
                        break;
                    }
                }
            }
        if(count==str1.length()){
            System.out.println("Both Sentences are Anagram");
            }
            else{
                System.out.println("Not Anagram");
            }
        }
    }
}