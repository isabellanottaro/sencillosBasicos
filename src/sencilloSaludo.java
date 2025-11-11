import java.util.Scanner;

public class ejercicioSaludo {
    public static void saludar(String nombreEntrada) {
        System.out.println("Bienvenid@ " + nombreEntrada);
    }

    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);
        System.out.println(" ¿Cual es tu nombre? ");
        String nombre = lector.nextLine();
        saludar(nombre);


        //Saludo personalizado

        //Crea una función estática llamada saludar() que reciba un nombre como parámetro (String)
        //y muestre por pantalla:
        //"¡Hola, [nombre]! Bienvenido al servidor de programación."
        // Desde main, pide el nombre por teclado y llama a la función.


    }
}
