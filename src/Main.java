import java.util.Scanner;
import java.util.Locale;

public class Main {
    static Scanner teclado = new Scanner(System.in).useLocale(Locale.US);   // definimos la entrada del usuario para que escriba
    static String nombre = "Ian Morales";
    static String tipoCuenta = "Corriente";
    static double saldo = 1599.99; // Saldo inicial ficticio

    public static void mostrarSaldo() {
         System.out.println("*******************************");
         System.out.println("Saldo actualizado: $" + saldo);        //Mostramos la variable saldo
         System.out.println("*******************************");
    }

    public static void retirarPlata() {
        System.out.println("Cuanta plata desea retirar?");
        double valorARetirar = teclado.nextDouble();    //Guardamos en la variable el valor del usuario

        if (valorARetirar > saldo) {
            System.out.println("Saldo insuficiente");   //Protejemos que no quiera retirar mas de lo que tiene
        } else {
            saldo -= valorARetirar;
            System.out.println("Retirado con éxito");
        }
    }

    public static void depositarPlata() {
        System.out.println("Ingrese la cantidad a depositar");
        double valorADepositar = teclado.nextDouble();      //Guardamos en la variable el valor del usuario

        saldo += valorADepositar;   //Sumamos el valor depositado
        System.out.println("Saldo depositado con éxito");
    }


    public static void main(String[] args) {
        int opcion = 0;

        System.out.println("******************************************");
        System.out.println("\nNombre del cliente: " + nombre);
        System.out.println("Tipo de cuenta: " + tipoCuenta);
        System.out.println("Saldo disponible: " + saldo + "$");
        System.out.println("\n******************************************");

        String menu = """
                ** Escriba el número de la opción deseada **
                1 - Consultar saldo
                2 - Retirar
                3 - Depositar
                4 - Salir
                """;

        while (opcion != 4) {       //Cuando el usuario seleccione la opcion 4, corta el while.
            System.out.println(menu);
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    mostrarSaldo();
                    break;
                case 2:
                    retirarPlata();
                    break;
                case 3:
                    depositarPlata();
                    break;
                case 4:
                    System.out.println("Finalizando el programa. Muchas gracias.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}