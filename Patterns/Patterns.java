package patterns;

public class Patterns {

    //Patterns Hollow rectangle
    public static void hollowRectangle(int rows, int cols){
        for(int i=1; i<=rows; i++){
            for(int j=1; j<=cols; j++){
                if(i==1 || j==1 || i==rows || j==cols){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    //Inverted Rotated Half-Pyramid
    public static void InvertedRotatedHalfPyramid(int rows, int cols){

        for(int i=1; i<=rows; i++){
            for(int j=1; j<=cols-i; j++){
                System.out.print("  ");
            }
            for(int j=cols-i+1; j<=cols; j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }

    //Inverted Half Pyramid with numbers
    public static void InvertedHalfPyramidWithNum(int rows){

        for(int i=1; i<=rows; i++){
            for(int j=1; j<=rows-i+1; j++){
                System.out.print(" " + j);
            }
            System.out.println();
        }
    }

    //FLOYD's Triangle
    public static void FloydsTriangle(int rows){
        int count = 1;
        for(int i=1; i<=rows; i++){
            for(int j=1; j<=i; j++){
                System.out.print(count++ + " ");
            }
            System.out.println();
        }
    }

    //0-1 Triangle
    public static void ZeroOneTriangle(int rows){
        
        for(int i=1; i<=rows; i++){
            for(int j=1; j<=i; j++){
                if((i+j) % 2 == 0){
                    System.out.print(1 + " ");
                }else{
                    System.out.print(0 + " ");
                }
            }
            System.out.println();
        }
    }

    //Butterfly Pattern
    public static void ButterflyPattern(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            for(int j=1; j<=(n-i)*2; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print(" *");
            }

            System.out.println();
        }

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                System.out.print("* ");
            }
            for(int j=1; j<=(i-1)*2; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=n-i+1; j++){
                System.out.print(" *");
            }

            System.out.println();
        }
    }
    
    //Solid Rhombus patterns
    public static void Rhombus(int n){

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }

            for(int j=1; j<=n; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    //Hollow Rhombus patterns
    public static void HollowRhombus(int n){

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }

            for(int j=1; j<=n; j++){
                if(j==1 || j==n || i==1 || i==n){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    //Diamond Pattern
    public static void DiamondPattern(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=2*i - 1; j++){
                System.out.print("* ");
            }
            
            System.out.println();
        }

        for(int i=n; i>=1; i--){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=2*i - 1; j++){
                System.out.print("* ");
            }
            
            System.out.println();
        }
    }

    public static void main(String[] args) {
        
        hollowRectangle(5,5);
        InvertedRotatedHalfPyramid(5, 5);
        InvertedHalfPyramidWithNum(5);
        FloydsTriangle(5);
        ZeroOneTriangle(5);
        ButterflyPattern(5);
        Rhombus(5);
        HollowRhombus(5);
        DiamondPattern(4);
    }
}
