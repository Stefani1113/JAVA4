import java.util.Scanner;

public class Matriz {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        System.out.print("Ingrese la matriz 3x3: ");
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.println("Matriz [" + i + "] [" + j + "]: ");
                matriz [i][j] = scan.nextInt();
            }
        }

        int sumaPrincipal = 0;
        int sumaSecundaria = 0;

        for (int i = 0; i < 3; i++) {
            sumaPrincipal += matriz[i][i];
            sumaSecundaria += matriz[i][2 - i]; 
        }

        System.out.println("Suma de la diagonal principal: " + sumaPrincipal);
        System.out.println("Suma de la diagonal secundaria: " + sumaSecundaria);

        scan.close();
    }
}
