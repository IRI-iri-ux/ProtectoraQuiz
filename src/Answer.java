public class Answer {
    private char letra;
    private String texto;
    private boolean esCorrecta;

    public Answer(char letra, String texto, boolean esCorrecta) {
        this.letra = letra;
        this.texto = texto;
        this.esCorrecta = esCorrecta;
    }

    public char getLetra() {
        return letra;
    }

    public String getTexto() {
        return texto;
    }

    public boolean esCorrecta() {
        return esCorrecta;
    }
}
