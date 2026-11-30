/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author vikyb
 */
public class DUTS extends javax.swing.JFrame {

    /**
     * Creates new form DUTS
     */
    private java.util.ArrayList<EstudianteUTS> listaUsuarios;
    private java.util.ArrayList<EventoUTS> listaEventos;
    private EstudianteUTS usuarioActual = null;

    public DUTS() {
        initComponents();
        setTitle("Plataforma Financiera Digital - DUTS UTS");
        setLocationRelativeTo(null);
        listaUsuarios = GestorPersistencia.cargarUsuarios();
        listaEventos = GestorPersistencia.cargarEventos();
        configurarEventosBotones();
        actualizarEstadoSesion();
    }

    private void configurarEventosBotones() {
        jButton6.addActionListener(e -> iniciarSesion());

        jButton7.addActionListener(e -> {
            jTextField5.setText("");
            jTextField6.setText("");
            jTextField4.setText("");
        });

        jButton8.addActionListener(e -> {
            usuarioActual = null;
            actualizarEstadoSesion();
            javax.swing.JOptionPane.showMessageDialog(this, "Sesión cerrada correctamente.");
        });

        jButton9.addActionListener(e -> registrarUsuario());
        jButton10.addActionListener(e -> mostrarHistorial());
        jButton11.addActionListener(e -> abrirModuloFinanzasYEventos());

        jLabel7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel7.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                recuperarContrasena();
            }
        });
    }

    private void actualizarEstadoSesion() {
        boolean logueado = (usuarioActual != null);
        jButton8.setEnabled(logueado);
        jButton10.setEnabled(logueado);
        jButton11.setEnabled(logueado);
        jButton6.setEnabled(!logueado);
        jButton9.setEnabled(!logueado);
    }

    private void iniciarSesion() {
        String user = jTextField5.getText().trim();
        String pass = jTextField6.getText().trim();

        for (EstudianteUTS est : listaUsuarios) {
            if (est.getUsuario().equalsIgnoreCase(user) && est.getContrasena().equals(pass)) {
                usuarioActual = est;
                actualizarEstadoSesion();
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Bienvenido " + est.getUsuario() + " (" + est.obtenerRol() + ")\nSaldo actual: " + est.getSaldoDUTS() + " DUTS");
                return;
            }
        }
        javax.swing.JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error de acceso", javax.swing.JOptionPane.ERROR_MESSAGE);
    }

    private void registrarUsuario() {
        String user = jTextField5.getText().trim();
        String pass = jTextField6.getText().trim();
        String correo = jTextField4.getText().trim();

        if (user.isEmpty() || pass.isEmpty() || correo.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Llena Usuario, Contraseña y Correo para registrarte.");
            return;
        }
        for (EstudianteUTS est : listaUsuarios) {
            if (est.getUsuario().equalsIgnoreCase(user)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Ese usuario ya existe.");
                return;
            }
        }
        String programa = javax.swing.JOptionPane.showInputDialog(this, "Ingresa tu programa académico UTS:", "Ingeniería de Sistemas");
        if (programa == null || programa.trim().isEmpty()) {
            programa = "Estudiante UTS";
        }

        EstudianteUTS nuevo = new EstudianteUTS(user, pass, correo, programa);
        listaUsuarios.add(nuevo);
        GestorPersistencia.guardarUsuarios(listaUsuarios);
        javax.swing.JOptionPane.showMessageDialog(this, "Registro exitoso. ¡Recibiste 100 DUTS de bienvenida!");
    }

    private void recuperarContrasena() {
        String correo = javax.swing.JOptionPane.showInputDialog(this, "Ingresa tu correo institucional registrado:");
        if (correo == null) return;
        for (EstudianteUTS est : listaUsuarios) {
            if (est.getCorreo().equalsIgnoreCase(correo.trim())) {
                String nueva = javax.swing.JOptionPane.showInputDialog(this, "Usuario encontrado: " + est.getUsuario() + "\nEscribe tu nueva contraseña:");
                if (nueva != null && !nueva.trim().isEmpty()) {
                    est.setContrasena(nueva.trim());
                    GestorPersistencia.guardarUsuarios(listaUsuarios);
                    javax.swing.JOptionPane.showMessageDialog(this, "Contraseña actualizada.");
                }
                return;
            }
        }
        javax.swing.JOptionPane.showMessageDialog(this, "No se encontró ningún usuario con ese correo.");
    }

    private void mostrarHistorial() {
        StringBuilder sb = new StringBuilder("=== HISTORIAL DE MOVIMIENTOS DE " + usuarioActual.getUsuario().toUpperCase() + " ===\n\n");
        for (TransaccionDUTS t : usuarioActual.getHistorial()) {
            sb.append(t.toString()).append("\n");
        }
        javax.swing.JTextArea area = new javax.swing.JTextArea(sb.toString(), 15, 45);
        area.setEditable(false);
        javax.swing.JOptionPane.showMessageDialog(this, new javax.swing.JScrollPane(area), "Historial DUTS", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void abrirModuloFinanzasYEventos() {
        String[] opciones = {
            "1. Ver Perfil y Saldo Actual",
            "2. Promedios DUTS (Semana/Mes/Semestre/Año)",
            "3. CRUD DUTS (Recargar / Gastar / Ajustar / Eliminar mov.)",
            "4. Enviar DUTS a otro Estudiante",
            "5. Ver Eventos UTS (Generales y con DUTS)",
            "6. Inscribirse / Darse de baja en Evento",
            "7. CRUD de Eventos UTS (Administrar)",
            "8. Funcionalidades Extra (Conversor COP, Metas, Beca, Simulador...)"
        };

        String sel = (String) javax.swing.JOptionPane.showInputDialog(
                this, "Selecciona una operación:", "Módulo Financiero y Eventos UTS",
                javax.swing.JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);

        if (sel == null) return;

        if (sel.startsWith("1.")) {
            String info = "Usuario: " + usuarioActual.getUsuario()
                    + "\nRol: " + usuarioActual.obtenerRol()
                    + "\nCorreo: " + usuarioActual.getCorreo()
                    + "\nPrograma: " + usuarioActual.getProgramaAcademico()
                    + "\nSaldo Actual: " + usuarioActual.getSaldoDUTS() + " DUTS"
                    + "\nEquivalente en Pesos (1 DUTS = $100 COP): $" + (usuarioActual.getSaldoDUTS() * 100) + " COP"
                    + "\nMeta de ahorro: " + usuarioActual.getMetaAhorro() + " DUTS";
            javax.swing.JOptionPane.showMessageDialog(this, info, "Perfil del Usuario", javax.swing.JOptionPane.INFORMATION_MESSAGE);

        } else if (sel.startsWith("2.")) {
            String msg = "Promedios estimados de ingresos DUTS:\n"
                    + "• Promedio Semanal: " + String.format("%.2f", usuarioActual.calcularPromedio("SEMANA")) + " DUTS\n"
                    + "• Promedio Mensual: " + String.format("%.2f", usuarioActual.calcularPromedio("MES")) + " DUTS\n"
                    + "• Promedio Semestral: " + String.format("%.2f", usuarioActual.calcularPromedio("SEMESTRE")) + " DUTS\n"
                    + "• Promedio Anual: " + String.format("%.2f", usuarioActual.calcularPromedio("ANIO")) + " DUTS";
            javax.swing.JOptionPane.showMessageDialog(this, msg, "Estadísticas DUTS", javax.swing.JOptionPane.INFORMATION_MESSAGE);

        } else if (sel.startsWith("3.")) {
            gestionarCrudDuts();

        } else if (sel.startsWith("4.")) {
            transferirDuts();

        } else if (sel.startsWith("5.")) {
            StringBuilder sb = new StringBuilder("=== EVENTOS UTS DISPONIBLES ===\n\n");
            for (EventoUTS ev : listaEventos) {
                sb.append(ev.toString()).append("\n");
            }
            javax.swing.JOptionPane.showMessageDialog(this, sb.toString(), "Eventos UTS", javax.swing.JOptionPane.INFORMATION_MESSAGE);

        } else if (sel.startsWith("6.")) {
            inscripcionEventos();

        } else if (sel.startsWith("7.")) {
            crudEventos();

        } else if (sel.startsWith("8.")) {
            menuFuncionalidadesExtra();
        }
    }

    private void gestionarCrudDuts() {
        String[] acc = {"Agregar (Recargar DUTS)", "Leer (Consultar Saldo)", "Actualizar (Corregir último monto)", "Eliminar (Anular último movimiento)"};
        int op = javax.swing.JOptionPane.showOptionDialog(this, "CRUD Dinero Digital DUTS", "CRUD DUTS", 0, 1, null, acc, acc[0]);
        if (op == 0) {
            double m = Double.parseDouble(javax.swing.JOptionPane.showInputDialog(this, "Monto de DUTS a agregar:"));
            String c = javax.swing.JOptionPane.showInputDialog(this, "Concepto:");
            usuarioActual.acreditarDUTS(m, c);
        } else if (op == 1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Saldo disponible: " + usuarioActual.getSaldoDUTS() + " DUTS");
        } else if (op == 2 && !usuarioActual.getHistorial().isEmpty()) {
            double nuevo = Double.parseDouble(javax.swing.JOptionPane.showInputDialog(this, "Nuevo monto para ajustar saldo:"));
            usuarioActual.acreditarDUTS(nuevo, "Ajuste manual de saldo");
        } else if (op == 3 && !usuarioActual.getHistorial().isEmpty()) {
            TransaccionDUTS ultimo = usuarioActual.getHistorial().remove(usuarioActual.getHistorial().size() - 1);
            if (ultimo.getTipo().equals("INGRESO")) {
                usuarioActual.debitarDUTS(ultimo.getMonto(), "Anulación movimiento");
            }
            javax.swing.JOptionPane.showMessageDialog(this, "Último registro eliminado.");
        }
        GestorPersistencia.guardarUsuarios(listaUsuarios);
    }

    private void transferirDuts() {
        String destino = javax.swing.JOptionPane.showInputDialog(this, "Usuario destino (estudiante UTS):");
        if (destino == null) return;
        for (EstudianteUTS receptor : listaUsuarios) {
            if (receptor.getUsuario().equalsIgnoreCase(destino.trim()) && !receptor.getUsuario().equalsIgnoreCase(usuarioActual.getUsuario())) {
                double monto = Double.parseDouble(javax.swing.JOptionPane.showInputDialog(this, "Cantidad de DUTS a enviar:"));
                if (usuarioActual.debitarDUTS(monto, "Transferencia enviada a " + receptor.getUsuario())) {
                    receptor.acreditarDUTS(monto, "Transferencia recibida de " + usuarioActual.getUsuario());
                    GestorPersistencia.guardarUsuarios(listaUsuarios);
                    javax.swing.JOptionPane.showMessageDialog(this, "¡Envío exitoso de " + monto + " DUTS a " + receptor.getUsuario() + "!");
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Saldo insuficiente.");
                }
                return;
            }
        }
        javax.swing.JOptionPane.showMessageDialog(this, "Usuario destino no encontrado.");
    }

    private void inscripcionEventos() {
        String[] op = {"Registrarse en un Evento (Gana DUTS)", "Darse de baja en un Evento"};
        int sel = javax.swing.JOptionPane.showOptionDialog(this, "Gestión de participación", "Eventos", 0, 1, null, op, op[0]);
        if (sel == 0) {
            String cod = javax.swing.JOptionPane.showInputDialog(this, "Código del evento (ej: EV-01):");
            for (EventoUTS ev : listaEventos) {
                if (ev.getCodigo().equalsIgnoreCase(cod)) {
                    if (!usuarioActual.getEventosInscritos().contains(ev.getCodigo())) {
                        usuarioActual.getEventosInscritos().add(ev.getCodigo());
                        if (ev.isOtorgaDUTS()) {
                            usuarioActual.acreditarDUTS(ev.getRecompensaDUTS(), "Participación en " + ev.getNombre());
                        }
                        GestorPersistencia.guardarUsuarios(listaUsuarios);
                        javax.swing.JOptionPane.showMessageDialog(this, "Inscrito en: " + ev.getNombre());
                    } else {
                        javax.swing.JOptionPane.showMessageDialog(this, "Ya estás inscrito en este evento.");
                    }
                    return;
                }
            }
        } else if (sel == 1) {
            String cod = javax.swing.JOptionPane.showInputDialog(this, "Código del evento a cancelar:");
            if (cod != null && usuarioActual.getEventosInscritos().remove(cod.toUpperCase())) {
                GestorPersistencia.guardarUsuarios(listaUsuarios);
                javax.swing.JOptionPane.showMessageDialog(this, "Te has dado de baja del evento " + cod);
            }
        }
    }

    private void crudEventos() {
        String[] acc = {"Crear Evento", "Listar Eventos", "Modificar Evento", "Eliminar Evento"};
        int op = javax.swing.JOptionPane.showOptionDialog(this, "CRUD Eventos UTS", "Administrar Eventos", 0, 1, null, acc, acc[0]);
        if (op == 0) {
            String cod = javax.swing.JOptionPane.showInputDialog(this, "Código (ej: EV-04):");
            String nom = javax.swing.JOptionPane.showInputDialog(this, "Nombre del evento:");
            String fec = javax.swing.JOptionPane.showInputDialog(this, "Fecha (YYYY-MM-DD):");
            double rec = Double.parseDouble(javax.swing.JOptionPane.showInputDialog(this, "DUTS que otorga (0 si no otorga):"));
            listaEventos.add(new EventoUTS(cod, nom, fec, rec, rec > 0));
        } else if (op == 1) {
            StringBuilder sb = new StringBuilder();
            for (EventoUTS ev : listaEventos) sb.append(ev).append("\n");
            javax.swing.JOptionPane.showMessageDialog(this, sb.toString());
        } else if (op == 2) {
            String cod = javax.swing.JOptionPane.showInputDialog(this, "Código del evento a editar:");
            for (EventoUTS ev : listaEventos) {
                if (ev.getCodigo().equalsIgnoreCase(cod)) {
                    ev.setNombre(javax.swing.JOptionPane.showInputDialog(this, "Nuevo nombre:", ev.getNombre()));
                    ev.setRecompensaDUTS(Double.parseDouble(javax.swing.JOptionPane.showInputDialog(this, "Nueva recompensa DUTS:", ev.getRecompensaDUTS())));
                    ev.setOtorgaDUTS(ev.getRecompensaDUTS() > 0);
                }
            }
        } else if (op == 3) {
            String cod = javax.swing.JOptionPane.showInputDialog(this, "Código del evento a eliminar:");
            listaEventos.removeIf(ev -> ev.getCodigo().equalsIgnoreCase(cod));
        }
        GestorPersistencia.guardarEventos(listaEventos);
    }

    private void menuFuncionalidadesExtra() {
        String[] extras = {
            "1. Conversor DUTS a Pesos Colombianos (COP)",
            "2. Configurar Meta de Ahorro Semestral",
            "3. Verificar Progreso hacia Meta de Ahorro",
            "4. Canjear DUTS en Cafetería / Papelería UTS",
            "5. Filtrar solo Eventos que otorgan DUTS",
            "6. Consultar Mis Eventos Inscritos",
            "7. Cambiar Correo Institucional",
            "8. Simulador de Rendimiento DUTS por Asistencia",
            "9. Ranking / Nivel Financiero del Estudiante",
            "10. Exportar Estado de Cuenta en TXT"
        };
        String sel = (String) javax.swing.JOptionPane.showInputDialog(this, "10 Funcionalidades Adicionales:", "Extras UTS", 1, null, extras, extras[0]);
        if (sel == null) return;

        if (sel.startsWith("1.")) {
            javax.swing.JOptionPane.showMessageDialog(this, usuarioActual.getSaldoDUTS() + " DUTS equivalen a $" + (usuarioActual.getSaldoDUTS() * 100) + " COP.");
        } else if (sel.startsWith("2.")) {
            double meta = Double.parseDouble(javax.swing.JOptionPane.showInputDialog(this, "Nueva meta de ahorro (DUTS):"));
            usuarioActual.setMetaAhorro(meta);
            GestorPersistencia.guardarUsuarios(listaUsuarios);
        } else if (sel.startsWith("3.")) {
            double pct = (usuarioActual.getSaldoDUTS() / usuarioActual.getMetaAhorro()) * 100.0;
            javax.swing.JOptionPane.showMessageDialog(this, "Llevas " + String.format("%.1f", pct) + "% de tu meta (" + usuarioActual.getSaldoDUTS() + "/" + usuarioActual.getMetaAhorro() + " DUTS).");
        } else if (sel.startsWith("4.")) {
            double gasto = Double.parseDouble(javax.swing.JOptionPane.showInputDialog(this, "Valor a pagar en Cafetería/Papelería UTS (DUTS):"));
            if (usuarioActual.debitarDUTS(gasto, "Canje comercio interno UTS")) {
                GestorPersistencia.guardarUsuarios(listaUsuarios);
                javax.swing.JOptionPane.showMessageDialog(this, "Pago realizado con éxito.");
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Saldo insuficiente.");
            }
        } else if (sel.startsWith("5.")) {
            StringBuilder sb = new StringBuilder("=== EVENTOS CON RECOMPENSA DUTS ===\n");
            for (EventoUTS ev : listaEventos) {
                if (ev.isOtorgaDUTS()) sb.append(ev).append("\n");
            }
            javax.swing.JOptionPane.showMessageDialog(this, sb.toString());
        } else if (sel.startsWith("6.")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Eventos inscritos: " + usuarioActual.getEventosInscritos());
        } else if (sel.startsWith("7.")) {
            String nc = javax.swing.JOptionPane.showInputDialog(this, "Nuevo correo:");
            if (nc != null && !nc.isEmpty()) {
                usuarioActual.setCorreo(nc);
                GestorPersistencia.guardarUsuarios(listaUsuarios);
            }
        } else if (sel.startsWith("8.")) {
            int n = Integer.parseInt(javax.swing.JOptionPane.showInputDialog(this, "¿A cuántos eventos planeas asistir este semestre?"));
            javax.swing.JOptionPane.showMessageDialog(this, "Estimado ganado (promedio 60 DUTS/evento): +" + (n * 60) + " DUTS.");
        } else if (sel.startsWith("9.")) {
            String nivel = usuarioActual.getSaldoDUTS() >= 500 ? "Oro UTS" : (usuarioActual.getSaldoDUTS() >= 200 ? "Plata UTS" : "Bronce UTS");
            javax.swing.JOptionPane.showMessageDialog(this, "Tu categoría financiera actual es: " + nivel);
        } else if (sel.startsWith("10.")) {
            try (java.io.PrintWriter pw = new java.io.PrintWriter("Extracto_" + usuarioActual.getUsuario() + ".txt")) {
                pw.println("EXTRACTO FINANCIERO DUTS - UTS");
                pw.println("Estudiante: " + usuarioActual.getUsuario() + " | Saldo: " + usuarioActual.getSaldoDUTS() + " DUTS");
                for (TransaccionDUTS t : usuarioActual.getHistorial()) pw.println(t);
                javax.swing.JOptionPane.showMessageDialog(this, "Extracto exportado como Extracto_" + usuarioActual.getUsuario() + ".txt");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jRadioButtonMenuItem1 = new javax.swing.JRadioButtonMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jButton11 = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();

        jLabel3.setBackground(new java.awt.Color(255, 255, 102));
        jLabel3.setText("CORREO:");

        jLabel4.setForeground(new java.awt.Color(153, 0, 0));
        jLabel4.setText("¿ OLVIDE MI CONTRASEÑA  ?");

        jButton1.setForeground(new java.awt.Color(153, 0, 0));
        jButton1.setText("INICIAR SESION");
        jButton1.setAutoscrolls(true);
        jButton1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N

        jButton2.setForeground(new java.awt.Color(153, 0, 0));
        jButton2.setText("BORRAR");
        jButton2.setAutoscrolls(true);
        jButton2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N

        jButton3.setForeground(new java.awt.Color(153, 0, 0));
        jButton3.setText("CERRAR SESION ");
        jButton3.setAutoscrolls(true);
        jButton3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setForeground(new java.awt.Color(153, 0, 0));
        jButton4.setText("REGISTRARSE");
        jButton4.setAutoscrolls(true);
        jButton4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N

        jButton5.setForeground(new java.awt.Color(153, 0, 0));
        jButton5.setText("HISTORIAL");
        jButton5.setAutoscrolls(true);
        jButton5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N

        jLabel1.setBackground(new java.awt.Color(255, 255, 102));
        jLabel1.setText("USUARIO:");

        jLabel2.setBackground(new java.awt.Color(255, 255, 102));
        jLabel2.setText("CONTRASEÑA:");

        jRadioButtonMenuItem1.setSelected(true);
        jRadioButtonMenuItem1.setText("jRadioButtonMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(128, 0, 32));

        jLabel5.setBackground(new java.awt.Color(255, 255, 102));
        jLabel5.setForeground(new java.awt.Color(240, 240, 240));
        jLabel5.setText("CORREO:");

        jLabel7.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(240, 240, 240));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("¿ OLVIDO SU CONTRASEÑA  ?");
        jLabel7.setAlignmentY(0.0F);

        jButton6.setForeground(new java.awt.Color(153, 0, 0));
        jButton6.setText("INICIAR SESION");
        jButton6.setAutoscrolls(true);
        jButton6.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 13), new java.awt.Color(153, 0, 0))); // NOI18N

        jButton7.setForeground(new java.awt.Color(153, 0, 0));
        jButton7.setText("BORRAR");
        jButton7.setAutoscrolls(true);
        jButton7.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N

        jButton8.setForeground(new java.awt.Color(153, 0, 0));
        jButton8.setText("CERRAR SESION ");
        jButton8.setAutoscrolls(true);
        jButton8.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton9.setForeground(new java.awt.Color(153, 0, 0));
        jButton9.setText("REGISTRARSE");
        jButton9.setAutoscrolls(true);
        jButton9.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N

        jButton10.setForeground(new java.awt.Color(153, 0, 0));
        jButton10.setText("HISTORIAL");
        jButton10.setAutoscrolls(true);
        jButton10.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N

        jLabel9.setBackground(new java.awt.Color(255, 255, 102));
        jLabel9.setForeground(new java.awt.Color(240, 240, 240));
        jLabel9.setText("USUARIO:");

        jLabel10.setBackground(new java.awt.Color(255, 255, 102));
        jLabel10.setForeground(new java.awt.Color(240, 240, 240));
        jLabel10.setText("CONTRASEÑA:");

        jButton11.setForeground(new java.awt.Color(153, 0, 0));
        jButton11.setText("FINANSAS ");
        jButton11.setAutoscrolls(true);
        jButton11.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(153, 0, 0))); // NOI18N

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logotipo DUTS de crecimiento financiero.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(149, 149, 149)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(65, 65, 65)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(102, 102, 102)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jLabel5)
                            .addComponent(jLabel10))
                        .addGap(23, 23, 23)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton8))))
                .addContainerGap(112, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(163, 163, 163)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10))
                        .addGap(10, 10, 10)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addComponent(jButton6))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton7)
                            .addComponent(jButton8))))
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton9)
                    .addComponent(jButton10)
                    .addComponent(jButton11))
                .addContainerGap(237, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DUTS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DUTS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DUTS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DUTS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DUTS().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButtonMenuItem jRadioButtonMenuItem1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    // End of variables declaration//GEN-END:variables
}
