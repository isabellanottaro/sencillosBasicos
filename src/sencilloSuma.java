import java.util.Scanner;

public class ejercicioSencilloSuma {


    public static int suma(int operando1, int operando2) {
        int resultado = operando1 + operando2;
        return resultado;
    }

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int numero1;
        int numero2;
        System.out.println(" Introduce el primer numero a sumar: ");
        numero1 = lector.nextInt();
        System.out.println(" Introduce el segundo número a sumar: ");
        numero2 = lector.nextInt();

        int resultadoDeMiSuma = suma(numero1, numero2);

        System.out.println("La suma de " + numero1 + " + " + numero2 + " es = " + resultadoDeMiSuma);
    }
}


