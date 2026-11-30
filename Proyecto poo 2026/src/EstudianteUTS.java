import java.util.ArrayList;

public class EstudianteUTS extends UsuarioUTS implements OperableDUTS {
    private static final long serialVersionUID = 1L;
    private double saldoDUTS;
    private double metaAhorro;
    private ArrayList<TransaccionDUTS> historial;
    private ArrayList<String> eventosInscritos;

    public EstudianteUTS(String usuario, String contrasena, String correo, String programaAcademico) {
        super(usuario, contrasena, correo, programaAcademico);
        this.saldoDUTS = 100.0;
        this.metaAhorro = 500.0;
        this.historial = new ArrayList<>();
        this.eventosInscritos = new ArrayList<>();
        this.historial.add(new TransaccionDUTS("INGRESO", 100.0, "Bono inicial UTS"));
    }

    @Override
    public String obtenerRol() {
        return "Estudiante Regular UTS";
    }

    @Override
    public boolean acreditarDUTS(double monto, String concepto) {
        if (monto <= 0) return false;
        this.saldoDUTS += monto;
        historial.add(new TransaccionDUTS("INGRESO", monto, concepto));
        return true;
    }

    @Override
    public boolean debitarDUTS(double monto, String concepto) {
        if (monto <= 0 || monto > this.saldoDUTS) return false;
        this.saldoDUTS -= monto;
        historial.add(new TransaccionDUTS("EGRESO", monto, concepto));
        return true;
    }

    @Override
    public double calcularPromedio(String periodo) {
        double totalIngresos = 0;
        for (TransaccionDUTS t : historial) {
            if (t.getTipo().equals("INGRESO")) {
                totalIngresos += t.getMonto();
            }
        }
        switch (periodo.toUpperCase()) {
            case "SEMANA": return totalIngresos / 16.0;
            case "MES": return totalIngresos / 4.0;
            case "SEMESTRE": return totalIngresos;
            case "ANIO": return totalIngresos * 2.0;
            default: return totalIngresos;
        }
    }

    public double getSaldoDUTS() { return saldoDUTS; }
    public double getMetaAhorro() { return metaAhorro; }
    public void setMetaAhorro(double metaAhorro) { this.metaAhorro = metaAhorro; }
    public ArrayList<TransaccionDUTS> getHistorial() { return historial; }
    public ArrayList<String> getEventosInscritos() { return eventosInscritos; }
}