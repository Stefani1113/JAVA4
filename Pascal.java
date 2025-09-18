import java.util.Scanner;

public class Pascal {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = scan.nextInt();

        int[][] pascal = new int[numero][numero];

        for (int i = 0; i <= numero -1; i++) {
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    pascal[i][j] = 1;
                }else{
                    pascal[i][j] = pascal[i-1][j-1] + pascal[i-1][j];
                }
            }
        }
        for (int i = 0; i <= numero -1; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(pascal[i][j] + " ");
            }
            System.out.println();
        }
        scan.close();
    }
}
