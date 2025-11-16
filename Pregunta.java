import java.util.Arrays;

public class Pregunta {
    // Información de la pregunta
    private String texto;
    private String[] opciones;
    private int respuestaCorrecta;
    private String categoria;
    private int dificultad; // 1: Fácil, 2: Medio, 3: Difícil
    private int puntos;
    
    // Constantes
    public static final int DIFICULTAD_FACIL = 1;
    public static final int DIFICULTAD_MEDIA = 2;
    public static final int DIFICULTAD_DIFICIL = 3;
    
    public static final int PUNTOS_FACIL = 10;
    public static final int PUNTOS_MEDIO = 20;
    public static final int PUNTOS_DIFICIL = 30;

    // ========== CONSTRUCTORES ==========

    public Pregunta(String texto, String[] opciones, int respuestaCorrecta) {
        this(texto, opciones, respuestaCorrecta, "General", DIFICULTAD_MEDIA);
    }

    public Pregunta(String texto, String[] opciones, int respuestaCorrecta, String categoria, int dificultad) {
        validarParametros(texto, opciones, respuestaCorrecta, dificultad);
        
        this.texto = texto.trim();
        this.opciones = Arrays.copyOf(opciones, opciones.length);
        this.respuestaCorrecta = respuestaCorrecta;
        this.categoria = categoria != null ? categoria.trim() : "General";
        this.dificultad = dificultad;
        this.puntos = calcularPuntosPorDificultad(dificultad);
    }

    // ========== VALIDACIONES ==========

