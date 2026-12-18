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
    public static int prefixSum(int num[]){
        maxSum =0;
        int currSum = 0;
        int prefix[] = new int [num.length];
        prefix[0] = num[0];
        for (int i=1; i<prefix.length; i++){
            prefix[i] = prefix[i-1] + num[i];
        }

        for(int i=0; i<num.length-1; i++){
            int start = i;
            for(int j=i; j<num.length; j++){
                int end = j;
                currSum = start == 0 ? prefix[end] : prefix[end]-prefix[start-1];;
                
                maxSum = Math.max(currSum, maxSum);
            }
        }
        System.out.println(maxSum);
        return maxSum;
    }

    //Kadane's algorithm Max SubArray sum
    public static int kadanesAlgo(int num[]){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for(int i=0; i<num.length; i++){
            currSum += num[i];
            if(currSum < 0){
                currSum = 0;
            }

            maxSum = Math.max(maxSum, currSum);
        }
        System.out.println("Max subArray sum = " + maxSum);
        return maxSum;
    }

    //Trapping Rainwater 
    public static int trappedRainwater(int height[]){
        int n=height.length;

        //left max height
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i=1; i<n; i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }

        //Right max height
        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }

        int trappedWater = 0;
        for(int i=0; i<n; i++){
            //Water level calc
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            //trapped water calc per index.
            trappedWater += waterLevel - height[i];
        }
        System.out.println("Trapped water on bars = " + trappedWater);
        return trappedWater;

    }

    //Buy & sell Stocks 
    public static int stockProfit(int stockPrice[]){
        int maxProfit = 0;
        int buyingPrice = stockPrice[0];
        for(int i=1; i<stockPrice.length; i++){
            if(stockPrice[i] > buyingPrice){
                maxProfit = Math.max(maxProfit, stockPrice[i]-buyingPrice);
            }
            else{
                buyingPrice = stockPrice[i];
            }
        }
        System.out.println("Maximum profit = "+maxProfit);
        return maxProfit;
    }

    public static void main(String[] args) {
        
        int numbers[] = {3, 5, 8, 12, 13, 18, 10, 23, 20};
        int key = 23;
        LinearSearch(numbers, key);
        getLargest(numbers);
        java.util.Arrays.sort(numbers); //Because of my class name Arrays creating conflict.
        System.out.println(binarySearch(numbers, key));
        reverse(numbers);
        pairsOfArray(numbers);
        int num[] = {1, -2, 6, -1, 3, -4};
        maxSubArraySum(num);
        prefixSum(num);
        kadanesAlgo(num);
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        trappedRainwater(height);

        int stockPrice[] = {7, 1, 5, 3, 6, 4};
        stockProfit(stockPrice);
        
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
