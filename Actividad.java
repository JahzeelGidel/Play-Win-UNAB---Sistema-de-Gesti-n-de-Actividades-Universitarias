import java.util.Arrays;
import java.util.Random;

public class Actividad {
    private String nombre;
    private String lugar;
    private int puntos;
    private String categoria;
    private String tipo; // "ACTIVIDAD" o "JUEGO"
    
    // Constructor para actividades normales
    public Actividad(String nombre, String lugar, int puntos, String categoria) {
        this.nombre = nombre;
        this.lugar = lugar;
        this.puntos = puntos;
        this.categoria = categoria;
        this.tipo = "ACTIVIDAD";
    }
    
    // Constructor para juegos
    public Actividad(String nombre, String lugar, int puntos, String categoria, String tipo) {
        this.nombre = nombre;
        this.lugar = lugar;
        this.puntos = puntos;
        this.categoria = categoria;
        this.tipo = tipo;
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public String getLugar() {
        return lugar;
    }
    
    public int getPuntos() {
        return puntos;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    // Método para juegos de ruleta - simula una ruleta de premios
    public int jugarRuleta(Usuario usuario) {
        if (!this.nombre.contains("Ruleta")) {
            return 0;
        }
        
        Random random = new Random();
        int resultado = random.nextInt(100) + 1;
        int puntosGanados = 0;
        String premio = "";
        
        if (resultado <= 5) { // 5% de probabilidad - PREMIO MAYOR
            puntosGanados = 500;
            premio = "🎯 PREMIO MAYOR! +500 PUNTOS";
        } else if (resultado <= 20) { // 15% de probabilidad - GRAN PREMIO
            puntosGanados = 200;
            premio = "⭐ GRAN PREMIO! +200 PUNTOS";
        } else if (resultado <= 50) { // 30% de probabilidad - BUENA SUERTE
            puntosGanados = 100;
            premio = "🔥 BUENA SUERTE! +100 PUNTOS";
        } else if (resultado <= 80) { // 30% de probabilidad - PREMIO REGULAR
            puntosGanados = 50;
            premio = "👍 PREMIO REGULAR! +50 PUNTOS";
        } else { // 20% de probabilidad - PEQUEÑO PREMIO
            puntosGanados = 10;
            premio = "👌 PEQUEÑO PREMIO! +10 PUNTOS";
        }
        
        usuario.agregarPuntos(puntosGanados);
        usuario.registrarActividadEnHistorial(this.nombre + " - " + premio, puntosGanados);
        return puntosGanados;
    }
    
    // Método para juegos de apuestas
    public int jugarApuesta(Usuario usuario, int puntosApostados) {
        if (!this.nombre.contains("Apuesta") && !this.nombre.contains("Poker")) {
            return 0;
        }
        
        if (usuario.getPuntos() < puntosApostados) {
            return -1; // No tiene suficientes puntos
        }
        
        Random random = new Random();
        boolean gana = random.nextBoolean();
        
        if (gana) {
            int ganancia = puntosApostados * 2;
            usuario.agregarPuntos(ganancia);
            usuario.registrarActividadEnHistorial(this.nombre + " (GANADA)", ganancia);
            return ganancia;
        } else {
            usuario.restarPuntos(puntosApostados);
            usuario.registrarActividadEnHistorial(this.nombre + " (PERDIDA)", -puntosApostados);
            return -puntosApostados;
        }
    }
    
    @Override
    public String toString() {
        String emoji = "";
        if (tipo.equals("JUEGO")) {
            if (nombre.contains("Ruleta")) emoji = "🎰 ";
            else if (nombre.contains("Apuesta")) emoji = "💰 ";
            else if (nombre.contains("Trivia")) emoji = "🎯 ";
            else if (nombre.contains("Adivinanza")) emoji = "🔍 ";
            else if (nombre.contains("Memoria")) emoji = "🧠 ";
            else if (nombre.contains("Puzzle")) emoji = "🧩 ";
            else if (nombre.contains("Poker")) emoji = "🃏 ";
            else emoji = "🎮 ";
        } else {
            if (categoria.equals("Deportes")) emoji = "⚽ ";
            else if (categoria.equals("Cultural")) emoji = "🎭 ";
            else if (categoria.equals("Académico")) emoji = "📚 ";
            else if (categoria.equals("Gaming")) emoji = "🎮 ";
            else emoji = "📅 ";
        }
        
        return emoji + nombre + " (" + lugar + ") - " + puntos + " puntos - " + categoria + 
               (tipo.equals("JUEGO") ? " - 🎮 JUEGO" : "");
    }
    
    // Método para obtener descripción detallada
    public String getDescripcionCompleta() {
        return String.format(
            "🎯 %s\n📍 Lugar: %s\n💰 Puntos: %d\n📂 Categoría: %s\n🎮 Tipo: %s",
            nombre, lugar, puntos, categoria, tipo
        );
    }
    
    // Método estático para obtener todas las actividades y juegos disponibles
    public static Actividad[] obtenerTodasActividades() {
        return new Actividad[] {
            // ACTIVIDADES ACADÉMICAS
            new Actividad("Taller de Programación Avanzada", "Bloque C - Lab 301", 80, "Académico"),
            new Actividad("Charla de Inteligencia Artificial", "Auditorio Principal", 60, "Académico"),
            new Actividad("Feria de Proyectos Ingeniería", "Plazoleta de Ingeniería", 100, "Académico"),
            new Actividad("Seminario de Investigación", "Sala de Conferencias", 70, "Académico"),
            new Actividad("Workshop de Robótica", "Laboratorio de Robótica", 90, "Académico"),
            new Actividad("Maratón de Matemáticas", "Aula Magna", 120, "Académico"),
            
            // ACTIVIDADES CULTURALES
            new Actividad("Festival de Teatro Universitario", "Teatro UNAB", 50, "Cultural"),
            new Actividad("Noche de Talentos", "Auditorio Cultural", 40, "Cultural"),
            new Actividad("Exposición de Arte Digital", "Galería Central", 35, "Cultural"),
            new Actividad("Concierto Sinfónico", "Sala de Conciertos", 60, "Cultural"),
            new Actividad("Taller de Fotografía", "Estudio Fotográfico", 45, "Cultural"),
            new Actividad("Festival de Cine Universitario", "Cine Club", 55, "Cultural"),
            
            // ACTIVIDADES DEPORTIVAS
            new Actividad("Torneo de Fútbol Intercarreras", "Estadio UNAB", 150, "Deportes"),
            new Actividad("Competencia de Natación", "Piscina Olímpica", 100, "Deportes"),
            new Actividad("Maratón UNAB 10K", "Circuito Universitario", 200, "Deportes"),
            new Actividad("Torneo de Baloncesto", "Coliseo Deportivo", 120, "Deportes"),
            new Actividad("Clase de Yoga Masiva", "Jardín Principal", 30, "Deportes"),
            new Actividad("Competencia de Ajedrez", "Sala de Juegos", 80, "Deportes"),
            
            // JUEGOS DE RULETA Y APUESTAS
            new Actividad("Ruleta de la Fortuna", "Casino UNAB", 0, "Gaming", "JUEGO"),
            new Actividad("Ruleta de Preguntas", "Sala de Trivias", 0, "Gaming", "JUEGO"),
            new Actividad("Ruleta Temática UNAB", "Zona Gaming", 0, "Gaming", "JUEGO"),
            new Actividad("Ruleta de Premios", "Lounge Estudiantil", 0, "Gaming", "JUEGO"),
            new Actividad("Ruleta Extrema", "Área de Juegos", 0, "Gaming", "JUEGO"),
            
            // JUEGOS DE APUESTAS
            new Actividad("Apuestas Express", "Casino UNAB", 0, "Gaming", "JUEGO"),
            new Actividad("Apuestas Deportivas", "Bar Deportivo", 0, "Gaming", "JUEGO"),
            new Actividad("Poker Texas Hold'em", "Sala de Cartas", 0, "Gaming", "JUEGO"),
            new Actividad("Ruleta Clásica", "Casino Premium", 0, "Gaming", "JUEGO"),
            new Actividad("Apuestas Académicas", "Sala de Retos", 0, "Gaming", "JUEGO"),
            
            // OTROS JUEGOS
            new Actividad("Trivia UNAB Premium", "Sala de Trivias", 50, "Gaming", "JUEGO"),
            new Actividad("Adivinanzas Extremas", "Zona de Retos", 40, "Gaming", "JUEGO"),
            new Actividad("Memoria Fotográfica", "Sala de Memoria", 60, "Gaming", "JUEGO"),
            new Actividad("Puzzle Challenge", "Área de Puzzles", 75, "Gaming", "JUEGO"),
            new Actividad("Carrera de Puntos", "Zona Gaming", 0, "Gaming", "JUEGO"),
            new Actividad("Torneo de Videojuegos", "Laboratorio Gaming", 200, "Gaming", "JUEGO"),
            new Actividad("Feria de Juegos", "Plazoleta Central", 25, "Gaming", "JUEGO"),
            
            // ACTIVIDADES ESPECIALES
            new Actividad("Hackathon UNAB", "Centro de Innovación", 300, "Académico"),
            new Actividad("Gala de Premiación", "Auditorio Principal", 150, "Cultural"),
            new Actividad("Olimpiadas UNAB", "Complejo Deportivo", 250, "Deportes"),
            new Actividad("Fiesta de Integración", "Jardín Principal", 50, "Cultural"),
            new Actividad("Simposio Internacional", "Centro de Convenciones", 180, "Académico")
        };
    }
    
    // Método para obtener solo juegos de ruleta
    public static Actividad[] obtenerRuletas() {
        Actividad[] todas = obtenerTodasActividades();
        return Arrays.stream(todas)
                .filter(a -> a.getNombre().contains("Ruleta") && a.getTipo().equals("JUEGO"))
                .toArray(Actividad[]::new);
    }
    
    // Método para obtener solo juegos de apuestas
    public static Actividad[] obtenerApuestas() {
        Actividad[] todas = obtenerTodasActividades();
        return Arrays.stream(todas)
                .filter(a -> (a.getNombre().contains("Apuesta") || 
                             a.getNombre().contains("Poker") || 
                             a.getNombre().contains("Ruleta Clásica")) && 
                             a.getTipo().equals("JUEGO"))
                .toArray(Actividad[]::new);
    }
    
    // Método para obtener actividades por categoría
    public static Actividad[] obtenerPorCategoria(String categoria) {
        Actividad[] todas = obtenerTodasActividades();
        return Arrays.stream(todas)
                .filter(a -> a.getCategoria().equals(categoria) && a.getTipo().equals("ACTIVIDAD"))
                .toArray(Actividad[]::new);
    }
    
    // Método para obtener solo juegos
    public static Actividad[] obtenerJuegos() {
        Actividad[] todas = obtenerTodasActividades();
        return Arrays.stream(todas)
                .filter(a -> a.getTipo().equals("JUEGO"))
                .toArray(Actividad[]::new);
    }
    
    // Método para obtener actividades normales (no juegos)
    public static Actividad[] obtenerActividadesNormales() {
        Actividad[] todas = obtenerTodasActividades();
        return Arrays.stream(todas)
                .filter(a -> a.getTipo().equals("ACTIVIDAD"))
                .toArray(Actividad[]::new);
    }
    
    // Método para buscar actividades por nombre
    public static Actividad[] buscarPorNombre(String nombre) {
        Actividad[] todas = obtenerTodasActividades();
        return Arrays.stream(todas)
                .filter(a -> a.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .toArray(Actividad[]::new);
    }
    
    // Método para obtener actividades con más puntos
    public static Actividad[] obtenerTopActividades(int cantidad) {
        Actividad[] todas = obtenerTodasActividades();
        return Arrays.stream(todas)
                .filter(a -> a.getTipo().equals("ACTIVIDAD"))
                .sorted((a1, a2) -> Integer.compare(a2.getPuntos(), a1.getPuntos()))
                .limit(cantidad)
                .toArray(Actividad[]::new);
    }

    public String getCodigo() {
  
        throw new UnsupportedOperationException("Unimplemented method 'getCodigo'");
    }

    public void agregarComentario(Comentario c) {
 
        throw new UnsupportedOperationException("Unimplemented method 'agregarComentario'");
    }
}