import java.io.*;
import java.util.ArrayList;

public class GestorPersistencia {
    private static final String ARCHIVO_USUARIOS = "usuarios_uts.dat";
    private static final String ARCHIVO_EVENTOS = "eventos_uts.dat";

    @SuppressWarnings("unchecked")
    public static ArrayList<EstudianteUTS> cargarUsuarios() {
        File f = new File(ARCHIVO_USUARIOS);
        if (!f.exists()) {
            ArrayList<EstudianteUTS> listaInicial = new ArrayList<>();
            listaInicial.add(new EstudianteUTS("admin", "1234", "admin@uts.edu.co", "Tecnología en Desarrollo de Sistemas"));
            guardarUsuarios(listaInicial);
            return listaInicial;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (ArrayList<EstudianteUTS>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void guardarUsuarios(ArrayList<EstudianteUTS> usuarios) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_USUARIOS))) {
            oos.writeObject(usuarios);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<EventoUTS> cargarEventos() {
        File f = new File(ARCHIVO_EVENTOS);
        if (!f.exists()) {
            ArrayList<EventoUTS> eventosBase = new ArrayList<>();
            eventosBase.add(new EventoUTS("EV-01", "Semana Tecnológica UTS", "2026-12-05", 50.0, true));
            eventosBase.add(new EventoUTS("EV-02", "Maratón de Programación", "2026-12-10", 120.0, true));
            eventosBase.add(new EventoUTS("EV-03", "Inducción Bienestar Institucional", "2026-12-12", 0.0, false));
            guardarEventos(eventosBase);
            return eventosBase;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (ArrayList<EventoUTS>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void guardarEventos(ArrayList<EventoUTS> eventos) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_EVENTOS))) {
            oos.writeObject(eventos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}