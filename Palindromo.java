import java.util.Scanner;
public class Palindromo {
    //Funcion para verificar si una palabra es un palíndromo
    public static boolean esPalindromo(String texto) {
        //Convertir a minúsculas y eliminar espacios
        texto = texto.toLowerCase().replaceAll("\\s+", "");
        //Invertir la cadena
        String invertido = "";
        for (int i = texto.length() - 1; i >= 0; i--) {
            invertido += texto.charAt(i);
        }
        //Comparar cadenas
        return texto.equals(invertido); 
    }
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);
        //Solicitar al usuario que ingrese una palabra o frase
        System.out.println("Ingresa una palabra o frase:");
        String texto = entrada.nextLine();
        //Llamar a la función para verificar si es un palíndromo
        if (esPalindromo(texto)) {
            System.out.println("La palabra o frase es un palíndromo.");
        } else {
            System.out.println("La palabra o frase no es un palíndromo.");
        }
        entrada.close();
    }
}
