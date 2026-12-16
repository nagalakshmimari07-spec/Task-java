import java.util.Scanner;

public class Main{

    public static int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a positive number:");
        int n = sc.nextInt();

        int temp = n;
        int sum = 0, reverse = 0, count = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            count++;
            temp /= 10;
        }

        temp = n;
        while (temp > 0) {
            int digit = temp % 10;
reverse = reverse * 10 + digit;
temp /= 10;
}        
int arm = 0;
temp = n;
while (temp > 0) {
int digit = temp % 10;
arm += (int) Math.pow(digit, count);
temp /= 10;
}
boolean palindrome = (n == reverse);
boolean Armstrong = (n == arm);
boolean prime = true;
System.out.println("Number Analysis:");
System.out.println("Original Number: " + n);
System.out.println("Sum of Digits: " + sum);
System.out.println("Reverse Number: " + reverse);
System.out.println("Digit Count: " + count);
System.out.println("Palindrome: " + (palindrome ? "Yes" : "No"));
System.out.println("Armstrong: " + (Armstrong ? "Yes" : "No"));
System.out.println("Prime Number: " + (prime ? "Yes" : "No"));
System.out.println("Factorial of Digit Sum: " + factorial(sum));
sc.close();
}
}



