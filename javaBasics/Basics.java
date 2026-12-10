import java.util.Scanner;

public class Basics{
//    public static void main(String[] args) {
        
       // System.out.println("hello");

        //printStar();
        //whileLoop();
        //getReverseNumber();
        //ReverseNumber();
        //doWhileLoop();
        //breakUses();
        //continueUses();

        //PrimeNumber();

    //}

    public static void printStar(){
        for(int i=0; i<5; i++){
            for(int j=0; j<5-i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void whileLoop(){
        int counter = 0;
        while(counter < 10){
            System.out.println("worked " + counter + " times");
            counter++;
        }
    }


    //Reverse number
    public static void getReverseNumber(){

        int n = 10899;
        while(n > 0){
            int lastDigit = n % 10;
            System.out.print(lastDigit + " ");
            n = n / 10;
        }
        System.out.println();
    }

    //Reverse number
    public static void ReverseNumber(){

        int n = 10899;
        int rev = 0;

        while(n > 0){
            int lastDigit = n % 10;
            
            rev = rev*10 + lastDigit;
            
            n = n / 10;
        }
        System.out.println(rev);
    }

     //Do while loop
    public static void doWhileLoop(){

        int num = 0;
        do{
            System.out.println("Must do part even if the while condition is false");
            num++;
        }while(num < 10);
    }

    public static void breakUses(){
        Scanner sc = new Scanner(System.in);

        do{
            System.out.print("Enter number : ");
            int n = sc.nextInt();

            if(n % 10 == 0){
                break;
            }
            System.out.println(n);
        }while(true);
    }


    //Continue
    public static void continueUses(){
        Scanner sc = new Scanner(System.in);

        do{
            System.out.print("Enter number : ");
            int n = sc.nextInt();

            if(n % 10 == 0){
                continue;
            }
            System.out.println("Number isn't multiple of 10" + n);
        }while(true);
    }

    //Check if a number is prime or not
    public static void PrimeNumber(){
        //Scanner sc = new Scanner(System.in);

        //int n = sc.nextInt();
        int n = 5;
        boolean isPrime = true;
        for(int i=0; i<=n-1; i++){
            if(n % i == 0){
                isPrime = false;
                break;
            }
        }

        if(isPrime){
            System.out.println("The number is prime");
        }else{
            System.out.println("Not prime");
        }
    }
}