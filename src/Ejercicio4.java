import java.util.Scanner;
public class Ejercicio4 {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        System.out.println("Ingrese el primer numero: ");
        int num1 = leer.nextInt();

        System.out.println("Ingrese el segundo numero: ");
        int num2 = leer.nextInt();

        System.out.println("Ingrese el tercer numero: ");
        int num3 = leer.nextInt();

        int mayor;
        if (num1 >= num2 && num1 >= num3){
            mayor = num1;
        } else if (num2 >= num1 && num2 >= num3){
            mayor = num2;
        }else {
            mayor = num3;
        }
        System.out.println("El numero mayor es: " + mayor);


    }
}

