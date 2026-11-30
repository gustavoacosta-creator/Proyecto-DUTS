import java.io.Serializable;

public abstract class UsuarioUTS implements Serializable {
    private static final long serialVersionUID = 1L;
    private String usuario;
    private String contrasena;
    private String correo;
    private String programaAcademico;

    public UsuarioUTS(String usuario, String contrasena, String correo, String programaAcademico) {
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.correo = correo;
        this.programaAcademico = programaAcademico;
    }

    public abstract String obtenerRol();

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getProgramaAcademico() { return programaAcademico; }
    public void setProgramaAcademico(String programaAcademico) { this.programaAcademico = programaAcademico; }
}