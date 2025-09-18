import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = scan.nextInt();
        int digitos = 0;

        if( numero > 0){
            while (numero >0) {
                numero = numero / 10;
                digitos++;
            }
        }
        System.out.println("El número tiene " + digitos + " digitos ");

        scan.close();
    }
}
