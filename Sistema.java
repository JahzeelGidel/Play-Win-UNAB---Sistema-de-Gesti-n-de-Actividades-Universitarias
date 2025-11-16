import java.util.*;
import javax.swing.*;

import java.awt.Dimension;
import java.awt.Font;
import java.io.*;

public class Sistema {
    // Colecciones de datos
    private List<Usuario> usuarios;
    private List<Actividad> actividades;
    private List<Comentario> comentarios;
    private Map<Usuario, List<Actividad>> actividadesInscritas;
     
    public int calcularPuntosTotales(Usuario usuario) {
    List<Actividad> lista = actividadesInscritas.get(usuario);
    if (lista == null) return 0;

    int total = 0;
    for (Actividad a : lista) {
        total += a.getPuntos();
    }
    return total;
}
    public Sistema() {
        usuarios = new ArrayList<>();
        actividades = new ArrayList<>();
        comentarios = new ArrayList<>();
        actividadesInscritas = new HashMap<>();
    }
    
    // ========== INICIALIZACIÓN DE DATOS ==========
    
    public void inicializarDatos() {
        inicializarActividades();
        inicializarUsuarios();
        inicializarComentarios();
        inicializarActividadesInscritas();
    }
    
    private void inicializarActividades() {
        actividades.clear();
        actividades.addAll(Arrays.asList(Actividad.obtenerTodasActividades()));
    }
    
    private void inicializarUsuarios() {
        usuarios.add(new Usuario("Administrador", "admin@unab.edu.co", "admin123", true));
        usuarios.add(new Usuario("Jahzeel Gidel", "jcubides801@unab.edu.co", "123456", false));
        usuarios.add(new Usuario("María García", "maria.garcia@unab.edu.co", "123456", false));
        usuarios.add(new Usuario("Carlos López", "carlos.lopez@unab.edu.co", "123456", false));
        usuarios.add(new Usuario("Ana Rodríguez", "ana.rodriguez@unab.edu.co", "123456", false));
    }
    
    private void inicializarComentarios() {
        comentarios.add(new Comentario("Jahzeel Gidel", "Gané 500 puntos en la ruleta! Fue increíble", "Ruleta de la Fortuna", 5));
        comentarios.add(new Comentario("María García", "Las apuestas son muy emocionantes, recomiendo probarlas", "Apuestas Express", 12));
        comentarios.add(new Comentario("Carlos López", "Premio mayor en la ruleta temática! No lo puedo creer", "Ruleta Temática UNAB", 8));
        comentarios.add(new Comentario("Ana Rodríguez", "El torneo de fútbol fue increíble, conocí mucha gente", "Torneo de Fútbol Intercarreras", 30));
        comentarios.add(new Comentario("Juan Pérez", "El taller de programación fue muy educativo", "Taller de Programación Avanzada", 60));
        comentarios.add(new Comentario("María García", "Me encantó el festival de teatro, muy buen nivel", "Festival de Teatro Universitario", 45));
    }
    
    public void inscribirActividad(Usuario usuario, Actividad actividad) {
    actividadesInscritas.putIfAbsent(usuario, new ArrayList<>());
    actividadesInscritas.get(usuario).add(actividad);
    }

    private void inicializarActividadesInscritas() {
        for (Usuario usuario : usuarios) {
            actividadesInscritas.put(usuario, new ArrayList<>());
        }
        
        Usuario juan = buscarUsuarioPorCorreo("juan.perez@unab.edu.co");
        Usuario maria = buscarUsuarioPorCorreo("maria.garcia@unab.edu.co");
        
        if (juan != null) {
            actividadesInscritas.get(juan).add(actividades.get(0));
            actividadesInscritas.get(juan).add(actividades.get(15));
        }
        
        if (maria != null) {
            actividadesInscritas.get(maria).add(actividades.get(6));
            actividadesInscritas.get(maria).add(actividades.get(25));
        }
    }
    
