public interface OperableDUTS {
    boolean acreditarDUTS(double monto, String concepto);
    boolean debitarDUTS(double monto, String concepto);
    double calcularPromedio(String periodo);
}