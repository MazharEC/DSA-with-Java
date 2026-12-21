package array;

public class Arrays2D {

    //Spiral matrix print
    public static void spiralMatrix(int matrix[][]){

        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length-1;
        int endCol = matrix[0].length-1;

        while(startRow <= endRow && startCol <= endCol){
            //Top
            for(int j=startCol; j<=endCol; j++){
                System.out.print(matrix[startRow][j]+" ");
            }
            //Right
            for(int i=startRow+1; i<=endRow; i++){
                System.out.print(matrix[i][endCol]+" ");
            }
            //Bottom
            for(int j=endCol-1; j>=startCol; j--){
                if(startCol == endCol) {
                    break;
                }
                System.out.print(matrix[endRow][j]+" ");
            }

            //left
            for(int i=endRow-1; i>=startRow+1; i--){
                if(startCol == endCol) {
                    break;
                }
                System.out.print(matrix[i][startCol]+ " ");
            }
            

            startRow++;
            startCol++;
            endCol--;
            endRow--;

        }
    }

    //Diagonal sum of 2D Array
    public static int diagonalSum(int matrix[][]){ //O(n)
        int sum = 0;

        for(int i=0; i<matrix.length; i++){
            //primary diagonal sum
            sum += matrix[i][i];

            //secondary diagonal sum
            sum += matrix[i][matrix.length-i-1];
        }
        System.out.println("Diagonal sum of Matrix = "+ sum);
        return sum;
    }

    //Search in a sorted matrix (2D array)
    public static boolean stairCaseSearch(int matrix[][], int key){
        int row = 0;
        int col = matrix[0].length-1;

        while(row < matrix.length && col >= 0){
            if(matrix[row][col] == key){
                System.out.println("Key found at (" + row + ("," + col +")"));
                return true;
            }
            else if(matrix[row][col] > key){
                col--;
            }else{
                row++;
            }
        }
        System.out.println("Key not found");
        return false;
    } 
    
    public static void main(String[] args) {
        int matrix[][] = {{1, 2, 3, 4},
                          {5, 6, 7, 8},
                          {9, 10, 11, 12},
                        {13, 14, 15, 16}};

        spiralMatrix(matrix);

        diagonalSum(matrix);

        stairCaseSearch(matrix, 22);
    }
}
