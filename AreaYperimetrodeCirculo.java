import java.util.Scanner;
public class AreaYperimetrodeCirculo {

    //Funcion para calcular el Area del circulo
    public static double calcularArea(double radio) {
        return Math.PI * Math.pow(radio, 2);
    }
    //Funcion para calcular el Perimetro del circulo
    public static double calcularPerimetro(double radio) {
        return 2 * Math.PI * radio;
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //Solicitar al usuario el radio del círculo
        System.out.print("Ingrese el radio del círculo: ");
        double radio = entrada.nextDouble();
        //Llamar a las funciones para calcular el área y el perímetro
        double area = calcularArea(radio);
        double perimetro = calcularPerimetro(radio);
        //Mostrar los resultados
        System.out.printf("El área del círculo es: %.2f\n", area);
        System.out.printf("El perímetro del círculo es: %.2f\n", perimetro);
        entrada.close();
    }
}