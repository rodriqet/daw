package es.rodri.proqect;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * Clase principal del juego Wordle.
 *
 * Proporciona el main, que controla el juego, para que el usuario pueda jugar.
 *
 *
 * @author Rodrigo Cuesta
 * @version 1.0
 * @since 2025-11-19
 */
public class WordleGame {


    /**
     *
     * Función main del juego Wordle que se encarga de organizar la lógica y la vista del juego
     * para que el usuario pueda jugar al juego de manera fluida e interactiva.
     *
     *
     * @param args Argumentos pasados por línea de comandos (no usados aquí).
     * */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> diccionario = DictionaryUtils.cargarDiccionario();
        ArrayList<String> intentos = new ArrayList<>();
        String palabraSecreta = DictionaryUtils.seleccionarPalabraAleatoria(diccionario);
        String intentoActual;

        do{
            System.out.println("Introduce una palabra de "+ palabraSecreta.length() +" letras:");
            ConsoleUtils.dibujarTeclado(intentos, palabraSecreta);
            intentoActual = teclado.nextLine().toLowerCase();

            if(WordleUtils.validarLongitud(intentoActual, palabraSecreta.length()) && !WordleUtils.esPalabraRepetida(intentoActual, intentos) && DictionaryUtils.esPalabraValida(intentoActual, diccionario)){
                intentos.add(intentoActual);
                System.out.println("Intento "+ intentos.size() + " de 6:");
                ConsoleUtils.dibujarFila(intentoActual, palabraSecreta);
                if(WordleUtils.esGanador(palabraSecreta, intentoActual)){
                    System.out.println("¡Has ganado!");
                } else if(intentos.size() >= 6){
                    System.out.println("Game Over, la palabra era: " + palabraSecreta);
                }
            }
            else{
                System.out.println("Palabra no válida. Inténtalo de nuevo.");
            }

        } while(!WordleUtils.esGanador(palabraSecreta, intentoActual) && intentos.size() < 6);
    }


}