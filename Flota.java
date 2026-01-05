import java.util.Scanner;

public class Flota {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String[][] tablero = crearTableroConBarcos();
        imprimirTablero(tablero);

        String[][] tableroJuego = crearTablero();

        int intentos = 50;
        for (int i = 0; i < intentos; i++) {
            System.out.println("Fila a la que dispara:");
            int filaDisparo = sc.nextInt();
            System.out.println("Col a la que dispara");
            int colDisparo = sc.nextInt();

            if (tablero[filaDisparo][colDisparo] == "-") {
                tableroJuego[filaDisparo][colDisparo] = "A";
                System.out.println("¡AGUA!");
            } else {
                tableroJuego[filaDisparo][colDisparo] = "X";
                System.out.println("¡TOCADO!");
            }

            imprimirTablero(tableroJuego);
            intentos--;
            System.out.println("Quedan " + intentos + " intentos");
        }

        sc.close();
    }

    static String[][] crearTableroConBarcos() {
        String[][] tablero = crearTablero();

        colocarBarco(tablero, 5, "P", Orientacion.VERTICAL);
        colocarBarco(tablero, 4, "Z", Orientacion.HORIZONTAL);
        colocarBarco(tablero, 3, "B", Orientacion.HORIZONTAL);
        colocarBarco(tablero, 1, "L", Orientacion.HORIZONTAL);

        return tablero;
    }

    enum Orientacion {
        HORIZONTAL, VERTICAL
    }

    static String[][] colocarBarco(String[][] tablero, int tamaño, String simbolo, Orientacion orientacion) {
        boolean colocado = false;
        while (!colocado) {
            int filaRandom = generarNumero(10);
            int colRandom = generarNumero(10);

            // Ajustar inicio según tamaño y orientación
            if (orientacion == Orientacion.HORIZONTAL && colRandom + tamaño > 10) {
                colRandom = 10 - tamaño;
            }
            if (orientacion == Orientacion.VERTICAL && filaRandom + tamaño > 10) {
                filaRandom = 10 - tamaño;
            }

            // Verificar que las casillas estén libres
            boolean libre = true;
            for (int i = 0; i < tamaño; i++) {
                if (orientacion == Orientacion.HORIZONTAL) {
                    if (!tablero[filaRandom][colRandom + i].equals("-")) {
                        libre = false;
                        break;
                    }
                } else {
                    if (!tablero[filaRandom + i][colRandom].equals("-")) {
                        libre = false;
                        break;
                    }
                }
            }

            // Colocar el barco si está libre
            if (libre) {
                for (int i = 0; i < tamaño; i++) {
                    if (orientacion == Orientacion.HORIZONTAL) {
                        tablero[filaRandom][colRandom + i] = simbolo;
                    } else {
                        tablero[filaRandom + i][colRandom] = simbolo;
                    }
                }
                colocado = true;
            }
        }
        return tablero;
    }

    static int generarNumero(int max) {
        return (int) (Math.random() * max);
    }

    /**
     * inserta portaaviones (P) -> 5 casillas verticales consecutivas
     * 
     * @param tablero
     * @return
     */
    static String[][] insertarPortaAviones(String[][] tablero) {
        // Vertical 5 casillas, la fila de inicio puede ir de 0 a 5
        int filaRandom = generarNumero(6);
        int colRandom = generarNumero(10);

        for (int i = 0; i < 5; i++) {
            tablero[filaRandom + i][colRandom] = "P";
        }

        return tablero;
    }

    /**
     * inserta acorazado (Z) -> 4 casillas horizontales consecutivas
     * 
     * @param tablero
     * @return
     */
    static String[][] insertarAcorazado(String[][] tablero) {
        int filaRandom = generarNumero(10);

        // Horizontal 4 casillas, la columna de inicio puede ir de 0 a 6
        int colRandom = generarNumero(7);

        for (int i = 0; i < 4; i++) {
            tablero[filaRandom][colRandom + i] = "B";
        }

        return tablero;
    }

    /**
     * inserta buque (B) -> 3 casillas horizontales consecutivas
     * 
     * @param tablero
     * @return
     */
    static String[][] insertarBuque(String[][] tablero) {
        int filaRandom = generarNumero(10);

        // Horizontal de 3 casillas, la columna de inicio puede ir de 0 a 7
        int colRandom = generarNumero(8);

        for (int i = 0; i < 3; i++) {
            tablero[filaRandom][colRandom + i] = "B";
        }

        return tablero;
    }

    /**
     * Inserta lancha (L) -> 1 casilla del tablero
     * 
     * @param tablero
     * @return
     */
    static String[][] insertarLancha(String[][] tablero) {
        int filaRandom = (int) (Math.random() * 10);
        int colRandom = (int) (Math.random() * 10);

        tablero[filaRandom][colRandom] = "L";

        return tablero;
    }

    static String[][] crearTablero() {
        String[][] tablero = new String[10][10];

        for (int fila = 0; fila < 10; fila++) {
            for (int col = 0; col < 10; col++) {
                tablero[fila][col] = "-";
            }
        }

        return tablero;
    }

    static void imprimirTablero(String[][] tablero) {
        // Imprimir encabezado de columnas
        System.out.print("  ");
        for (int col = 0; col < tablero[0].length; col++) {
            System.out.print(col + " ");
        }
        System.out.println();

        // Imprimir filas con letras
        char letraFila = 'A';
        for (int fila = 0; fila < tablero.length; fila++) {
            System.out.print(letraFila + " ");
            for (int col = 0; col < tablero[fila].length; col++) {
                System.out.print(tablero[fila][col] + " ");
            }
            System.out.println();
            letraFila++;
        }
    }
}
