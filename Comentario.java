import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Comentario {
    // Información del comentario
    private String usuario;
    private String texto;
    private String juego;
    private LocalDateTime fechaHora;
    
    // Constantes
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final DateTimeFormatter FORMATO_CORTO = DateTimeFormatter.ofPattern("dd/MM");
    private static final int MINUTOS_EN_HORA = 60;
    private static final int MINUTOS_EN_DIA = 1440;
    private static final int MINUTOS_EN_SEMANA = 10080;
    
    // Constructores
    public Comentario(String usuario, String texto, String juego, int minutos) {
        this.usuario = usuario;
        this.texto = texto;
        this.juego = juego;
        this.fechaHora = LocalDateTime.now().minusMinutes(minutos);
    }
    
    public Comentario(String usuario, String texto, String juego) {
        this(usuario, texto, juego, 0);
    }
    
    public Comentario(String usuario, String texto, String juego, LocalDateTime fechaHora) {
        this.usuario = usuario;
        this.texto = texto;
        this.juego = juego;
        this.fechaHora = fechaHora;
    }
    
    // ========== MÉTODOS DE TIEMPO ==========
    
    public int getMinutosDesdePublicacion() {
        return (int) ChronoUnit.MINUTES.between(fechaHora, LocalDateTime.now());
    }
    
    public String getTiempoRelativo() {
        int minutos = getMinutosDesdePublicacion();
        
        if (minutos < 1) {
            return "Ahora mismo";
        } else if (minutos < MINUTOS_EN_HORA) {
            return String.format("Hace %d minuto%s", minutos, minutos != 1 ? "s" : "");
        } else if (minutos < MINUTOS_EN_DIA) {
            int horas = minutos / MINUTOS_EN_HORA;
            return String.format("Hace %d hora%s", horas, horas != 1 ? "s" : "");
        } else if (minutos < MINUTOS_EN_SEMANA) {
            int dias = minutos / MINUTOS_EN_DIA;
            return String.format("Hace %d día%s", dias, dias != 1 ? "s" : "");
        } else {
            return fechaHora.format(FORMATO_CORTO);
        }
    }
    
    public String getFechaFormateada() {
        return fechaHora.format(FORMATO_FECHA);
    }
    
    public String getFechaCorta() {
        return fechaHora.format(FORMATO_CORTO);
    }
    
    public boolean esReciente() {
        return getMinutosDesdePublicacion() <= 30; // Menos de 30 minutos
    }
    
    public boolean esDeHoy() {
        return fechaHora.toLocalDate().equals(LocalDateTime.now().toLocalDate());
    }
    
    public boolean esDeEstaSemana() {
        return getMinutosDesdePublicacion() <= MINUTOS_EN_SEMANA;
    }
    
    // ========== VALIDACIONES ==========
    
    public boolean contieneTexto(String busqueda) {
        if (busqueda == null || busqueda.trim().isEmpty()) {
            return false;
        }
        
        String busquedaLower = busqueda.toLowerCase();
        return (usuario != null && usuario.toLowerCase().contains(busquedaLower)) ||
               (texto != null && texto.toLowerCase().contains(busquedaLower)) ||
               (juego != null && juego.toLowerCase().contains(busquedaLower));
    }
    
    public boolean esDelJuego(String nombreJuego) {
        if (nombreJuego == null || juego == null) {
            return false;
        }
        return juego.equalsIgnoreCase(nombreJuego);
    }
    
    public boolean esDelUsuario(String nombreUsuario) {
        if (nombreUsuario == null || usuario == null) {
            return false;
        }
        return usuario.equalsIgnoreCase(nombreUsuario);
    }
    
    public boolean esValido() {
        return usuario != null && !usuario.trim().isEmpty() &&
               texto != null && !texto.trim().isEmpty() &&
               juego != null && !juego.trim().isEmpty() &&
               fechaHora != null;
    }
    
    // ========== GETTERS ==========
    
    public String getUsuario() { 
        return usuario != null ? usuario : "Usuario desconocido"; 
    }
    
    public String getTexto() { 
        return texto != null ? texto : ""; 
    }
    
    public String getJuego() { 
        return juego != null ? juego : "Juego desconocido"; 
    }
    
    public LocalDateTime getFechaHora() { 
        return fechaHora; 
    }
    
    public int getMinutos() {
        return getMinutosDesdePublicacion();
    }
    
    // ========== SETTERS CON VALIDACIÓN ==========
    
    public void setUsuario(String usuario) {
        if (usuario != null && !usuario.trim().isEmpty()) {
            this.usuario = usuario.trim();
        }
    }
    
    public void setTexto(String texto) {
        if (texto != null && !texto.trim().isEmpty()) {
            this.texto = texto.trim();
        }
    }
    
    public void setJuego(String juego) {
        if (juego != null && !juego.trim().isEmpty()) {
            this.juego = juego.trim();
        }
    }
    
    public void setFechaHora(LocalDateTime fechaHora) {
        if (fechaHora != null) {
            this.fechaHora = fechaHora;
        }
    }
    
    // ========== MÉTODOS DE REPRESENTACIÓN ==========
    
    @Override
    public String toString() {
        return String.format("%s: \"%s\" [%s] %s", 
            getUsuario(), getTexto(), getJuego(), getTiempoRelativo());
    }
    
    public String toDetailedString() {
        return String.format(
            "Usuario: %s\nJuego: %s\nComentario: %s\nFecha: %s\nHace: %s",
            getUsuario(), getJuego(), getTexto(), getFechaFormateada(), getTiempoRelativo()
        );
    }
    
    public String toCSVString() {
        return String.format("%s,\"%s\",%s,%s",
            getUsuario(), getTexto().replace("\"", "\"\""), getJuego(), getFechaFormateada()
        );
    }
    
    public String toHTMLString() {
        return String.format(
            "<div class='comentario'><strong>%s</strong>: %s<br><small>%s - %s</small></div>",
            getUsuario(), getTexto(), getJuego(), getTiempoRelativo()
        );
    }
    
    public String toTarjetaString() {
        return String.format(
            "┌─ COMENTARIO ──────────────────┐\n" +
            "│ %-25s │\n" +
            "│ %-25s │\n" +
            "│ %-25s │\n" +
            "│ %-25s │\n" +
            "└────────────────────────────────┘",
            "Usuario: " + getUsuario(),
            "Juego: " + (getJuego().length() > 25 ? getJuego().substring(0, 22) + "..." : getJuego()),
            "Comentario: " + (getTexto().length() > 25 ? getTexto().substring(0, 22) + "..." : getTexto()),
            "Hace: " + getTiempoRelativo()
        );
    }
    
    // ========== MÉTODOS DE COMPARACIÓN ==========
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Comentario that = (Comentario) obj;
        return usuario.equals(that.usuario) &&
               texto.equals(that.texto) &&
               juego.equals(that.juego) &&
               fechaHora.equals(that.fechaHora);
    }
    
    @Override
    public int hashCode() {
        int result = usuario.hashCode();
        result = 31 * result + texto.hashCode();
        result = 31 * result + juego.hashCode();
        result = 31 * result + fechaHora.hashCode();
        return result;
    }
    
    // ========== MÉTODOS DE UTILIDAD ==========
    
    public String getResumen(int maxLongitud) {
        if (texto == null) {
            return "";
        }
        
        if (texto.length() <= maxLongitud) {
            return texto;
        }
        
        return texto.substring(0, maxLongitud - 3) + "...";
    }
    
    public boolean esSpam() {
        if (texto == null) return false;
        
        // Detección básica de spam (puede mejorarse)
        String textoLower = texto.toLowerCase();
        return textoLower.contains("http://") ||
               textoLower.contains("https://") ||
               textoLower.contains("www.") ||
               texto.length() > 500 || // Comentarios muy largos
               textoLower.matches(".*[0-9]{10,}.*"); // Muchos números (posible teléfono)
    }
    
    public int getLongitudTexto() {
        return texto != null ? texto.length() : 0;
    }
    
    public boolean esPositivo() {
        if (texto == null) return true;
        
        String textoLower = texto.toLowerCase();
        return textoLower.contains("excelente") ||
               textoLower.contains("increíble") ||
               textoLower.contains("genial") ||
               textoLower.contains("fantástico") ||
               textoLower.contains("maravilloso") ||
               textoLower.contains("recomiendo") ||
               textoLower.contains("me encanta");
    }
    
    public String getEmojiSentimiento() {
        if (esPositivo()) {
            return "Positivo";
        } else if (texto != null && (
            texto.toLowerCase().contains("mal") ||
            texto.toLowerCase().contains("terrible") ||
            texto.toLowerCase().contains("horrible") ||
            texto.toLowerCase().contains("odio"))) {
            return "Negativo";
        } else {
            return "Neutral";
        }
    }
}