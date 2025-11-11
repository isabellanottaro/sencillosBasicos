import java.util.Scanner;

public class funcionesSencilloCalculadora {

    public static int sumar(int digito1, int digito2) {
        int resultadoSuma = digito1 + digito2;
        return resultadoSuma;
    }

    public static int resta(int digito1, int digito2) {
        int resultadoResta = digito1 - digito2;
        return resultadoResta;
    }

    public static int multiplicacion(int digito1, int digito2) {
        int resultadoMultiplicacion = digito1 * digito2;
        return resultadoMultiplicacion;
    }

    public static int division(int digito1, int digito2) {
        int resultadoDivision = digito1 / digito2;
        return resultadoDivision;
    }

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce tu primer dígito.");
        int digito1 = lector.nextInt();
        Scanner lector2 = new Scanner(System.in);
        System.out.println("Introduce tu segundo dígito.");
        int digito2 = lector2.nextInt();
        Scanner lector3 = new Scanner(System.in);
        System.out.println("Que operación quieres hacer?");
        System.out.println("Dispones de; +, -, * y / ");
        String operacion = lector3.nextLine();

        if (operacion.equals("+")) {
            int resultadoSuma = sumar(digito1, digito2);
            System.out.println(" Tu resultado es " + resultadoSuma);
        } else if (operacion.equals("-")) {
            int resultadoResta = resta(digito1, digito2);
            System.out.println(" Tu resultado es " + resultadoResta);
        } else if (operacion.equals("*")) {
            int resultadoMultiplicacion = multiplicacion(digito1, digito2);
            System.out.println(" Tu resultado es " + resultadoMultiplicacion);
        } else if (operacion.equals("/")) {
            int resultadoDivision = division(digito1, digito2);
            System.out.println(" Tu resultado es " + resultadoDivision);
        }

    }
}