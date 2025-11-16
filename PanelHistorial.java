import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PanelHistorial extends JPanel {

    // Componentes de la interfaz
    private JTable tablaHistorial;
    private JTextField txtBuscar;
    private JButton btnExportar;
    private JButton btnLimpiar;
    private JLabel lblContador;
    private Usuario usuario;
    private Sistema sistema;
    
    // Constantes
    private static final String[] COLUMNAS = {"Actividad", "Fecha", "Puntos"};
    private static final Font FUENTE_TITULO = new Font("Arial", Font.BOLD, 20);
    private static final Font FUENTE_NORMAL = new Font("Arial", Font.PLAIN, 12);
    private static final Color COLOR_FONDO = Color.WHITE;

    public PanelHistorial(Usuario usuario, Sistema sistema) {
        this.usuario = usuario;
        this.sistema = sistema;
        
        inicializarPanel();
        configurarInterfaz();
        cargarDatos();
        configurarEventos();
    }

    // ========== INICIALIZACIÓN ==========

    private void inicializarPanel() {
        setLayout(new BorderLayout());
        setBackground(COLOR_FONDO);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void configurarInterfaz() {
        agregarTitulo();
        agregarTabla();
        agregarPanelBusqueda();
        agregarPanelContador();
    }

    // ========== CONSTRUCCIÓN DE INTERFAZ ==========

    private void agregarTitulo() {
        JLabel titulo = new JLabel("Historial de Actividades");
        titulo.setFont(FUENTE_TITULO);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        add(titulo, BorderLayout.NORTH);
    }

    private void agregarTabla() {
        inicializarTabla();
        JScrollPane scrollPane = new JScrollPane(tablaHistorial);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registros de Actividades"));
        add(scrollPane, BorderLayout.CENTER);
    }

    private void inicializarTabla() {
        DefaultTableModel model = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabla de solo lectura
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 2 ? Integer.class : String.class;
            }
        };

        tablaHistorial = new JTable(model);
        configurarAparienciaTabla();
    }

    private void configurarAparienciaTabla() {
        // Configurar header de la tabla
        javax.swing.table.JTableHeader header = tablaHistorial.getTableHeader();
        header.setFont(FUENTE_NORMAL);
        header.setReorderingAllowed(false);
        
        // Configurar tabla
        tablaHistorial.setFont(FUENTE_NORMAL);
        tablaHistorial.setRowHeight(25);
        tablaHistorial.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaHistorial.setAutoCreateRowSorter(true);
        
        // Configurar columnas
        tablaHistorial.getColumnModel().getColumn(0).setPreferredWidth(300); // Actividad
        tablaHistorial.getColumnModel().getColumn(1).setPreferredWidth(120); // Fecha
        tablaHistorial.getColumnModel().getColumn(2).setPreferredWidth(80);  // Puntos
    }

    private void agregarPanelBusqueda() {
        JPanel panelBusqueda = new JPanel(new BorderLayout());
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        
        panelBusqueda.add(crearPanelControlesBusqueda(), BorderLayout.CENTER);
        add(panelBusqueda, BorderLayout.SOUTH);
    }

    private JPanel crearPanelControlesBusqueda() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        // Etiqueta y campo de búsqueda
        panel.add(new JLabel("Buscar:"));
        txtBuscar = new JTextField(20);
        txtBuscar.setToolTipText("Buscar en actividades, fechas o puntos");
        panel.add(txtBuscar);
        
        // Botón limpiar
        btnLimpiar = crearBoton("Limpiar", e -> limpiarBusqueda());
        panel.add(btnLimpiar);
        
        // Espacio
        panel.add(Box.createHorizontalStrut(20));
        
        // Botón exportar
        btnExportar = crearBoton("Exportar CSV", e -> exportarHistorial());
        panel.add(btnExportar);
        
        return panel;
    }

    private void agregarPanelContador() {
        lblContador = new JLabel();
        lblContador.setFont(FUENTE_NORMAL);
        lblContador.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JPanel panelContador = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelContador.add(lblContador);
        
        add(panelContador, BorderLayout.NORTH);
    }

    private JButton crearBoton(String texto, java.awt.event.ActionListener listener) {
        JButton boton = new JButton(texto);
        boton.setFont(FUENTE_NORMAL);
        boton.addActionListener(listener);
        return boton;
    }

    // ========== CARGA Y GESTIÓN DE DATOS ==========

    private void cargarDatos() {
        if (usuario == null) {
            mostrarMensajeSinUsuario();
            return;
        }

        DefaultTableModel model = (DefaultTableModel) tablaHistorial.getModel();
        model.setRowCount(0);

        List<String> historial = usuario.getHistorialActividades();
        if (historial == null || historial.isEmpty()) {
            mostrarMensajeSinDatos();
            return;
        }

        for (String registro : historial) {
            agregarRegistroATabla(model, registro);
        }

        actualizarContador();
    }

    private void agregarRegistroATabla(DefaultTableModel model, String registro) {
        try {
            String[] partes = registro.split(" - ");
            if (partes.length >= 2) {
                String actividad = partes[0];
                String fecha = formatearFecha(partes[1]);
                String puntos = partes.length > 2 ? partes[2] : "0";
                
                model.addRow(new Object[]{actividad, fecha, Integer.parseInt(puntos)});
            }
        } catch (NumberFormatException e) {
            System.err.println("Error al procesar registro: " + registro);
            // Agregar registro con puntos por defecto
            String[] partes = registro.split(" - ");
            if (partes.length >= 2) {
                model.addRow(new Object[]{partes[0], formatearFecha(partes[1]), 0});
            }
        }
    }

    private String formatearFecha(String fecha) {
        if (fecha == null) return "Fecha desconocida";
        
        try {
            if (fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
                String[] partes = fecha.split("-");
                return partes[2] + "/" + partes[1] + "/" + partes[0];
            }
        } catch (Exception e) {
            // Mantener formato original si hay error
        }
        return fecha;
    }

    private void mostrarMensajeSinUsuario() {
        DefaultTableModel model = (DefaultTableModel) tablaHistorial.getModel();
        model.addRow(new Object[]{"No hay usuario seleccionado", "", ""});
        lblContador.setText("Usuario no disponible");
    }

    private void mostrarMensajeSinDatos() {
        DefaultTableModel model = (DefaultTableModel) tablaHistorial.getModel();
        model.addRow(new Object[]{"No hay actividades registradas", "", ""});
        lblContador.setText("No hay registros disponibles");
    }

    // ========== FILTRADO Y BÚSQUEDA ==========

    private void configurarEventos() {
        configurarEventoBusqueda();
    }

    private void configurarEventoBusqueda() {
        javax.swing.event.DocumentListener documentListener = new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filtrarTabla();
            }
            
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filtrarTabla();
            }
            
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filtrarTabla();
            }
        };
        
        txtBuscar.getDocument().addDocumentListener(documentListener);
    }

    private void filtrarTabla() {
        String filtro = txtBuscar.getText().trim().toLowerCase();
        
        if (filtro.isEmpty()) {
            cargarDatos();
            return;
        }

        DefaultTableModel model = (DefaultTableModel) tablaHistorial.getModel();
        model.setRowCount(0);

        if (usuario == null) return;

        List<String> historial = usuario.getHistorialActividades();
        if (historial == null) return;

        int registrosFiltrados = 0;
        for (String registro : historial) {
            if (registro.toLowerCase().contains(filtro)) {
                agregarRegistroATabla(model, registro);
                registrosFiltrados++;
            }
        }

        actualizarContadorFiltrado(registrosFiltrados);
    }

    private void limpiarBusqueda() {
        txtBuscar.setText("");
        cargarDatos();
    }

    // ========== ACTUALIZACIÓN DE CONTADORES ==========

    private void actualizarContador() {
        if (usuario == null) {
            lblContador.setText("Usuario no disponible");
            return;
        }

        List<String> historial = usuario.getHistorialActividades();
        int totalRegistros = historial != null ? historial.size() : 0;
        
        lblContador.setText(String.format("Total de registros: %d", totalRegistros));
    }

    private void actualizarContadorFiltrado(int registrosFiltrados) {
        List<String> historial = usuario.getHistorialActividades();
        int totalRegistros = historial != null ? historial.size() : 0;
        
        lblContador.setText(String.format("Mostrando %d de %d registros", 
            registrosFiltrados, totalRegistros));
    }

    // ========== EXPORTACIÓN ==========

    private void exportarHistorial() {
        if (sistema != null && usuario != null) {
            sistema.exportarHistorialCSV(usuario);
        } else {
            JOptionPane.showMessageDialog(this,
                "No se puede exportar el historial. Verifique que el usuario esté disponible.",
                "Error de Exportación",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ========== MÉTODOS PÚBLICOS ==========

    public void actualizarUsuario(Usuario nuevoUsuario) {
        this.usuario = nuevoUsuario;
        cargarDatos();
    }

    public void refrescar() {
        cargarDatos();
    }

    public int getTotalRegistros() {
        if (usuario == null) return 0;
        List<String> historial = usuario.getHistorialActividades();
        return historial != null ? historial.size() : 0;
    }

    public void limpiarFiltros() {
        limpiarBusqueda();
    }

    // ========== MÉTODOS DE UTILIDAD ==========

    public boolean tieneDatos() {
        return getTotalRegistros() > 0;
    }

    public String getTextoBusqueda() {
        return txtBuscar.getText();
    }
}