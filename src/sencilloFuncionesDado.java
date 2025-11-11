import java.util.Random;
import java.util.Scanner;

public class SencilloFuncionesDado {
    public static int lanzarDado() {
        Random dadoAleatorio = new Random();
        int resultado = dadoAleatorio.nextInt(1, 7);
        return resultado;
    }

    public static void main(String[] args) {
        Scanner numeroPartidas = new Scanner(System.in);
        System.out.println("Cuántas veces quieres tirar el dado?");
        int numeroTiradas = numeroPartidas.nextInt();

        for (int dado = 1; dado <= numeroTiradas; dado++) {
            int valor = lanzarDado();
            System.out.println("En la " + dado + "º tirada" + " ha salido el número " + valor);
        }
    }
}