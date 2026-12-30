package sorting;

public class OptimizeSorting {
    
    public static void printArr(int arr[]){

        for (int element : arr) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    //mergeSort fun
    public static void mergeSort(int arr[], int si, int ei){
        if(si >= ei){
            return;
        }

        int mid = si + (ei-si)/2;
        mergeSort(arr, si, mid);  //left
        mergeSort(arr, mid+1, ei); // right

        merge(arr, si, mid, ei);
    }
    //merge part
    public static void merge(int arr[], int si, int mid, int ei){
        int temp[] = new int[ei-si+1];
        int i = si;
        int j = mid+1;
        int k = 0;

        while(i <= mid && j <= ei){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++; k++;
            } else {
                temp[k] = arr[j];
                j++; k++;
            }
        }

        //remaining left
        while(i <= mid){
            temp[k++] = arr[i++];
        }
        //remaining right
        while(j <= ei){
            temp[k++] = arr[j++];
        }

        //copy temp array to original array
        for(k=0, i=si; k<temp.length; k++, i++){
            arr[i] = temp[k];
        }
    }

    //quick sort
    public static void quickSort(int arr[], int si, int ei){
        if(si >= ei){
            return;
        }

        int pIdx = partition(arr, si, ei);
        quickSort(arr, si, pIdx-1); // left
        quickSort(arr, pIdx+1, ei); //right
    }
    public static int partition(int arr[], int si, int ei){
        int pivot = arr[ei];
        int i = si-1; // to make place for element smaller than pivot

        for( int j=si; j<ei; j++){
            if(arr[j] <= pivot){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;

        return i;
    }

    //binary search in sorted & rotated array
    public static int search(int arr[], int tar, int si, int ei){
        if(si > ei){
            return -1;
        }

        int mid = si + (ei-si)/2;
        //Found case
        if(arr[mid] == tar){
            return mid;
        }

        //mid on line1
        if(arr[si] <= arr[mid]){
            //case a : left
            if(arr[si] <= tar && tar <= arr[mid]){
                return search(arr, tar, si, mid-1);
            } else {
                //case b : right
                return search(arr, tar, mid+1, ei);
            }

        } else {
            //case c: right
            if(arr[mid] <= tar && tar <= arr[ei]){
                return search(arr, tar, mid+1, ei);
            } else {
                //case d : left
                return search(arr, tar, si, mid-1);
            }
        }
    }
}
