package es.rodri.proqect;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 *
 * Clase con utilidades de la lógica relacionada con el diccionario del juego.
 *
 * Proporciona métodos estáticos para utilizar el fichero diccionario
 * y para hacer métodos relacionados con él.
 *
 *
 * @author Rodrigo Cuesta
 * @version 1.0
 * @since 2025-11-19
 */
public class DictionaryUtils {

    /**
     *
     * Función cargarDiccionario que carga el diccionario desde un fichero de texto.
     *
     *
     *
     * @return ArrayList de todas las palabras del diccionario.
     * */
    public static ArrayList<String> cargarDiccionario(){
        ArrayList<String> diccionario = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Rodri\\IdeaProjects\\WordleGame\\src\\main\\java\\es\\rodri\\proqect\\diccionario"));
            String linea;
            while ((linea = br.readLine()) != null) {
                diccionario.add(linea);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return diccionario;
    }

    /**
     *
     * Función esPalabraValida que comprueba si la palabra introducida por el usuario está en el diccionario.
     *
     *
     *
     * @param palabra Palabra introducida por el usuario.
     * @param diccionario ArrayList de todas las palabras del diccionario.
     * @return true si la palabra está en el diccionario, false en caso contrario.
     * */
    public static boolean esPalabraValida(String palabra, ArrayList<String> diccionario){
        return diccionario.contains(palabra);
    }

    /**
     *
     * Función esPalabraValida que comprueba si la palabra introducida por el usuario está en el diccionario.
     *
     *
     *
     * @param diccionario ArrayList de todas las palabras del diccionario.
     * @return String con una palabra aleatoria del diccionario.
     * */
    public static String seleccionarPalabraAleatoria(ArrayList<String> diccionario){
        Random random = new Random();
        int index = random.nextInt(diccionario.size());
        return diccionario.get(index);
    }


}
