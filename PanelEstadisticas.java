import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PanelEstadisticas extends JPanel {

    private Usuario usuario;
    private JLabel lblEstadisticas;
    private JLabel lblGraficaPlaceholder;

    private static final String TITULO_PANEL = "Estadísticas de Progreso";
    private static final Font FUENTE_TITULO = new Font("Arial", Font.BOLD, 20);
    private static final Font FUENTE_NORMAL = new Font("Arial", Font.PLAIN, 12);
    private static final Color COLOR_FONDO = Color.WHITE;
    private static final Color COLOR_PRIMARIO = new Color(70, 130, 180);

    public PanelEstadisticas(Usuario usuario) {
        this.usuario = usuario;
        inicializarPanel();
    }

    private void inicializarPanel() {
        setLayout(new BorderLayout());
        setBackground(COLOR_FONDO);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lblEstadisticas = new JLabel();
        lblEstadisticas.setFont(FUENTE_NORMAL);

        agregarTitulo();
        agregarPanelGrafica();
        agregarPanelInferior();
    }

    private void agregarTitulo() {
        JLabel titulo = new JLabel(TITULO_PANEL, SwingConstants.CENTER);
        titulo.setFont(FUENTE_TITULO);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        add(titulo, BorderLayout.NORTH);
    }

    private void agregarPanelGrafica() {
        JPanel panelGrafica = new JPanel(new BorderLayout());
        panelGrafica.setBorder(BorderFactory.createTitledBorder("Progreso de Puntos"));
        panelGrafica.setBackground(Color.WHITE);
        
        lblGraficaPlaceholder = new JLabel("", SwingConstants.CENTER);
        lblGraficaPlaceholder.setFont(new Font("Arial", Font.PLAIN, 14));
        lblGraficaPlaceholder.setForeground(Color.GRAY);
        
        actualizarGrafica();
        
        panelGrafica.add(lblGraficaPlaceholder, BorderLayout.CENTER);
        add(panelGrafica, BorderLayout.CENTER);
    }

    private void actualizarGrafica() {
        if (usuario == null || usuario.getHistorialPuntos().isEmpty()) {
            lblGraficaPlaceholder.setText("<html><div style='text-align: center;'>"
                + "No hay datos históricos disponibles<br>"
                + "<small>Participa en actividades para generar estadísticas</small>"
                + "</div></html>");
            return;
        }

        List<String> historial = usuario.getHistorialPuntos();
        StringBuilder graficaTexto = new StringBuilder();
        graficaTexto.append("<html><div style='text-align: center;'>");
        graficaTexto.append("<h3>Progreso de Puntos</h3>");
        
        int puntosAcumulados = 0;
        int maxPuntos = 0;
        
        // Calcular puntos acumulados y máximo
        for (String registro : historial) {
            String[] partes = registro.split(" - ");
            if (partes.length >= 2) {
                try {
                    int puntos = Integer.parseInt(partes[1]);
                    puntosAcumulados += puntos;
                    maxPuntos = Math.max(maxPuntos, puntosAcumulados);
                } catch (NumberFormatException e) {
                    // Ignorar registros mal formados
                }
            }
        }
        
        // Crear representación visual simple
        if (maxPuntos > 0) {
            int barWidth = (int) ((puntosAcumulados * 200.0) / maxPuntos);
            graficaTexto.append("<div style='margin: 10px; padding: 10px; background: #f0f0f0; border-radius: 5px;'>");
            graficaTexto.append("<div style='background: ").append(colorToHex(COLOR_PRIMARIO))
                       .append("; height: 20px; width: ").append(Math.max(barWidth, 10))
                       .append("px; border-radius: 3px;'></div>");
            graficaTexto.append("<p style='margin: 5px 0;'>Puntos acumulados: <strong>")
                       .append(puntosAcumulados).append("</strong></p>");
            graficaTexto.append("</div>");
        }
        
        // Información detallada
        graficaTexto.append("<div style='text-align: left; margin: 10px;'>");
        graficaTexto.append("<p>Total de actividades: <strong>").append(historial.size()).append("</strong></p>");
        graficaTexto.append("<p>Puntos actuales: <strong>").append(usuario.getPuntos()).append("</strong></p>");
        graficaTexto.append("<p>Registros en el historial: <strong>").append(historial.size()).append("</strong></p>");
        graficaTexto.append("</div>");
        
        graficaTexto.append("</div></html>");
        lblGraficaPlaceholder.setText(graficaTexto.toString());
    }

    private String colorToHex(Color color) {
        return String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
    }

    private void agregarPanelInferior() {
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JPanel resumen = new JPanel();
        resumen.setBorder(BorderFactory.createTitledBorder("Resumen Estadístico"));
        actualizarEstadisticas();
        resumen.add(lblEstadisticas);

        JPanel botones = new JPanel();
        botones.add(crearBoton("Actualizar Datos", e -> refrescar()));
        botones.add(crearBoton("Exportar Reporte", e -> exportar()));

        contenedor.add(resumen, BorderLayout.CENTER);
        contenedor.add(botones, BorderLayout.SOUTH);

        add(contenedor, BorderLayout.SOUTH);
    }

    private JButton crearBoton(String texto, java.awt.event.ActionListener listener) {
        JButton boton = new JButton(texto);
        boton.setFont(FUENTE_NORMAL);
        boton.setBackground(COLOR_PRIMARIO);
        boton.setForeground(Color.WHITE);
        boton.addActionListener(listener);
        return boton;
    }

    private void actualizarEstadisticas() {
        if (usuario == null) {
            lblEstadisticas.setText("Usuario no disponible");
            return;
        }
        
        int puntosActuales = usuario.getPuntos();
        int actividadesRegistradas = usuario.getHistorialPuntos().size();
        int puntosTotalesHistorial = usuario.getPuntosTotalesHistorial();
        
        String estadisticas = String.format(
            "<html>"
            + "<b>Puntos actuales:</b> %d<br>"
            + "<b>Actividades completadas:</b> %d<br>"
            + "<b>Puntos totales ganados:</b> %d<br>"
            + "<b>Última actividad:</b> %s"
            + "</html>",
            puntosActuales,
            actividadesRegistradas,
            puntosTotalesHistorial,
            usuario.getFechaUltimaActividad()
        );
        
        lblEstadisticas.setText(estadisticas);
    }

    public void refrescar() {
        actualizarGrafica();
        actualizarEstadisticas();
        revalidate();
        repaint();
        
        // Mostrar mensaje de actualización
        JOptionPane.showMessageDialog(this, 
            "Estadísticas actualizadas correctamente", 
            "Actualización", 
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void exportar() {
        if (usuario == null || usuario.getHistorialPuntos().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No hay datos suficientes para exportar.\n"
                + "Participa en actividades para generar un historial.",
                "Datos Insuficientes",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Simular exportación
        String nombreArchivo = "estadisticas_" + usuario.getNombre().replace(" ", "_") + ".txt";
        
        StringBuilder contenido = new StringBuilder();
        contenido.append("ESTADÍSTICAS DE ").append(usuario.getNombre().toUpperCase()).append("\n");
        contenido.append("================================\n\n");
        contenido.append("Puntos actuales: ").append(usuario.getPuntos()).append("\n");
        contenido.append("Actividades completadas: ").append(usuario.getHistorialPuntos().size()).append("\n");
        contenido.append("Puntos totales ganados: ").append(usuario.getPuntosTotalesHistorial()).append("\n");
        contenido.append("Última actividad: ").append(usuario.getFechaUltimaActividad()).append("\n\n");
        
        contenido.append("HISTORIAL DETALLADO:\n");
        contenido.append("-------------------\n");
        
        int contador = 1;
        for (String registro : usuario.getHistorialPuntos()) {
            String[] partes = registro.split(" - ");
            if (partes.length >= 2) {
                contenido.append(contador).append(". ").append(partes[0])
                         .append(" - ").append(partes[1]).append(" puntos\n");
                contador++;
            }
        }
        
        // En una aplicación real, aquí guardarías el archivo
        JOptionPane.showMessageDialog(this,
            "<html>"
            + "<h3>Reporte Generado</h3>"
            + "<p>Se ha preparado el reporte con los siguientes datos:</p>"
            + "<ul>"
            + "<li><b>Archivo:</b> " + nombreArchivo + "</li>"
            + "<li><b>Registros:</b> " + (contador-1) + " actividades</li>"
            + "<li><b>Puntos totales:</b> " + usuario.getPuntosTotalesHistorial() + "</li>"
            + "</ul>"
            + "<p><small>En una versión completa, el archivo se descargaría automáticamente.</small></p>"
            + "</html>",
            "Exportación Completa",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    // ========== MÉTODOS PÚBLICOS ADICIONALES ==========
    
    public void actualizarUsuario(Usuario nuevoUsuario) {
        this.usuario = nuevoUsuario;
        refrescar();
    }
    
    public boolean tieneDatos() {
        return usuario != null && !usuario.getHistorialPuntos().isEmpty();
    }
    
    public String getResumen() {
        if (usuario == null) return "No hay datos";
        
        return String.format("Puntos: %d | Actividades: %d", 
            usuario.getPuntos(), usuario.getHistorialPuntos().size());
    }
}