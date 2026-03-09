import java.util.Scanner;

public class PrimeOddEven {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Hello! Please input your number for us to identify: ");
        int number = sc.nextInt();
        
        String oddEvenResult;
        String primeResult;
        
        // Check if number is odd or even
        if(number % 2 == 0){
            oddEvenResult = "Even";
        }else{
            oddEvenResult = "Odd";
        }
        
        // Check if number is prime
        boolean isPrime = true;
        
        if (number < 2) {
            isPrime = false;  // 0 and 1 are not prime numbers
        } else {
            // Check divisibility from 2 to sqrt(number)
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        
        if (isPrime) {
            primeResult = "Prime";
        } else {
            primeResult = "Not Prime";
        }
        
        System.out.println(number + " is " + oddEvenResult + " and " + primeResult + "!");

        sc.close();
    }
    
}