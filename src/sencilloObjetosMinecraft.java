public class sencilloObjetosMinecraft {
    public static void main(String[] args) {
        String[] array = new String[5];
        array[0] = "espada";
        array[1] = "pico";
        array[2] = "manzana dorada ";
        array[3] = "bloques de piedra";
        array[4] = "antorchas ";

        for (int i = 0; i < array.length; i++) {
            System.out.println("Tienes un " + array[i]);
        }

    }
}
//Crea un array de Strings con los objetos del inventario de un jugador - tiene que tener 5 objetos - (por ejemplo: "espada", "pico", "manzana dorada", "bloques de piedra", "antorchas").
//Usa un bucle for para imprimir:
//"Tienes en tu inventario: [objeto]".
//Luego muestra cuántos objetos tiene el jugador.