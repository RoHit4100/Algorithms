package Striver;

public class PascalTriangle {
    public static void main(String[] args) {
        // First question will be given n and r find that respective number in the pascal triangle
        System.out.println(findTheGivenPascalNumber(7, 2));

        // Given the Nth row print the entire row for the pascal triangle
        printEntireRowOfPascalTriangle(6);

        // Given the Nth row, print the entire pascal triangle
        // optimal will be O(n^2)
        for(int r = 1; r <= 6; r++){
            printEntireRowOfPascalTriangle(r);
        }
    }

    public static void printEntireRowOfPascalTriangle(int n){
        // Below will be the brute force for the printing a pascal row
//        for(int i = 0; i < n; i++){
//            System.out.print(findTheGivenPascalNumber(n - 1, i));
//            System.out.print(" ");
//        }

        System.out.println();
        // Optimal for the printing a row
        long result = 1;
        System.out.print(result + " ");
        for(int i = 1; i < n; i++){
            result = result * (n - i);
            result = result / i;
            System.out.print(result + " ");
        }

    }
    public static long findTheGivenPascalNumber(int n, int r) {
        long result = 1;

        // Optimization: nCr is the same as nC(n-r)
        if (r > n / 2) {
            r = n - r;
        }

        for (int i = 0; i < r; i++) {
            // formula --> result * (n - i) / (i + 1)
            result = result * (n - i);
            result = result / (i + 1);
        }
        return result;
//        System.out.println("The value at row " + n + ", column " + r + " is: " + result);
    }
}