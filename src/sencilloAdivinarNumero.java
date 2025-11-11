import java.util.Random;
import java.util.Scanner;

public class ejercicioSencilloAdivinarNumero {

    public static void main(String[] args) {
        Random aleatorio = new Random();
        int numeroEntrada = aleatorio.nextInt(1, 11);
        Scanner lectorDeTeclado = new Scanner(System.in);

        boolean elUsuarioHaAcertado = false;
        int contador = 0;

        while (!elUsuarioHaAcertado) {
            contador++;
            System.out.println(" Cuál es el siguiente número a probar? ");
            int numeroDelUsuario = lectorDeTeclado.nextInt();
            if (numeroDelUsuario == numeroEntrada) {
                System.out.println(" Has acertado el número! ");
                elUsuarioHaAcertado = true;
            } else {
                if (numeroDelUsuario < numeroEntrada) {
                    System.out.println(" Te has quedado corto. ");
                } else {
                    System.out.println(" Te has pasado. ");
                }
            }

        }
        System.out.println(" Has acabado. ");
        System.out.println(" Has utilizado " + contador + " intentos.");
    }
}
