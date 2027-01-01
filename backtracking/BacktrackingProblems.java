package backtracking;

public class BacktrackingProblems {

    //finding subsets of a string using backtracking (n*2^n)
    public static void findSubsets(String str, String set, int i){
        if(i == str.length()){
            System.out.println(set);
            return;
        }

        //Yes choice
        findSubsets(str, set+str.charAt(i), i+1);
        //No choice
        findSubsets(str, set, i+1);
    }

    //finding all permutations of a string (n*n!)
    public static void findPermutations(String str, String ans){
        if(str.length() == 0){
            System.out.println(ans);
            return;
        }

        for(int i=0; i<str.length(); i++){
            char curr = str.charAt(i);
            //"abcde" => "ab" + "de" = "abde"
            String newStr = str.substring(0, i) + str.substring(i+1);
            findPermutations(newStr, ans+curr);
        }
    }

    public static void main(String[] args) {
        
        String str = "abc";
        //findSubsets(str, "", 0);

        //findPermutations(str, "");
    }
}
