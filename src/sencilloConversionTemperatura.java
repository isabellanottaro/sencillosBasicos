import java.util.Scanner;

public class ejercicioSencilloConversionTemperatura {

    public static double celsiusAFahrenheit(double gradosAConvertir){
        double fahrenheit= (gradosAConvertir*9/5)+32;
        return fahrenheit;


    }
    public static void main (String [] args) {
        Scanner lector= new Scanner (System.in);
        System.out.println("Cuántos grados quieres convertir? ");
        for (int grados=0;grados<=10;grados=grados+2){
            System.out.println( " Tus " + grados + " grados celsius, son " + celsiusAFahrenheit(grados) + " grados fahrenheit");
        }
        //double celsius= lector.nextInt();
        // double resultado = celsiusAFahrenheit(celsius);






    }
}
