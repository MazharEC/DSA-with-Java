package sorting;
import java.util.Arrays;

public class BasicSorting {

    //Bubble sort algorithm
    public static void bubbleSort(int arr[]){

        for(int turn = 0; turn<arr.length; turn++){
            for(int j=0; j<arr.length-1-turn; j++){

                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    //Selection Sort algorithm
    public static void selectionSort(int[] arr){

        for(int i=0; i<arr.length-1; i++){
            int minPosition = i;
            for(int j=i+1; j<arr.length; j++){
                //Ascending order
                if(arr[minPosition] > arr[j]){
                    minPosition = j;
                }
                //descending order
                // if(arr[minPosition] < arr[j]){
                //     minPosition = j;
                // }
            }
            //Swap
            int temp = arr[minPosition];
            arr[minPosition] = arr[i];
            arr[i] = temp;
        }
    }

    //Insertion Sort
    public static void insertionSort(int[]arr){
        for(int i=1; i<arr.length; i++){
            int curr = arr[i];
            int prev = i-1;
            //Finding correct pos to insert
            while(prev >=0 && arr[prev] > curr){
                arr[prev+1] = arr[prev];
                prev--;
            }
            //insertion
            arr[prev+1] = curr;
        }
    }

    //Counting sort for repeating value in array
    public static void countingSort(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest+1];
        for(int i=0; i<arr.length; i++){
            count[arr[i]]++;
        }

        //sorting
        int j = 0;
        for(int i=0; i<count.length; i++){
            while(count[i] > 0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};
        bubbleSort(arr);
        selectionSort(arr);
        insertionSort(arr);

        Arrays.sort(arr, 0, 3);// Inbuilt sort between index
        
        printArr(arr);
        Arrays.sort(arr); //Java Inbuilt sorting

        //Arrays.sort(arr, 0, 3, Collections.reverseOrder()); // Need data type Primitive (INTEGER)
        
        //Arrays.sort(arr, Collections.reverseOrder()); //Reverse order sorting Need Primitive type (INTEGER) 
        printArr(arr);

        int nums[] = {1, 4, 1, 3, 4, 5, 7, 3};
        countingSort(nums);
        printArr(nums);

        //OPTIMIZED sort

        int arr2[] = {6, 3, 9, 5, 2, 8};
        OptimizeSorting.mergeSort(arr2, 0, arr2.length-1);
        OptimizeSorting.quickSort(arr2, 0, arr2.length-1);
        OptimizeSorting.printArr(arr2);

        int array[] = {4, 5, 6, 7, 0, 1, 2, 3};
        int target = 2;
        System.out.println(OptimizeSorting.search(array, target, 0, array.length-1));
    }
}
