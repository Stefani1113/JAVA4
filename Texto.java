import java.util.Scanner;

public class Texto {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese una palabra: ");
        String texto  = scan.nextLine();

        int espacio = 0;
        int letra = 0;
        int palabra = 0;

        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (texto.charAt(i) == ' ') {
                espacio++;
            }else if(Character.isLetter(caracter)){
                letra++;
            }
        }

        if (texto.length() > 0) {
            palabra = 1;
            for (int i = 0; i < texto.length(); i++) {
                if (texto.charAt(i) == ' ' && texto.charAt(i + 1) != ' ') {
                    palabra++;
                }
            }
        }

        System.out.println("Cantidad de espacios: " + espacio);
        System.out.println("Cantidad de letras: " + letra);
        System.out.println("Cantidad de palabras: " + palabra);

        scan.close();
    }
}
