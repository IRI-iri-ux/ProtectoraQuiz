public class Question {

    private String enunciado;
    private String categoria;
    private Answer[] opciones;

    public Question(String enunciado, String categoria, Answer[] opciones) {
        this.enunciado = enunciado;
        this.categoria = categoria;
        this.opciones = opciones;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String getCategoria() {
        return categoria;
    }

    public Answer[] getOpciones() {
        return opciones;
    }

    public boolean esOpcionCorrecta(char letra) {
        char respuesta = Character.toUpperCase(letra);
        for (Answer opcion : opciones) {
            if (opcion.getLetra() == respuesta) {
                return opcion.esCorrecta();
            }
        }

        return false;
    }
}
