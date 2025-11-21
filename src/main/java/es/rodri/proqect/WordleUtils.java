package es.rodri.proqect;

import java.util.ArrayList;
import java.util.Objects;

/**
 *
 * Clase con utilidades de la lógica del juego.
 *
 * Proporciona métodos estáticos para la utilización de ellos en la lógica del programa.
 *
 *
 * @author Rodrigo Cuesta
 * @version 1.0
 * @since 2025-11-19
 */
public class WordleUtils {

    /**
     *
     * Función validarLongitud que comprueba si la palabra introducida por el usuario es de la longitud correcta.
     *
     *
     *
     * @param palabra Palabra introducida por el usuario.
     * @param longitudEsperada Longitud que debe tener la palabra introducida por el usuario.
     * @return true si la longitud es correcta, false en caso contrario.
     * */
    public static boolean validarLongitud(String palabra, int longitudEsperada){
        return palabra.length() == longitudEsperada;
    }

    /**
     *
     * Función esPalabraRepetida que comprueba si la palabra introducida por el usuario ya ha sido introducida anteriormente.
     *
     *
     *
     * @param palabra Palabra introducida por el usuario.
     * @param intentos Array de todos los intentos válidos introducidos por el usuario.
     * @return true si la palabra ya ha sido introducida, false en caso contrario.
     * */
    public static boolean esPalabraRepetida(String palabra, ArrayList<String> intentos){
        return intentos.contains(palabra);
    }

    /**
     *
     * Función esGanador que comprueba si el usuario ha adivinado la palabra secreta.
     *
     *
     *
     * @param palabraSecreta La palabra secreta a adivinar por el usuario.
     * @param intento La palabra intento introducida por el usuario.
     * @return true si el usuario ha adivinado la palabra secreta, false en caso contrario.
     * */
    public static boolean esGanador(String palabraSecreta, String intento){
        return Objects.equals(palabraSecreta, intento);
    }




}
