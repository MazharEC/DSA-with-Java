package Strings;
import java.util.*;

public class Strings {

    //Normal iteration in a string
    public static void iterationInString(String str){

        for(int i=0; i<str.length(); i++){
            System.out.print(str.charAt(i) + " ");
        }
    }

    //Check if a string is a Palindrome
    public static boolean isPalindrome(String str){
        int n = str.length();

        for(int i=0; i<n/2; i++){
            if(str.charAt(i) != str.charAt(n-1-i)){
                System.out.println(str + " is not palindrome");
                return false;
            }
        }
        System.out.println(str + " is palindrome");
        return true;
    }

    //getting distance of given directions
    public static float getShortestPath(String path){
        int x = 0, y = 0;
        
        for(int i=0; i<path.length();i++){
            if(path.charAt(i) == 'N'){ //north
                x++;
            }
            else if(path.charAt(i) == 'S'){ //south
                x--;
            }
            else if(path.charAt(i) == 'W'){ // west
                y++;
            }
            else{ // east 
                y--;
            }
        }
        int xSqr = x*x;
        int ySqr = y*y;

        return (float)Math.sqrt(ySqr + xSqr);
    }

    //largest string lexicographic order
    public static void largestStr(String [] fruits){
        String largest = fruits[0];

        for(int i=0; i<fruits.length; i++){
            if(largest.compareTo(fruits[i]) < 0){
                largest = fruits[i];
            }
        }
        System.out.println(largest);
    }

    // StringBuilder
    public static void stringBuilder(){

        StringBuilder sb = new StringBuilder();
        for(char ch='a'; ch<='z'; ch++){
            sb.append(ch);
        }
        
        System.out.println(sb);
        System.out.println(sb.charAt(9));
        System.out.println(sb.length());
    }
    
    //converting 1st letter after space into Uppercase
    public static String toUpperCase(String str){
        StringBuilder sb = new StringBuilder();

        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for(int i=1; i<str.length(); i++){
            if(str.charAt(i) == ' ' && i<str.length()-1){
                sb.append(str.charAt(i++));
                sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

    // String compression
    public static void stringCompress(String str){
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<str.length(); i++){
            Integer count = 1;
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if(count > 1){
                sb.append(count.toString());
            }
        }
        System.out.println(sb.toString());
    }
    
    public static void main(String[] args) {
        String str = "Bhosdiwala";
        iterationInString(str);
        isPalindrome(str);

        String path = "WNEENESENNN";
        System.out.println(getShortestPath(path));

        String fruits[] = {"apple", "grape", "Orange", "strawberry"};
        largestStr(fruits);

        //StringBuilder
        stringBuilder();
        String str1 = "Hi, i am claude agent";
        System.out.println(toUpperCase(str1)); 

        String strComp = "aaabbbcddf";
        stringCompress(strComp);
    }
}
