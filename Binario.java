import java.util.Scanner;

public class Binario {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = scan.nextInt();

        String binario = "";

        while (numero > 0) {
            int residuo = numero % 2;
            binario = residuo + binario;
            numero = numero / 2;
        }

        System.out.println("Binario: " + binario);

        scan.close();
    }
}
