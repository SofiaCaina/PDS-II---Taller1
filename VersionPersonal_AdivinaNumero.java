import java.util.Scanner;

public class VersionPersonal_AdivinaNumero {
    
    //Creación de Scanner y variable del número que ingresa el usuario:
    static Scanner sc = new Scanner (System.in);
    static int numU;

    public static void main(String[] args) {

        //Mensaje de bienvenida:
        System.out.println("BIENVENIDO");

        //Inicialización del entero random generado entre 1 Y 10 y asignación de valor:
        int num = (int)(Math.random() * 10) + 1;

        //Ciclo que mientras num != numU el ciclo se repite y se termina solo si son iguales:
        do {
            System.out.println("Ingresa el número que creas que es el generado (SOLO NÚMEROS ENTEROS ENTRE 1 Y 10)");
            numU = sc.nextInt();

            if (numU == num) {
         System.out.println("GANASTE! EL NÚMERO ES: " + num);
         } else {
            System.out.println("INCORRECTO, VUELVE A INTENTARLO.");
    }
        } while (numU != num);

    }
}
