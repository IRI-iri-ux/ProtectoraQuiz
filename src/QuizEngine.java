import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {

    private QuestionBank bancoPreguntas;
    private ArrayList<GameRecord> historialPartidas;
    private Scanner scanner;

    private static final String MSG_BAJO = "Cachorro novato: Debes volver a la escuela de entrenamiento.";
    private static final String MSG_MEDIO = "Mascota curiosa: Vas por buen camino, sigue practicando.";
    private static final String MSG_ALTO = "Guardián experto: ¡Casi perfecto! Te faltó muy poquito.";
    private static final String MSG_PERFECTO = "¡Líder de la manada! 100% Perfecto.";

    public QuizEngine() {
        this.bancoPreguntas = new QuestionBank();
        this.historialPartidas = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void iniciarQuiz(String nombreUsuario) {
        String categoria = "";
        while (categoria.equals("")) {
            System.out.println("\nElige categoría (1: Como hacer feliz a un perro | 2: Como entrenar a tu gato): ");
            String opcion = scanner.nextLine().trim();
            if (opcion.equals("1")) {
                categoria = "Como hacer feliz a un perro";
            } else if (opcion.equals("2")) {
                categoria = "Como entrenar a tu gato";
            } else {
                System.out.println("Opción no válida. Escribe 1 o 2.");
            }
        }

        int cantidad = 0;
        while (cantidad < 5 || cantidad > 20) {
            System.out.print("¿Cuántas preguntas quieres responder? (5 - 20): ");
            if (scanner.hasNextInt()) {
                cantidad = scanner.nextInt();
                scanner.nextLine();
                if (cantidad < 5 || cantidad > 20) {
                    System.out.println("Deben ser mínimo 5 y máximo 20 preguntas.");
                }
            } else {
                scanner.nextLine();
                System.out.println("Error: Introduce un número válido.");
            }

        }

        Question[] preguntas = bancoPreguntas.obtenerPreguntasAleatorias(categoria, cantidad);
        int correctas = 0;
        int incorrectas = 0;

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println("\nPregunta " + (i + 1) + ": " + preguntas[i].getEnunciado());
            for (Answer opcion : preguntas[i].getOpciones()) {
                System.out.println("  " + opcion.getLetra() + ") " + opcion.getTexto());
            }

            char respuesta = pedirRespuestaValida();
            if (preguntas[i].esOpcionCorrecta(respuesta)) {
                System.out.println("¡Correcta!");
                correctas++;
            } else {
                System.out.println("Incorrecta.");
                incorrectas++;
            }
        }

        double porcentaje = calcularPorcentaje(correctas, preguntas.length);
        System.out.printf("\nAciertos: %d | Fallos: %d | Porcentaje: %.2f%%%n", correctas, incorrectas, porcentaje);
        System.out.println(obtenerMensajeFeedback(porcentaje));

        guardarRegistroPartida(nombreUsuario, correctas, incorrectas);
    }

    private char pedirRespuestaValida() {
        char respuesta = ' ';
        while (respuesta != 'A' && respuesta != 'B' && respuesta != 'C') {
            System.out.print("Tu respuesta (A, B o C): ");
            String entrada = scanner.nextLine().trim().toUpperCase();
            if (entrada.length() == 1) {
                respuesta = entrada.charAt(0);
            }
            if (respuesta != 'A' && respuesta != 'B' && respuesta != 'C') {
                System.out.println("Respuesta no válida. Introduce A, B o C.");
            }
        }
        return respuesta;
    }

    private double calcularPorcentaje(int correctas, int total) {
        if (total == 0) return 0.0;
        return (correctas * 100.0) / total;
    }

    private String obtenerMensajeFeedback(double porcentaje) {
        if (porcentaje <= 33.0) return MSG_BAJO;
        if (porcentaje <= 66.0) return MSG_MEDIO;
        if (porcentaje < 100.0) return MSG_ALTO;
        return MSG_PERFECTO;
    }

    private void guardarRegistroPartida(String nombreUsuario, int correctas, int incorrectas) {
        GameRecord registro = new GameRecord(nombreUsuario, LocalDateTime.now(), correctas, incorrectas);
        historialPartidas.add(registro);
    }

    public void mostrarEstadisticas() {
        System.out.println("\n==========================================");
        System.out.println("   ESTADÍSTICAS GLOBALES DE LA SESIÓN");
        System.out.println("==========================================");
        for (GameRecord registro : historialPartidas) {
            System.out.println(registro);
        }
    }
}
