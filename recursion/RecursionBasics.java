package recursion;

public class RecursionBasics {

    //Printing number Decreasing order using recursion
    public static void printDecOrder(int n){

        if(n == 1){
            System.out.println(n);
            return;
        }
        System.out.print(n + " ");
        printDecOrder(n-1);
    }

    //Print number increasing order using recursion
    public static void printIncOrder(int n){

        if(n == 1){
            System.out.print(n + " ");
            return;
        }
        printIncOrder(n-1);
        System.out.print(n + " ");
        
    }

    //Calc factorial of N number using recursion
    public static int factorial(int n){
        if(n == 0){
            return 1;
        }

        return n * factorial(n-1);    
    }

    //Sum of N natural numbers using recursion
    public static int sumOfnNum(int n){
        if(n == 1){
            return 1;
        }
        
        return n + sumOfnNum(n-1);
    }

    public static void main(String[] args) {
        printIncOrder(10);
        printDecOrder(10);
        System.out.println(factorial(7));
        System.out.println(sumOfnNum(9));

        System.out.println(RecursionProblems.FibonacciNum(5));

        RecursionProblems obj = new RecursionProblems();

        int arr[] = {2, 3, 4, 5, 6, 7, 9, 5, 7, 8, 8, 10};
        System.out.println(obj.isSorted(arr, 0));
        System.out.println(obj.firstOccurrence(arr, 5, 0));

        System.out.println(obj.lastOccurrence(arr, 5, 0));

        System.out.println(RecursionProblems.power(2, 5));
        System.out.println(RecursionProblems.tilling(5));

        String str = "mazharulalam";
        RecursionProblems.removeDuplicate(str, 0, new StringBuilder(""), new boolean[26]);

        System.out.println(RecursionProblems.friendsPairing(4));

        RecursionProblems.binString(3, 0, "");

    }
}
