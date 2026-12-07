public class Basics{
    public static void main(String[] args) {
        
        System.out.println("hello");

        printStar();
    }

    public static void printStar(){
        for(int i=0; i<5; i++){
            for(int j=0; j<5-i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

     
}