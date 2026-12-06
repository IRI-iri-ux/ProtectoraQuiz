import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner escaner = new Scanner(System.in);
        QuizEngine motorQuiz = new QuizEngine();

        System.out.println("¡Bienvenido al Quiz de Tenencia Responsable de Mascotas!");
        System.out.print("Introduce tu nombre de usuario: ");
        String nombreUsuario = escaner.nextLine().trim();

        boolean jugarDeNuevo;
        do {
            motorQuiz.iniciarQuiz(nombreUsuario);

            System.out.print("\n¿Deseas volver a jugar? (S/N): ");
            String eleccion = escaner.nextLine().trim().toUpperCase();
            jugarDeNuevo = eleccion.equals("S") || eleccion.equals("SI");
        } while (jugarDeNuevo);

        motorQuiz.mostrarEstadisticas();
        System.out.println("\n¡Gracias por participar y cuidar de los animales!");
        escaner.close();
    }

}
