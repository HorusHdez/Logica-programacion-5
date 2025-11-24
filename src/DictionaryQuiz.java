import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;



public class DictionaryQuiz {

    // Número de preguntas que el quiz hará (según la especificación: 5)
    private static final int NUMBER_OF_QUESTIONS = 5;

    public static void main(String[] args) {
        // Crear el diccionario (HashMap)
        Map<String, String> miniDictionary = createDictionary();

        // Seleccionar aleatoriamente 5 palabras en español
        List<String> selectedWords = selectRandomWords(miniDictionary, NUMBER_OF_QUESTIONS);

        // Ejecutar el quiz: pedir traducciones y contar aciertos/errores
        runQuiz(miniDictionary, selectedWords);
    }

    /**Crea y devuelve un HashMap con al menos 20 pares Español -> Inglés.*/
    private static Map<String, String> createDictionary() {
        Map<String, String> dictionary = new HashMap<>();

        dictionary.put("hola", "hello");
        dictionary.put("adiós", "goodbye");
        dictionary.put("por favor", "please");
        dictionary.put("gracias", "thank you");
        dictionary.put("lo siento", "sorry");
        dictionary.put("sí", "yes");
        dictionary.put("no", "no");
        dictionary.put("perro", "dog");
        dictionary.put("gato", "cat");
        dictionary.put("casa", "house");
        dictionary.put("coche", "car");
        dictionary.put("agua", "water");
        dictionary.put("comida", "food");
        dictionary.put("libro", "book");
        dictionary.put("escuela", "school");
        dictionary.put("amigo", "friend");
        dictionary.put("familia", "family");
        dictionary.put("trabajo", "work");
        dictionary.put("ciudad", "city");
        dictionary.put("calle", "street");
        dictionary.put("noche", "night");
        dictionary.put("día", "day");
        dictionary.put("madre", "mother");
        dictionary.put("padre", "father");


        return dictionary;
    }

    /**Selecciona 'n' palabras distintas aleatoriamente del diccionario y devuelve la lista de claves seleccionadas.
     * @param dictionary el HashMap con pares español->inglés
     * @param n cantidad de palabras a seleccionar
     * @return lista de palabras en español (sin repetir) seleccionadas
     */
    private static List<String> selectRandomWords(Map<String, String> dictionary, int n) {
        // Convertir las claves del diccionario a una lista
        List<String> spanishWords = new ArrayList<>(dictionary.keySet());

        // Barajar la lista para obtener un orden aleatorio
        Collections.shuffle(spanishWords, new Random());

        // Tomar los primeros 'n' elementos (aseguramos que n no sea mayor que el tamaño)
        if (n > spanishWords.size()) {
            n = spanishWords.size();
        }

        // Sublista con las n primeras palabras
        return new ArrayList<>(spanishWords.subList(0, n));
    }

    /***
     * @param dictionary el HashMap con pares español->inglés
     * @param selectedWords lista de palabras en español seleccionadas para el quiz
     */
    private static void runQuiz(Map<String, String> dictionary, List<String> selectedWords) {
        Scanner scanner = new Scanner(System.in);
        int correctCount = 0;
        int incorrectCount = 0;

        System.out.println("=== Quiz: Traduce las siguientes palabras del español al inglés ===");
        System.out.println("(Escribe la traducción y presiona Enter)");
        System.out.println();

        // Recorrer cada palabra seleccionada
        for (int i = 0; i < selectedWords.size(); i++) {
            String spanish = selectedWords.get(i);
            String correctEnglish = dictionary.get(spanish);

            // Mostrar la palabra al usuario (numerada)
            System.out.printf("Pregunta %d/%d - '%s': ", i + 1, selectedWords.size(), spanish);

            // Leer la respuesta del usuario
            String userAnswer = scanner.nextLine().trim();

            // Comparar respuestas de forma case-insensitive y sin considerar espacios al inicio/final
            if (userAnswer.equalsIgnoreCase(correctEnglish)) {
                System.out.println("  -> Correcto!");
                correctCount++;
            } else {
                System.out.printf("  -> Incorrecto. Respuesta correcta: '%s'%n", correctEnglish);
                incorrectCount++;
            }
        }


        System.out.println();
        System.out.println("=== Resultado final ===");
        System.out.printf("Respuestas correctas  : %d%n", correctCount);
        System.out.printf("Respuestas incorrectas: %d%n", incorrectCount);


        scanner.close();
    }
}
