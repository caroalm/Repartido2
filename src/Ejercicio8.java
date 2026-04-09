import java.util.Scanner;
public class Ejercicio8 {

    public static void main(String[] args){

        Scanner leer = new Scanner(System.in);

        System.out.println("¿Cuántos números positivos quiere sumar?: ");
        int cantidad = leer.nextInt();
        int contador = 0;
        int suma = 0;

        while (contador < cantidad) {
            System.out.println("Ingrese un número positivo: ");
            int numero = leer.nextInt();

            suma = suma + numero;
            contador++;
        }
        System.out.println("La suma total es: " + suma);


    }

}
