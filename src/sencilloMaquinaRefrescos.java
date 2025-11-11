import java.util.Scanner;

public class ejercicioSencilloMaquinaRefrescos {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println( " Introduce precio del refresco ");
        double costorefresco = lector.nextDouble();
        System.out.println( "¿De cuánto dinero dispones?");
        double saldo = lector.nextDouble();

        while (saldo >= costorefresco) {
            System.out.println( " Estás comprando un refresco por " + costorefresco);
            saldo = saldo - costorefresco;
            System.out.println( " Te quedan " + saldo + " monedas ");
            System.out.println( " Cuánto cuesta el siguiente refresco? ");
            costorefresco=  lector.nextDouble();
        }
        System.out.println(" No te llegan las monedas para comprar más refrescos.");



    }

}
