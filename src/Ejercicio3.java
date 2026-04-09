import java.util.Scanner;
public class Ejercicio3 {


    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        System.out.println("Ingrese un número entre 0 y 999: ");
        int numero = leer.nextInt();

        if (numero >= 0 && numero <= 9) {
            System.out.println("El número tiene 1 cifra");
        } else if (numero >= 10 && numero <= 99) {
            System.out.println("El número tiene 2 cifras");
        } else if (numero >= 100 && numero <= 999) {
            System.out.println("El número tiene 3 cifras");
        } else {
            System.out.println("El número ingresado no se encuentra dentro del rango permitido");
        }
    }
}


