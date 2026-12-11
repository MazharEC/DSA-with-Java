package function;

import java.util.Scanner;

public class Function {

    public static int factorial(int n){

        int facto = 1;
        
        for (int i=1; i<=n; i++){
            facto *= i;
        }
        return facto;
    }

    //Binomial coefficient finding by function or method calling
    public static int BinomialCoefficient(int n, int r){

        int n_fact = factorial(n);
        int r_fact = factorial(r);
        int nmr_fact = factorial(n-r);

        int binCoeff = n_fact / (r_fact * nmr_fact);

        return binCoeff;
    }

    //Function overloading means same function name with different parameter or different return type.


    //prime number checking Optimized approach

    public static boolean isPrime(int n){

        if( n == 2){
            return true;
        }

        for(int i=2; i<=Math.sqrt(n); i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }

    //Convert Binary number into Decimal
    public static int binaryToDecimal(int binNum){
        int dec = 0;
        int pow = 0;
        
        while(binNum > 0){
            int lastDigit = binNum % 10;
            dec += (lastDigit * (int)Math.pow(2, pow));
            pow++;
            binNum /= 10;
        }
        return dec;
    }

    //Convert Decimal into Binary
    public static void decToBIn(int n){

        int decNum = n;
        int pow = 0;
        int binNum = 0;

        while(n > 0){
            int rem = n % 2;
            binNum += (rem * (int)Math.pow(10,pow));
            pow++;
            n /= 2;
        }
        System.out.println("Binary conversion of " + decNum + "= " + binNum);
    }
    
    // public static void main(String[] args) {

    //     System.out.println(factorial(8));
    //     System.out.println(BinomialCoefficient(6, 3));
    //     System.out.println(isPrime(11));

    //     //Finding all prime number in a range
    //     int n = 15;
    //     for(int i=2; i<=n; i++){
    //         if(isPrime(i)){
    //             System.out.println(i + " is a prime number");
    //         }    
    //     }

    //     System.out.println(binaryToDecimal(1011011));
    //     decToBIn(15);
    // }
}
