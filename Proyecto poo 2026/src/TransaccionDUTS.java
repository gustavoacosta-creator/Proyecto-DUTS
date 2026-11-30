import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransaccionDUTS implements Serializable {
    private static final long serialVersionUID = 1L;
    private String tipo;
    private double monto;
    private String concepto;
    private String fecha;

    public TransaccionDUTS(String tipo, double monto, String concepto) {
        this.tipo = tipo;
        this.monto = monto;
        this.concepto = concepto;
        this.fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public String getTipo() { return tipo; }
    public double getMonto() { return monto; }
    public String getConcepto() { return concepto; }
    public String getFecha() { return fecha; }

    @Override
    public String toString() {
        return "[" + fecha + "] " + tipo + ": " + monto + " DUTS - " + concepto;
    }
}