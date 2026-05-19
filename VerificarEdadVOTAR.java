import java.util.Scanner;
public class VerificarEdadVOTAR {
    //Funcion para verificar si una persona es elegible para votar
    public static boolean esElegibleParaVotar(int edad) {
        
         if (edad >= 18) {
            return true;
        } else {
            return false;
        }
    }
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);
        //Solicitar al usuario que ingrese su edad
        System.out.println("Ingresa tu edad:");
        int edad = entrada.nextInt();

            //Llamar a la función para verificar la elegibilidad para votar
            boolean resultado = esElegibleParaVotar(edad);
            //Mostrar el resultado de la verificación
            if (resultado) {
                System.out.println("Eres elegible para votar.");
            } else {
                System.out.println("No eres elegible para votar.");
            }


            //Verificar elegibilidad para votar
            if (esElegibleParaVotar(edad)) {
                System.out.println("Eres elegible para votar.");
            } else {
                System.out.println("No eres elegible para votar.");
            }
            entrada.close();


    }
}
