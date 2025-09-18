import java.util.Scanner;

public class Perfecto {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = scan.nextInt();
        int suma = 0;

        for (int i = 1; i < numero; i++) {
            if (numero % i == 0) {
                suma += i;
            }
        }
        if (suma == numero) {
                System.out.print("Es un número perfecto");
            }else{
                System.out.print("No es un número perfecto");
        }

        scan.close();
    }
}
