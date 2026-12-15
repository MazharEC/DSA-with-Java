package Array;
import java.util.*;

public class Arrays {

    //Linear search in an array
    public static int LinearSearch(int num[], int key){
        
        for(int i=0; i<num.length; i++){
            if(num[i] == key){
                System.out.println("Found at index " + i);
                return i;
            }
        }
        System.out.println("Not found");
        return -1;
    }

    //Finding Largest number in an array
    public static int getLargest(int numb[]){

        int largest = Integer.MIN_VALUE;  //-infinity
        int smallest = Integer.MAX_VALUE;  //+infinity

        for(int num : numb){   //foreach loop used
            if(num > largest){
                largest = num;
            }
            if(num < smallest){
                smallest = num;
            }
        }
        System.out.println("Smallest in array = " + smallest);
        System.out.println("Largest num in array = " + largest);
        return largest;
    }

    //Binary search
    public static int binarySearch(int numb[], int key){
        
        int start = 0, end = numb.length-1;

        while(start <= end){
            int mid = (end-start)/2 + start;

            if(numb[mid] == key){
                return mid;
            }else if(numb[mid] < key){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return -1;
    }

    //Reverse an array
    public static void reverse(int numb[]){
        int first = 0, last = numb.length-1;

        while(first < last){
            //swap the element
            int temp = numb[first];
            numb[first] = numb[last];
            numb[last] = temp;

            first++;
            last--;
        }

        for(int num: numb){
            System.out.print(num+", ");
        }
    }

    //Creating Pairs of element in array
    public static void pairsOfArray(int num[]){

        for(int i=0; i<num.length-1; i++){
            for(int j=i+1; j<num.length; j++){
                System.out.print("("+ num[i] + "," + num[j] + ") ");
            }
            System.out.println();
        }
        //Numbers of pairs = n(n-1) / 2;
    }

    //Maximum subArray sum Brute Force approach 
    public static int maxSum = Integer.MIN_VALUE;

    public static int maxSubArraySum(int num[]){

        for(int i=0; i<num.length-1; i++){
            for(int j=i; j<num.length; j++){
                int currSum = 0;
                for(int k=i; k<=j; k++){
                    currSum += num[k];
                }
                maxSum = Math.max(currSum, maxSum);
            }
        }
        System.out.println(maxSum);
        return maxSum;
    }

    //MaxSubArraySum using Prefix Sum
    

    public static void main(String[] args) {
        
        int numbers[] = {3, 5, 8, 12, 13, 18, 10, 23, 20};
        int key = 23;
        // LinearSearch(numbers, key);
        // getLargest(numbers);
        // java.util.Arrays.sort(numbers); //Because of my class name Arrays creating conflict.
        // System.out.println(binarySearch(numbers, key));
        // reverse(numbers);
        //pairsOfArray(numbers);
        int num[] = {1, -2, 6, -1, 3};
        maxSubArraySum(num);
        
    }








    public static void justBasic(){ 
    //Creating of array 
        int marks[] = new int[10]; 
        
        //Assigning data into array
        marks[0] = 10;
        marks[1] = 20;
        marks[2] = 30;

        //Can take data from user
        Scanner sc = new Scanner(System.in);
        for(int i=3; i<marks.length; i++){
            marks[i] = sc.nextInt();
        }

        //Calling from array
        for(int i=3; i<marks.length; i++){
            System.out.println("data from array index "+ i +"= " + marks[i]);
        }
    }
    
}
