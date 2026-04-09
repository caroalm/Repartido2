import java.util.Scanner;
public class Ejercicio9 {

    public static void main(String [] args){

        Scanner leer = new Scanner(System.in);

        String contrasena;

        do {
            System.out.println("Ingrese la contraseña: ");
            contrasena = leer.nextLine();
        } while (!contrasena.equals("java123"));
        System.out.println("La contrasena es correcta");


    }

}
