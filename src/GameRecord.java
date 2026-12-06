import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {

    private String nombreUsuario;
    private LocalDateTime fechaFinalizacion;
    private int respuestasCorrectas;
    private int respuestasIncorrectas;

    public GameRecord(String nombreUsuario, LocalDateTime fechaFinalizacion, int respuestasCorrectas, int respuestasIncorrectas) {
        this.nombreUsuario = nombreUsuario;
        this.fechaFinalizacion = fechaFinalizacion;
        this.respuestasCorrectas = respuestasCorrectas;
        this.respuestasIncorrectas = respuestasIncorrectas;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public LocalDateTime getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public int getRespuestasCorrectas() {
        return respuestasCorrectas;
    }

    public int getRespuestasIncorrectas() {
        return respuestasIncorrectas;
    }
    public double getPorcentaje() {
        int total = respuestasCorrectas + respuestasIncorrectas;
        if (total == 0) {
            return 0.0;
        }

        return (respuestasCorrectas * 100.0) / total;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("Usuario: %s | Fecha: %s | Correctas: %d | Incorrectas: %d | Acierto: %.2f%%",
                nombreUsuario, fechaFinalizacion.format(formatter), respuestasCorrectas, respuestasIncorrectas, getPorcentaje());
    }

}
