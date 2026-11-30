import java.io.Serializable;

public class EventoUTS implements Serializable {
    private static final long serialVersionUID = 1L;
    private String codigo;
    private String nombre;
    private String fecha;
    private double recompensaDUTS;
    private boolean otorgaDUTS;

    public EventoUTS(String codigo, String nombre, String fecha, double recompensaDUTS, boolean otorgaDUTS) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fecha = fecha;
        this.recompensaDUTS = recompensaDUTS;
        this.otorgaDUTS = otorgaDUTS;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public double getRecompensaDUTS() { return recompensaDUTS; }
    public void setRecompensaDUTS(double recompensaDUTS) { this.recompensaDUTS = recompensaDUTS; }
    public boolean isOtorgaDUTS() { return otorgaDUTS; }
    public void setOtorgaDUTS(boolean otorgaDUTS) { this.otorgaDUTS = otorgaDUTS; }

    @Override
    public String toString() {
        String tag = otorgaDUTS ? (" [+" + recompensaDUTS + " DUTS]") : " [Informativo]";
        return codigo + " - " + nombre + " (" + fecha + ")" + tag;
    }
}