    private void validarParametros(String texto, String[] opciones, int respuestaCorrecta, int dificultad) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("El texto de la pregunta no puede estar vacío");
        }
        
        if (opciones == null || opciones.length < 2) {
            throw new IllegalArgumentException("Debe haber al menos 2 opciones");
        }
        
        if (respuestaCorrecta < 0 || respuestaCorrecta >= opciones.length) {
            throw new IllegalArgumentException("La respuesta correcta está fuera de rango");
        }
        
        if (dificultad < DIFICULTAD_FACIL || dificultad > DIFICULTAD_DIFICIL) {
            throw new IllegalArgumentException("Dificultad no válida");
        }
        
        // Validar que no haya opciones vacías
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i] == null || opciones[i].trim().isEmpty()) {
                throw new IllegalArgumentException("La opción " + (i + 1) + " no puede estar vacía");
            }
        }
    }

    // ========== MÉTODOS DE VALIDACIÓN ==========

    public boolean esRespuestaCorrecta(int respuesta) {
        return respuesta >= 0 && respuesta < opciones.length && respuesta == respuestaCorrecta;
    }

    public boolean esRespuestaValida(int respuesta) {
        return respuesta >= 0 && respuesta < opciones.length;
    }

    public boolean tieneOpcion(String opcion) {
        if (opcion == null) return false;
        
        for (String op : opciones) {
            if (op.equalsIgnoreCase(opcion.trim())) {
                return true;
            }
        }
        return false;
    }

    public boolean esDeCategoria(String categoria) {
        return this.categoria.equalsIgnoreCase(categoria);
    }

    // ========== MÉTODOS DE UTILIDAD ==========

    private int calcularPuntosPorDificultad(int dificultad) {
        switch (dificultad) {
            case DIFICULTAD_FACIL: return PUNTOS_FACIL;
            case DIFICULTAD_MEDIA: return PUNTOS_MEDIO;
            case DIFICULTAD_DIFICIL: return PUNTOS_DIFICIL;
            default: return PUNTOS_MEDIO;
        }
    }

    public String getTextoRespuestaCorrecta() {
        if (respuestaCorrecta >= 0 && respuestaCorrecta < opciones.length) {
            return opciones[respuestaCorrecta];
        }
        return "Respuesta no disponible";
    }

    public char getLetraRespuesta(int indice) {
        return (char) ('A' + indice);
    }

    public String getOpcionFormateada(int indice) {
        if (indice >= 0 && indice < opciones.length) {
            return getLetraRespuesta(indice) + ") " + opciones[indice];
        }
        return "Opción no válida";
    }

    // ========== GETTERS ==========

    public String getTexto() { 
        return texto; 
    }

    public String[] getOpciones() { 
        return Arrays.copyOf(opciones, opciones.length); 
    }

    public int getRespuestaCorrecta() { 
        return respuestaCorrecta; 
    }

    public String getCategoria() { 
        return categoria; 
    }

    public int getDificultad() { 
        return dificultad; 
    }

    public int getPuntos() { 
        return puntos; 
    }

    public int getNumeroOpciones() {
        return opciones.length;
    }

    // ========== SETTERS CON VALIDACIÓN ==========

    public void setTexto(String texto) {
        if (texto != null && !texto.trim().isEmpty()) {
            this.texto = texto.trim();
        }
    }

    public void setOpciones(String[] opciones) {
        if (opciones != null && opciones.length >= 2) {
            this.opciones = Arrays.copyOf(opciones, opciones.length);
        }
    }

    public void setRespuestaCorrecta(int respuestaCorrecta) {
        if (respuestaCorrecta >= 0 && respuestaCorrecta < opciones.length) {
            this.respuestaCorrecta = respuestaCorrecta;
        }
    }

    public void setCategoria(String categoria) {
        if (categoria != null && !categoria.trim().isEmpty()) {
            this.categoria = categoria.trim();
        }
    }

    public void setDificultad(int dificultad) {
        if (dificultad >= DIFICULTAD_FACIL && dificultad <= DIFICULTAD_DIFICIL) {
            this.dificultad = dificultad;
            this.puntos = calcularPuntosPorDificultad(dificultad);
        }
    }

    // ========== MÉTODOS DE REPRESENTACIÓN ==========

    @Override
    public String toString() {
        return String.format("Pregunta: %s [%s - Dificultad: %d - Puntos: %d]", 
            texto, categoria, dificultad, puntos);
    }

    public String toDetailedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("❓ Pregunta: ").append(texto).append("\n");
        sb.append("📂 Categoría: ").append(categoria).append("\n");
        sb.append("🎯 Dificultad: ").append(dificultad).append("\n");
        sb.append("💰 Puntos: ").append(puntos).append("\n");
        sb.append("📝 Opciones:\n");
        
        for (int i = 0; i < opciones.length; i++) {
            sb.append("  ").append(getLetraRespuesta(i))
              .append(") ").append(opciones[i]);
            if (i == respuestaCorrecta) {
                sb.append(" ✅ [CORRECTA]");
            }
            sb.append("\n");
        }
        
        return sb.toString();
    }

    public String toFormattedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("❓ ").append(texto).append("\n\n");
        
        for (int i = 0; i < opciones.length; i++) {
            sb.append(getOpcionFormateada(i)).append("\n");
        }
        
        return sb.toString();
    }
    
    public String toTarjetaString() {
        StringBuilder sb = new StringBuilder();
        sb.append("┌─ PREGUNTA ───────────────────┐\n");
        sb.append("│ ").append(String.format("%-30s", texto.length() > 30 ? texto.substring(0, 27) + "..." : texto)).append(" │\n");
        sb.append("│ Categoría: ").append(String.format("%-18s", categoria)).append(" │\n");
        sb.append("│ Dificultad: ").append(String.format("%-17s", getEmojiDificultad())).append(" │\n");
        sb.append("│ Puntos: ").append(String.format("%-21s", puntos + " 🎯")).append(" │\n");
        sb.append("└──────────────────────────────┘");
        
        return sb.toString();
    }
    
    private String getEmojiDificultad() {
        switch (dificultad) {
            case DIFICULTAD_FACIL: return "🟢 Fácil";
            case DIFICULTAD_MEDIA: return "🟡 Medio";
            case DIFICULTAD_DIFICIL: return "🔴 Difícil";
            default: return "⚪ Desconocido";
        }
    }
}