    // ========== GESTIÓN DE USUARIOS ==========

    public Usuario iniciarSesion(String correo, String contrasena) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCorreo().equals(correo) && usuario.getContrasena().equals(contrasena)) {
                if (usuario.getPuntos() == 0) {
                    usuario.agregarPuntos(150);
                    usuario.registrarActividadEnHistorial("Puntos de bienvenida", 150);
                }
                return usuario;
            }
        }
        return null;
    }
    
    public boolean registrarUsuario(String nombre, String correo, String contrasena) {
        if (existeUsuario(correo)) {
            return false;
        }
        
        Usuario nuevoUsuario = new Usuario(nombre, correo, contrasena, false);
        usuarios.add(nuevoUsuario);
        actividadesInscritas.put(nuevoUsuario, new ArrayList<>());
        
        nuevoUsuario.agregarPuntos(100);
        nuevoUsuario.registrarActividadEnHistorial("Registro y bienvenida", 100);
        
        return true;
    }
    
    private boolean existeUsuario(String correo) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCorreo().equals(correo)) {
                return true;
            }
        }
        return false;
    }
    
    public void recuperarContrasena(String correo) {
        if (existeUsuario(correo)) {
            JOptionPane.showMessageDialog(null, 
                "Se ha enviado un enlace de recuperación a: " + correo + "\nRevise su correo electrónico para restablecer su contraseña.");
        } else {
            JOptionPane.showMessageDialog(null, 
                "El correo " + correo + " no está registrado en el sistema.");
        }
    }
    
    public void eliminarUsuario(String correo) {
        Usuario usuarioAEliminar = buscarUsuarioPorCorreo(correo);
        if (usuarioAEliminar != null) {
            actividadesInscritas.remove(usuarioAEliminar);
            usuarios.remove(usuarioAEliminar);
            JOptionPane.showMessageDialog(null, "Usuario eliminado correctamente: " + correo);
        }
    }
    
    private Usuario buscarUsuarioPorCorreo(String correo) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCorreo().equals(correo)) return usuario;
        }
        return null;
    }
    
    // ========== GESTIÓN DE ACTIVIDADES ==========
    
    public void inscribirEnActividad(Usuario usuario, Actividad actividad) {
        if (usuario == null || actividad == null) {
            JOptionPane.showMessageDialog(null, "Error: Usuario o actividad no válidos");
            return;
        }
        
        if (estaInscrito(usuario, actividad)) {
            mostrarMensajeInscripcionExistente(actividad);
            return;
        }
        
        registrarInscripcion(usuario, actividad);
        procesarPuntosInscripcion(usuario, actividad);
    }
    
    private boolean estaInscrito(Usuario usuario, Actividad actividad) {
        List<Actividad> inscripciones = actividadesInscritas.get(usuario);
        return inscripciones != null && inscripciones.contains(actividad);
    }
    
    private void mostrarMensajeInscripcionExistente(Actividad actividad) {
        JOptionPane.showMessageDialog(null, 
            "Ya estás inscrito en esta actividad: " + actividad.getNombre() +
            "\nPuedes participar en otras actividades disponibles.");
    }
    
    private void registrarInscripcion(Usuario usuario, Actividad actividad) {
        actividadesInscritas.get(usuario).add(actividad);
    }
    
    private void procesarPuntosInscripcion(Usuario usuario, Actividad actividad) {
        if (actividad.getTipo().equals("ACTIVIDAD")) {
            usuario.agregarPuntos(actividad.getPuntos());
            usuario.registrarActividadEnHistorial(actividad.getNombre(), actividad.getPuntos());
            mostrarMensajeInscripcionExitosa(usuario, actividad);
        } else {
            usuario.registrarActividadSinPuntos("Unido a: " + actividad.getNombre());
            mostrarMensajeUnionJuego(actividad);
        }
    }
    
    private void mostrarMensajeInscripcionExitosa(Usuario usuario, Actividad actividad) {
        String mensaje =
            "Inscripción exitosa\n\n" +
            "Actividad: " + actividad.getNombre() + 
            "\nLugar: " + actividad.getLugar() +
            "\nPuntos ganados: +" + actividad.getPuntos() +
            "\nTotal acumulado: " + usuario.getPuntos() + " puntos";
        JOptionPane.showMessageDialog(null, mensaje);
    }
    
    private void mostrarMensajeUnionJuego(Actividad actividad) {
        String mensaje =
            "Te has unido al juego\n\n" +
            "Juego: " + actividad.getNombre() + 
            "\nLugar: " + actividad.getLugar() +
            "\nJuega para ganar puntos!";
        JOptionPane.showMessageDialog(null, mensaje);
    }
    
    // ========== SISTEMA DE JUEGOS ==========
    
    public void jugarRuleta(Usuario usuario, Actividad ruleta, JFrame parent) {
        if (!esJuegoValido(usuario, ruleta) || !ruleta.getNombre().contains("Ruleta")) {
            JOptionPane.showMessageDialog(parent, "Juego no disponible");
            return;
        }
        
        int puntosGanados = ruleta.jugarRuleta(usuario);
        mostrarResultadoRuleta(parent, ruleta, puntosGanados, usuario.getPuntos());
    }
    
    public void jugarApuesta(Usuario usuario, Actividad apuesta, int puntosApostados, JFrame parent) {
        if (!esJuegoValido(usuario, apuesta) || !esJuegoDeApuestas(apuesta)) {
            JOptionPane.showMessageDialog(parent, "Juego de apuestas no disponible");
            return;
        }
        
        int resultado = apuesta.jugarApuesta(usuario, puntosApostados);
        mostrarResultadoApuesta(parent, apuesta, resultado, usuario.getPuntos());
    }
    
    public void jugarTrivia(Usuario usuario, JFrame parent) {
        if (usuario != null) {
            usuario.agregarPuntos(50);
            usuario.registrarActividadEnHistorial("Trivia UNAB Completada", 50);
            mostrarResultadoJuego(parent, "Trivia UNAB Completada", 50, usuario.getPuntos());
        }
    }
    
    public void jugarAdivinanzas(Usuario usuario, JFrame parent) {
        if (usuario != null) {
            usuario.agregarPuntos(40);
            usuario.registrarActividadEnHistorial("Adivinanzas UNAB Completadas", 40);
            mostrarResultadoJuego(parent, "Adivinanzas Completadas", 40, usuario.getPuntos());
        }
    }
    
    private boolean esJuegoValido(Usuario usuario, Actividad juego) {
        return usuario != null && juego != null && juego.getTipo().equals("JUEGO");
    }
    
    private boolean esJuegoDeApuestas(Actividad apuesta) {
        return apuesta.getNombre().contains("Apuesta") || 
               apuesta.getNombre().contains("Poker") || 
               apuesta.getNombre().contains("Ruleta Clásica");
    }
    
    // ========== MENSAJES ==========
    
    private void mostrarResultadoRuleta(JFrame parent, Actividad ruleta, int puntosGanados, int totalPuntos) {
        String mensaje = "" + ruleta.getNombre() + "\n\n";
        
        if (puntosGanados > 0) {
            mensaje +=
                "Felicidades!\n" +
                "Has ganado: " + puntosGanados + " puntos\n" +
                "Nuevo total: " + totalPuntos + "\n\n" +
                "Sigue participando para ganar más";
        } else {
            mensaje +=
                "Buen intento\n" +
                "La ruleta sigue girando...\n\n" +
                "Sigue participando para ganar puntos";
        }
        
        JOptionPane.showMessageDialog(parent, mensaje);
    }
    
    private void mostrarResultadoApuesta(JFrame parent, Actividad apuesta, int resultado, int totalPuntos) {
        String mensaje = "" + apuesta.getNombre() + "\n\n";
        
        if (resultado == -1) {
            mensaje +=
                "No tienes suficientes puntos para apostar\n" +
                "Puntos actuales: " + totalPuntos + "\n\n" +
                "Participa en actividades para ganar más puntos";
        } else if (resultado > 0) {
            mensaje +=
                "Ganaste\n" +
                "Ganancia: +" + resultado + " puntos\n" +
                "Nuevo total: " + totalPuntos + "\n\n";
        } else {
            mensaje +=
                "Mejor suerte la próxima vez\n" +
                "Pérdida: " + (-resultado) + " puntos\n" +
                "Nuevo total: " + totalPuntos + "\n\n";
        }
        
        JOptionPane.showMessageDialog(parent, mensaje);
    }
    
    private void mostrarResultadoJuego(JFrame parent, String nombreJuego, int puntosGanados, int totalPuntos) {
        String mensaje =
            nombreJuego + "\n\n" +
            "Completado exitosamente\n" +
            "Puntos ganados: +" + puntosGanados + "\n" +
            "Total acumulado: " + totalPuntos + " puntos\n\n" +
            "Sigue jugando para ganar más";
        
        JOptionPane.showMessageDialog(parent, mensaje);
    }
    
    // ========== OBTENCIÓN DE DATOS ==========
    
    public List<Actividad> getActividades() { return new ArrayList<>(actividades); }
    public List<Comentario> getComentarios() { return new ArrayList<>(comentarios); }
    public List<Usuario> getTodosUsuarios() { return new ArrayList<>(usuarios); }
    public List<Actividad> getActividadesInscritas(Usuario usuario) { return new ArrayList<>(actividadesInscritas.getOrDefault(usuario, new ArrayList<>())); }
    public int getUsuariosActivos() { return usuarios.size(); }
    public int getEventosValidados() { return actividades.size(); }
    public int getPuntosTotales() { return usuarios.stream().mapToInt(Usuario::getPuntos).sum(); }
    
    // ========== FILTROS ==========
    
    public List<Actividad> getActividadesAcademicas() { return filtrarActividadesPorCategoria("Académico"); }
    public List<Actividad> getActividadesCulturales() { return filtrarActividadesPorCategoria("Cultural"); }
    public List<Actividad> getActividadesDeportivas() { return filtrarActividadesPorCategoria("Deportes"); }
    public List<Actividad> getJuegosRuleta() { return filtrarActividadesPorNombre("Ruleta"); }
    
    public List<Actividad> getJuegosApuestas() {
        List<Actividad> apuestas = new ArrayList<>();
        for (Actividad actividad : actividades) {
            if (actividad.getTipo().equals("JUEGO") &&
                (actividad.getNombre().contains("Apuesta") || 
                 actividad.getNombre().contains("Poker") || 
                 actividad.getNombre().contains("Ruleta Clásica"))) {
                apuestas.add(actividad);
            }
        }
        return apuestas;
    }
    
    public List<Actividad> getOtrosJuegos() {
        List<Actividad> otros = new ArrayList<>();
        for (Actividad actividad : actividades) {
            if (actividad.getTipo().equals("JUEGO") && 
                !actividad.getNombre().contains("Ruleta") && 
                !actividad.getNombre().contains("Apuesta") && 
                !actividad.getNombre().contains("Poker")) {
                otros.add(actividad);
            }
        }
        return otros;
    }
    
    private List<Actividad> filtrarActividadesPorCategoria(String categoria) {
        List<Actividad> filtradas = new ArrayList<>();
        for (Actividad actividad : actividades) {
            if (actividad.getCategoria().equals(categoria) && actividad.getTipo().equals("ACTIVIDAD")) {
                filtradas.add(actividad);
            }
        }
        return filtradas;
    }
    
    private List<Actividad> filtrarActividadesPorNombre(String nombre) {
        List<Actividad> filtradas = new ArrayList<>();
        for (Actividad actividad : actividades) {
            if (actividad.getNombre().contains(nombre) && actividad.getTipo().equals("JUEGO")) {
                filtradas.add(actividad);
            }
        }
        return filtradas;
    }
    
    // ========== MÉTODOS EXTRA ==========
    
    public void gestionarUsuarios() {
        StringBuilder usuariosInfo = new StringBuilder();
        usuariosInfo.append("GESTIÓN DE USUARIOS - Play&Win UNAB\n\n");
        usuariosInfo.append("Total de usuarios registrados: ").append(usuarios.size()).append("\n\n");
        
        for (Usuario usuario : usuarios) {
            usuariosInfo.append("--------------------------------------------\n");
            usuariosInfo.append(usuario.toDetailedString()).append("\n");
        }
        
        JTextArea textArea = new JTextArea(usuariosInfo.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        
        JOptionPane.showMessageDialog(null, scrollPane, "Gestión de Usuarios", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void confirmarCerrarSesion() {
        int confirmacion = JOptionPane.showConfirmDialog(null,
            "¿Está seguro de que desea cerrar sesión?\n\n" +
            "Se perderán los datos no guardados en la sesión actual.",
            "Cerrar Sesión - Play&Win UNAB",
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null, 
                "Sesión cerrada exitosamente\n\n" +
                "Gracias por usar Play&Win UNAB\n" +
                "Vuelve pronto!",
                "Sesión Cerrada", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    public void exportarHistorialCSV(Usuario usuario) {
        if (usuario == null) {
            JOptionPane.showMessageDialog(null, 
                "No hay usuario seleccionado", 
                "Error de Exportación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (usuario.getHistorialActividades().isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                "No hay datos para exportar\n\nEl usuario no tiene actividades registradas en su historial.",
                "Sin Datos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            String nombreArchivo = "historial_" + usuario.getNombre().replace(" ", "_") + ".csv";
            FileWriter writer = new FileWriter(nombreArchivo);
            
            writer.write("Actividad,Fecha,Puntos Ganados\n");
            
            int totalPuntos = 0;
            for (String registro : usuario.getHistorialActividades()) {
                String[] partes = registro.split(" - ");
                if (partes.length >= 3) {
                    String actividad = partes[0].replace("\"", "\"\"");
                    String fecha = partes[1];
                    String puntos = partes[2];
                    
                    writer.write(String.format("\"%s\",%s,%s\n", actividad, fecha, puntos));
                    totalPuntos += Integer.parseInt(puntos);
                }
            }
            
            writer.close();
            
            JOptionPane.showMessageDialog(null,
                "Historial exportado exitosamente\n\n" +
                "Archivo: " + nombreArchivo + "\n" +
                "Registros: " + usuario.getHistorialActividades().size() + " actividades\n" +
                "Puntos totales: " + totalPuntos +
                "\n\nEl archivo se guardó en la carpeta del proyecto.",
                "Exportación Completa", JOptionPane.INFORMATION_MESSAGE);
                
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, 
                "Error al exportar el historial:\n" + e.getMessage(),
                "Error de Exportación", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void agregarComentario(String usuario, String texto, String juego) {
        comentarios.add(0, new Comentario(usuario, texto, juego)); 
    }
    
    public List<Comentario> getComentariosRecientes(int cantidad) {
        return comentarios.subList(0, Math.min(cantidad, comentarios.size()));
    }
    
    public int getTotalPuntosUsuario(String correo) {
        Usuario usuario = buscarUsuarioPorCorreo(correo);
        return usuario != null ? usuario.getPuntos() : 0;
    }
    public Actividad[] getTodasActividades() {

        throw new UnsupportedOperationException("Unimplemented method 'getTodasActividades'");
    }
    public void mostrarDialogoRegistro() {

        throw new UnsupportedOperationException("Unimplemented method 'mostrarDialogoRegistro'");
    }
}