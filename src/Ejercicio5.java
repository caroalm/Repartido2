import java.util.Scanner;
public class Ejercicio5 {

    public static void main(String[] args){

        Scanner leer = new Scanner(System.in);

        System.out.println("Ingrese su peso: ");
        double peso = leer.nextDouble();

        System.out.println("Ingrese su altura: ");
        double altura = leer.nextDouble();

        double IMC = peso / altura * altura;

        System.out.println("Su IMC es: " + IMC);

        if (IMC < 18.5){
            System.out.println("Su Estado es: Bajo peso");

        } else if(IMC >= 18.5 && IMC < 25){
            System.out.println("Su Estado es: Peso Normal");
        } else if(IMC >= 25 && IMC < 30){
            System.out.println("Su Estado es: Sobrepeso");
        } else{
            System.out.println("Su Estado es: Obesidad");
        }




    }
}
