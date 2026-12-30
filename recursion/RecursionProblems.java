package recursion;

public class RecursionProblems {
    
    //calculate nth term of fibonacci number
    public static int FibonacciNum(int n){
        if(n == 0 || n == 1){
            return n;
        }

        int fnm1 = FibonacciNum(n-1);
        int fnm2 = FibonacciNum(n-2);

        return fnm1 + fnm2;
    }

    //check if an array is sorted 
    public boolean isSorted(int arr[], int i){
        if(i == arr.length-1){
            return true;
        }
        if(arr[i] > arr[i+1]){
            return false;
        }

        return isSorted(arr, i+1);
    }

    //find the first occurrence of an element in an array
    public int firstOccurrence(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }

        return firstOccurrence(arr, key, i+1);
    }

    //find the last occurrence of an element in an array
    public int lastOccurrence(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }

        int isFound = lastOccurrence(arr, key, i+1);
        if(isFound == -1 && arr[i] == key){
            return i;
        }

        return isFound;
    }

    //calculate  x to the power n(Optimized)
    public static int power(int x, int n){
        if(n == 0){
            return 1;
        }

        int halfPower = power(x, n/2);
        int halfPowerSq = halfPower * halfPower;

        if(n % 2 != 0){
            halfPowerSq = x * halfPowerSq;
        }

        return halfPowerSq;
    }

    //tiles placing  problem
    public static int tilling(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        //for vertical placing
        int vertical = tilling(n-1);
        //for horizontal placing
        int horizontal = tilling(n-2);

        return vertical + horizontal;
    }

    //remove duplicate in a string
    public static void removeDuplicate(String str, int idx, StringBuilder newStr, boolean map[]){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }

        //logic
        if(map[str.charAt(idx) - 'a'] == true){
            removeDuplicate(str, idx+1, newStr, map);
        } else {
            newStr.append(str.charAt(idx));
            map[str.charAt(idx)-'a'] = true;
            removeDuplicate(str, idx+1, newStr, map);
        }
    }

    //peoples pairing problem (combination)
    public static int friendsPairing(int n){
        if(n == 1 || n == 2){
            return n;
        }

        return friendsPairing(n-1) + (n-1)*friendsPairing(n-2);
    }

    //print binary string without consecutive ones
    public static void binString(int n, int lastPlace, String str){
        if(n == 0){
            System.out.println(str);
            return;
        }

        binString(n-1, 0, str+"0");

        if(lastPlace == 0){
            binString(n-1, 1, str+"1");
        }
    }
    
}