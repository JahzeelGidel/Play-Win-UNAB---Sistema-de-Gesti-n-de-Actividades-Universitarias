import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nombre;
    private String correo;
    private String contrasena;
    private int puntos;
    private boolean admin;

    private List<String> historialActividades;
    private List<String> historialPuntos;

    private static final String SEPARADOR_HISTORIAL = " - ";

    public Usuario(String nombre, String correo, String contrasena, boolean admin) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.puntos = 0;
        this.admin = admin;
        this.historialActividades = new ArrayList<>();
        this.historialPuntos = new ArrayList<>();

        registrarActividadEnHistorial("Cuenta creada", 0);
    }

    // ----- GESTIÓN DE PUNTOS -----

    public void agregarPuntos(int puntos) {
        if (puntos > 0) {
            this.puntos += puntos;
            registrarPuntosEnHistorial(puntos);
        }
    }

    public void restarPuntos(int puntos) {
        if (puntos > 0 && this.puntos >= puntos) {
            this.puntos -= puntos;
            registrarPuntosEnHistorial(-puntos);
        }
    }

    public void setPuntos(int puntos) {
        if (puntos >= 0) {
            this.puntos = puntos;
        }
    }

    public void resetearPuntos() {
        this.puntos = 0;
        this.historialPuntos.clear();
        this.historialActividades.clear();
        registrarActividadEnHistorial("Puntos reseteados", 0);
    }

    // ----- HISTORIAL -----

    public void registrarActividadEnHistorial(String nombreActividad, int puntosGanados) {
        String fecha = LocalDate.now().toString();
        String registro = nombreActividad + SEPARADOR_HISTORIAL + fecha + SEPARADOR_HISTORIAL + puntosGanados;
        historialActividades.add(registro);

        if (puntosGanados > 0) {
            registrarPuntosEnHistorial(puntosGanados);
        }
    }

    public void registrarPuntosEnHistorial(int puntos) {
        String fecha = LocalDate.now().toString();
        String registro = fecha + SEPARADOR_HISTORIAL + puntos;
        historialPuntos.add(registro);
    }

    public void registrarActividadSinPuntos(String nombreActividad) {
        String fecha = LocalDate.now().toString();
        String registro = nombreActividad + SEPARADOR_HISTORIAL + fecha + SEPARADOR_HISTORIAL + "0";
        historialActividades.add(registro);
    }

    // ----- CONSULTAS -----

    public int getPuntosTotalesHistorial() {
        int total = 0;
        for (String registro : historialPuntos) {
            try {
                String[] partes = registro.split(SEPARADOR_HISTORIAL);
                if (partes.length >= 2) {
                    total += Integer.parseInt(partes[1].trim());
                }
            } catch (NumberFormatException e) { }
        }
        return total;
    }

    public int getCantidadActividadesCompletadas() {
        return historialActividades.size();
    }

    public String getFechaUltimaActividad() {
        if (historialActividades.isEmpty()) return "Nunca";

        String ultimoRegistro = historialActividades.get(historialActividades.size() - 1);
        String[] partes = ultimoRegistro.split(SEPARADOR_HISTORIAL);
        if (partes.length >= 2) {
            String[] fechaParts = partes[1].split("-");
            if (fechaParts.length == 3) {
                return fechaParts[2] + "/" + fechaParts[1] + "/" + fechaParts[0];
            }
            return partes[1];
        }
        return "Desconocida";
    }

    public boolean haRealizadoActividad(String nombreActividad) {
        for (String registro : historialActividades) {
            if (registro.toLowerCase().contains(nombreActividad.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public List<String> getUltimasActividades(int cantidad) {
        int start = Math.max(0, historialActividades.size() - cantidad);
        return new ArrayList<>(historialActividades.subList(start, historialActividades.size()));
    }

    // ----- VALIDACIONES -----

    public boolean validarContrasena(String contrasena) {
        return this.contrasena.equals(contrasena);
    }

    public boolean esCorreoValido() {
        return correo != null && correo.contains("@") && correo.endsWith(".edu.co");
    }

    public boolean puedeInscribirse() {
        return puntos >= 0;
    }

    // ----- GETTERS / SETTERS -----

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getContrasena() { return contrasena; }
    public int getPuntos() { return puntos; }
    public boolean isAdmin() { return admin; }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) this.nombre = nombre.trim();
    }

    public void setCorreo(String correo) {
        if (correo != null && correo.contains("@")) this.correo = correo.toLowerCase().trim();
    }

    public void setContrasena(String contrasena) {
        if (contrasena != null && contrasena.length() >= 6) this.contrasena = contrasena;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public List<String> getHistorialActividades() {
        return new ArrayList<>(historialActividades);
    }

    public List<String> getHistorialPuntos() {
        return new ArrayList<>(historialPuntos);
    }

    // ----- REPRESENTACIÓN -----

    @Override
    public String toString() {
        return String.format("%s (%s) - %d puntos%s", nombre, correo, puntos, admin ? " - ADMIN" : "");
    }

    public String toDetailedString() {
        return String.format(
            "Nombre: %s\nCorreo: %s\nPuntos: %d\nActividades completadas: %d\nAdministrador: %s\nUltima actividad: %s",
            nombre, correo, puntos, getCantidadActividadesCompletadas(), admin ? "Si" : "No", getFechaUltimaActividad()
        );
    }

    public String toCSVString() {
        return String.format("%s,%s,%d,%s,%d", nombre, correo, puntos, admin ? "admin" : "estudiante", getCantidadActividadesCompletadas());
    }

    public String getResumen() {
        return String.format(
            "%s | %s | %d puntos | %d actividades",
            nombre, correo, puntos, getCantidadActividadesCompletadas()
        );
    }

    // ----- COMPARACIÓN -----

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Usuario usuario = (Usuario) obj;
        return correo.equals(usuario.correo);
    }

    @Override
    public int hashCode() {
        return correo.hashCode();
    }

    // ----- LIMPIEZA -----

    public void limpiarHistorialActividades() {
        historialActividades.clear();
        registrarActividadEnHistorial("Historial limpiado", 0);
    }

    public void limpiarHistorialPuntos() {
        historialPuntos.clear();
    }

    public void limpiarTodoHistorial() {
        limpiarHistorialActividades();
        limpiarHistorialPuntos();
    }

    // ----- PROGRESO -----

    public double getProgresoMeta() {
        return Math.min((puntos / 100000.0) * 100, 100.0);
    }

    public String getNivel() {
        if (puntos >= 10000) return "Elite";
        if (puntos >= 5000) return "Avanzado";
        if (puntos >= 1000) return "Intermedio";
        return "Principiante";
    }

    public int getPuntosParaSiguienteNivel() {
        if (puntos < 1000) return 1000 - puntos;
        if (puntos < 5000) return 5000 - puntos;
        if (puntos < 10000) return 10000 - puntos;
        return 0;
    }

    public void inscribirActividad(String codigo) {
 
        throw new UnsupportedOperationException("Unimplemented method 'inscribirActividad'");
    }
}