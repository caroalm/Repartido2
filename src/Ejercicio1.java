import java.util.Scanner;

public class Ejercicio1{

    public static void main (String[] args){

        Scanner leer = new Scanner(System.in);

        System.out.println("Ingrese un número: ");
        int numero = leer.nextInt();

        if (numero > 0) {
            System.out.println("El número es positivo");
        }else
            if(numero <0){
            System.out.println("El número es negativo");
        }
            else{
            System.out.println("El número es neutro(0)");
        }


    }
}
