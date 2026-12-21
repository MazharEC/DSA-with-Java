package bitManipulation;
import java.util.*;

public class BitManipulation {

    //even odd by bitwise operator
    public static void oddOrEven(int n){
        int bitmask = 1;
        
        if((n & bitmask) == 0){
            System.out.println(n + " is even number");
        }
        else{
            System.out.println(n + " is Odd number");
        }
    }

    // get n th bit of a number
    public static int getIthBit(int n, int i){
        int bitmask = 1 << i;
        if((n & bitmask) == 0){
            System.out.println(0);
            return 0;
        }
        System.out.println(1);
        return 1;
    }

    //set I th bit 
    public static int setIthBit(int n, int i){
        int bitmask = 1 << i;
        return n | bitmask;
    }

    //clear I th bit of n
    public static int clearIthBit(int n, int i){
        int bitmask = ~(1 << i);
        System.out.println((n & bitmask));
        return 0;
    }

    //update i th bit 
    public static int updateIthBit(int n, int i, int newBit){

        n = clearIthBit(n, newBit);
        int bitMask = newBit << i;
        return n | bitMask;
    }

    //clear last I bits
    public static int clearIBits(int n, int i){
        int bitmask = (~0) << i;
        return n & bitmask;
    }

    // Clear range of bits
    public static int clearRangeBits(int n, int i, int j){
        int a = (~0) << (j+1);
        int b = (1 << i) - 1;
        int bitmask = a | b;
        return n & bitmask;
    }

    // check if a number is power of 2
    public static boolean isPowerOfTwo(int n){

        return (n & (n-1)) == 0;
    }

    //count set bits in a number
    public static int countSetBits(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) != 0){
                count++;
            }
            n = n >> 1;
        }
        return count;
    }

    //exponential calculation
    public static int fastExpo(int n, int a){
        int ans = 1;

        while(a > 0){
            if((a & 1) != 0){
                ans *= n;
            }
            n *= n;
            a = a >> 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(5 & 6); // = 100 = 4 AND
        System.out.println(5 | 6); // = 111 = 7 OR
        System.out.println(5 ^ 6); // = 011 = 3 XOR
        System.out.println(~0); // = -1 NOT of 0
        System.out.println(5 << 2); // = 20 left shift (x << a) = x * 2^a (pow(2,a))  
        System.out.println(8 >> 1);// = 4 right shift a >> b = a * 1/2^b
        
        oddOrEven(4);
        oddOrEven(5);

        getIthBit(13, 1);
        System.out.println(setIthBit(13, 1));
        clearIthBit(15, 1);
        System.out.println(updateIthBit(13, 2, 0));
        System.out.println(clearIBits(15, 2));
        System.out.println(clearRangeBits(31, 1,3));
        System.out.println(isPowerOfTwo(8));
        System.out.println(countSetBits(15));
        System.out.println(fastExpo(3, 5)); //3^5 = 243

    }
}
