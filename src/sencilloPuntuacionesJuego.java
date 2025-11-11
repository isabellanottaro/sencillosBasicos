public class sencilloPuntuacionesJuego {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50, 60};
        int suma = 0;

        for (int i = 0; i < array.length; i++) {
            suma = suma + array[i];
            System.out.println("Tus puntos son los siguientes: " + suma);
        }


        // Puntuaciones de juego
        // Crea un array con las puntuaciones de 6 partidas (valores enteros).
        // Recorre el array para calcular:
        // Puntuación total.
        // Media de puntos por partida.
        // Mayor puntuación conseguida.
        // Muestra todo con mensajes tipo:
        // "Tu récord fue de 2380 puntos en una partida."
    }
}
