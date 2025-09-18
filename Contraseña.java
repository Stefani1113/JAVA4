import java.util.Random;

public class Contraseña{
    public static void main(String[] args) {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                    + "abcdefghijklmnopqrstuvwxyz"
                    + "0123456789"
                    + "!@#$%&*?";

        int longitud = 8; 
        StringBuilder password = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < longitud; i++) {
            int index = random.nextInt(caracteres.length()); 
            char c = caracteres.charAt(index); 
            password.append(c);
        }

        System.out.println("Contraseña generada: " + password.toString());
    }
}
