package es.rodri.proqect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

/**
 *
 * Clase con utilidades de la consola, parte de la vista(lo que ve el usuario).
 *
 * Proporciona métodos estáticos para printear el intento actual y el teclado.
 *
 *
 * @author Rodrigo Cuesta
 * @version 1.0
 * @since 2025-11-19
 */
public class ConsoleUtils {

    /**
     *
     * Función dibujarFila que escribe en consola el intento actual del usuario
     * con formato y con los colores correspondientes.
     *
     *
     *
     * @param intento La palabra intento introducida por el usuario.
     * @param palabraSecreta La palabra secreta a adivinar por el usuario.
     * */
    public static void dibujarFila(String intento, String palabraSecreta){
        int formato = palabraSecreta.length();
        String color = "";
        String palabraSecretaCopia = palabraSecreta;

        System.out.print("╔");
        for(int i = 1; i < formato; i++){
            System.out.print("═".repeat(3) + "╦");
        }
        System.out.println("═".repeat(3) + "╗");

        for(int i = 0; i < formato; i++){
            int recorte = palabraSecretaCopia.indexOf(intento.charAt(i));
            if(intento.charAt(i) == palabraSecreta.charAt(i)){
                color = "\033[42m";
                palabraSecretaCopia = palabraSecretaCopia.substring(0, recorte) + palabraSecretaCopia.substring(recorte + 1);
                palabraSecretaCopia = palabraSecretaCopia + " ";
            } else if (palabraSecretaCopia.contains(String.valueOf(intento.charAt(i)))) {
                color = "\033[43m";
                palabraSecretaCopia = palabraSecretaCopia.substring(0, recorte) + palabraSecretaCopia.substring(recorte + 1);
                palabraSecretaCopia = palabraSecretaCopia + " ";
            } else {
                color = "\033[47m";
            }
            System.out.print("║ " + color + intento.charAt(i) + "\033[0m" + " ");
        }
        System.out.println("║");

        System.out.print("╚");
        for(int i = 1; i < formato; i++){
            System.out.print("═".repeat(3) + "╩");
        }
        System.out.println("═".repeat(3) + "╝");
    }

    /**
     *
     * Función dibujarTeclado que escribe en consola el teclado con los colores correspondientes.
     *
     *
     *
     * @param intentos Array de todos los intentos válidos introducidos por el usuario.
     * @param palabraSecreta La palabra secreta a adivinar por el usuario.
     * */
    public static void dibujarTeclado(ArrayList<String> intentos, String palabraSecreta){
        ArrayList<String> abecedario = new ArrayList<>(Arrays.asList(
                "Q","W","E","R","T","Y","U","I","O","P","A","S","D","F",
                "G","H","J","K","L","Ñ","Z","X","C","V","B","N","M"
        ));
        ArrayList<String> color = new ArrayList<>(Collections.nCopies(27, ""));
        char letra;
        int posicion;

        for (String intento : intentos) {
            for (int i = 0; i < intento.length(); i++) {
                letra = intento.charAt(i);
                posicion = abecedario.indexOf(String.valueOf(letra).toUpperCase());
                if (letra == palabraSecreta.charAt(i)) {
                    color.set(posicion, "\033[42m");
                } else if (palabraSecreta.contains(String.valueOf(letra)) && !Objects.equals(color.get(posicion), "\033[42m")){
                    color.set(posicion, "\033[43m");
                } else if (!Objects.equals(color.get(posicion), "\033[42m") && !Objects.equals(color.get(posicion), "\033[43m")) {
                    color.set(posicion, "\033[47m");
                }
            }
        }


        System.out.println("*".repeat(41));
        for(int i = 0; i < abecedario.size(); i++) {
            System.out.print("* " + color.get(i) + abecedario.get(i) + "\033[0m" + " ");

            if ((i + 1) % 10 == 0 && i != 0) {
                System.out.println("*");
            } else if (i == 26) {
                System.out.println("*" + " ".repeat(11) + "*");
            }
        }
        System.out.println("*".repeat(41));
    }


}
