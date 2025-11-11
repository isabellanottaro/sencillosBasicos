import java.util.Scanner;
import java.util.Random;

public class ejercicioBasicoCaraCruz {
    public static void main(String[] args) {
        Scanner lector=new Scanner(System.in);
        System.out.println(" ¿Cuántas veces quieres tirar la moneda? ");
        int tiradas= lector.nextInt();
        Random miGeneradorAleatorio= new Random();
        int numeroVecesHaSalidoCara=0;
        int numeroVecesHaSalidoCruz=0;


        for (int tiradaActual = 1; tiradaActual<tiradas; tiradaActual++) {
            boolean haSalidoCara= miGeneradorAleatorio.nextBoolean();
            if (haSalidoCara) {
                numeroVecesHaSalidoCara++;
                System.out.println( " La tirada " + tiradaActual + " ha salido cara ");
            }
            else if (!haSalidoCara) {
                numeroVecesHaSalidoCruz++;
                System.out.println( " La tirada " + tiradaActual + " ha salido cruz. ");

            }

        }
        System.out.println( " Ha salido cara " + numeroVecesHaSalidoCara + " Y ha salido cruz " + numeroVecesHaSalidoCruz + " veces.");
    }
}
