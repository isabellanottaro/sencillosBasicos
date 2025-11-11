import java.util.Scanner;

public class ejercicioSencilloBatallaPkmn {


    public static void main(String[] args) {

        //Batalla pokémon simplificada
        //
        //Pide al usuario los puntos de vida (HP) de su Pokémon y los del rival.
        //Mientras ambos tengan vida (while), resta daño en cada turno y muestra el resultado. no tienes que elegir tipo de ataque; simplemente, resta un daño concreto que has guardado en una variable previamente.
        //Usa condicionales para determinar quién gana: "Tu Pokémon ha ganado!" o "Has perdido...".

        Scanner vidaPokemon = new Scanner(System.in);
        System.out.println("Ingrese el número de puntos de vida de su Pokemon ");

        int hpPokemonJugador;
        int hpPokemonRival;

        System.out.println("¿Cuanta vida tiene tu pokemon? ");
        hpPokemonJugador = vidaPokemon.nextInt();
        System.out.println("¿Cuanta vida tiene tu rival? ");
        hpPokemonRival = vidaPokemon.nextInt();

        int puntosDanhoPorAtaque = 10;

        boolean esTurnoJugador = true;
        while (hpPokemonJugador > 0 && hpPokemonRival > 0) {
            if (esTurnoJugador) {
                System.out.println("El jugador ataca y hace " + puntosDanhoPorAtaque + " de daño ");
                hpPokemonRival = hpPokemonRival - puntosDanhoPorAtaque;
                if (hpPokemonRival <= 0) {
                    hpPokemonRival = 0;
                }
                System.out.println("Al Rival le quedan " + hpPokemonRival + " puntos de vida. ");
            } else {
                System.out.println(" El rival ataca y hace " + puntosDanhoPorAtaque + " de daño ");
                hpPokemonJugador = hpPokemonJugador - puntosDanhoPorAtaque;
                if (hpPokemonJugador <= 0) {
                    hpPokemonJugador = 0;
                    System.out.println("Al jugador le quedan " + hpPokemonJugador + " puntos de vida ");
                }
                esTurnoJugador = !esTurnoJugador;
            }
        }
        if (hpPokemonJugador <= 0) {
            System.out.println(" El jugador ha ganado ");
        } else {
            System.out.println(" El jugador ha perdido ");
        }


    }

}
