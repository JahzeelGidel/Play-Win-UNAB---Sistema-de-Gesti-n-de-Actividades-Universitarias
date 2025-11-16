import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class PlayWinUNAB {
    // Constantes de colores
    private final Color COLOR_PRIMARIO = new Color(94, 23, 53);   
    private final Color COLOR_SECUNDARIO = new Color(123, 36, 70);    
    private final Color COLOR_FONDO = new Color(250, 247, 244);   
    private final Color COLOR_TEXTO = new Color(64, 44, 48);           
    private final Color COLOR_BORDE = new Color(210, 195, 188);        
    
    // Componentes de la interfaz
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private Sistema sistema;
    private Usuario usuarioActual;
    
    public PlayWinUNAB() {
        sistema = new Sistema();
        sistema.inicializarDatos();
        inicializarGUI();
    }
    
    // ========== INICIALIZACIÓN PRINCIPAL ==========
    private void inicializarGUI() {
        configurarFramePrincipal();
        configurarPanelPrincipal();
        cargarTodosLosPaneles();
        mostrarFrame();
    }
    
    private void configurarFramePrincipal() {
        frame = new JFrame("Play&Win UNAB");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setLocationRelativeTo(null);
    }
    
    private void configurarPanelPrincipal() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout) {
            private Image backgroundImage;
            
            {
                cargarImagenFondo();
            }
            
            private void cargarImagenFondo() {
                try {
                    backgroundImage = new ImageIcon(getClass().getResource("/Fondodepantalla.jpg")).getImage();
                } catch (Exception e) {
                    try {
                        backgroundImage = new ImageIcon("Fondodepantalla.jpg").getImage();
                    } catch (Exception ex) {
                        try {
                            backgroundImage = new ImageIcon("src/fondo.jpg").getImage();
                        } catch (Exception ex2) {
                            backgroundImage = null;
                            System.out.println("No se pudo cargar la imagen de fondo. Usando color sólido.");
                        }
                    }
                }
            }
            
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                } else {
                    g.setColor(COLOR_FONDO);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
    }
    
    private void cargarTodosLosPaneles() {
        mainPanel.add(crearPantallaBienvenida(), "bienvenida");
        mainPanel.add(crearPanelEstudiante(), "estudiante");
        mainPanel.add(crearPanelAdministracion(), "administracion");
        mainPanel.add(crearPanelActividades(), "Actividades");
        mainPanel.add(crearPanelPerfil(), "perfil");
        mainPanel.add(crearPanelHistorial(), "Historial");
        mainPanel.add(crearPanelReportes(), "reportes");
        mainPanel.add(crearPanelComentarios(), "comentarios");
        mainPanel.add(crearPanelJuegos(), "juegos");
    }
    
    private void mostrarFrame() {
        frame.add(mainPanel);
        frame.setVisible(true);
    }
    
    // ========== PANELES PRINCIPALES ==========
    
    // PANEL DE BIENVENIDA
    private JPanel crearPantallaBienvenida() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // Header
        panel.add(crearHeaderBienvenida(), BorderLayout.NORTH);
        
        // Formulario de login
        panel.add(crearFormularioLogin(), BorderLayout.CENTER);
        
        // Información y botones
        panel.add(crearPanelInferiorBienvenida(), BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel crearHeaderBienvenida() {
        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(COLOR_FONDO);
        
        JLabel titulo = new JLabel("Play&Win UNAB", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(COLOR_PRIMARIO);
        
        JLabel subtitulo = new JLabel("Bienvenido", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.BOLD, 20));
        subtitulo.setForeground(COLOR_TEXTO);
        
        headerPanel.add(titulo);
        headerPanel.add(subtitulo);
        
        return headerPanel;
    }
    
    private JPanel crearFormularioLogin() {
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(COLOR_FONDO);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel loginLabel = new JLabel("Iniciar sesión");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        loginPanel.add(loginLabel, gbc);
        
        // Campo correo
        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        loginPanel.add(new JLabel("Correo institucional"), gbc);
        
        gbc.gridx = 1;
        JTextField campoCorreo = new JTextField(20);
        loginPanel.add(campoCorreo, gbc);
        
        // Campo contraseña
        gbc.gridy = 2; gbc.gridx = 0;
        loginPanel.add(new JLabel("Contraseña"), gbc);
        
        gbc.gridx = 1;
        JPasswordField campoContrasena = new JPasswordField(20);
        loginPanel.add(campoContrasena, gbc);
        
        // Botón de login
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        JButton btnLogin = crearBoton("Iniciar sesión", COLOR_PRIMARIO);
        btnLogin.addActionListener(e -> realizarLogin(campoCorreo, campoContrasena));
        loginPanel.add(btnLogin, gbc);
        
        return loginPanel;
    }
    // ========== MÉTODOS PARA ACTUALIZAR PANELES DINÁMICAMENTE ==========

    private void actualizarPanelesDespuesLogin() {
        // Actualizar panel de reportes
        mainPanel.remove(6); // Remover el panel de reportes antiguo (índice 6)
        mainPanel.add(crearPanelReportes(), "reportes");
        
        // Actualizar panel de historial
        mainPanel.remove(5); // Remover el panel de historial antiguo (índice 5)
        mainPanel.add(crearPanelHistorial(), "Historial");
        
        // Actualizar panel de actividades (para mostrar inscripciones)
        mainPanel.remove(3); // Remover el panel de actividades antiguo
        mainPanel.add(crearPanelActividades(), "Actividades");
        
        // Actualizar panel de perfil
        mainPanel.remove(4); // Remover el panel de perfil antiguo
        mainPanel.add(crearPanelPerfil(), "perfil");
        
        // Revalidar y repintar
        mainPanel.revalidate();
        mainPanel.repaint();
    }
    private JPanel crearPanelInferiorBienvenida() {
        JPanel surPanel = new JPanel(new BorderLayout());
        
        // Botones adicionales
        JPanel botonesPanel = new JPanel(new FlowLayout());
        botonesPanel.setBackground(COLOR_FONDO);
        
        JButton btnRecuperar = crearBoton("¿Olvidaste tu contraseña? Recuperar", COLOR_SECUNDARIO);
        JButton btnRegistrar = crearBoton("Registrarse", new Color(39, 174, 96));
        
        btnRegistrar.addActionListener(e -> mostrarDialogoRegistro());
        btnRecuperar.addActionListener(e -> recuperarContrasena());
        
        botonesPanel.add(btnRecuperar);
        botonesPanel.add(btnRegistrar);
        
        // Panel de información
        JPanel infoPanel = crearPanelInformacionAPUNAB();
        
        surPanel.add(botonesPanel, BorderLayout.NORTH);
        surPanel.add(infoPanel, BorderLayout.CENTER);
        
        return surPanel;
    }
    
    private JPanel crearPanelInformacionAPUNAB() {
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(COLOR_FONDO);
        infoPanel.setBorder(BorderFactory.createTitledBorder("¿Qué es APUNAB?"));
        
        String[] infoItems = {
            "✓ Bienvenido a Play&Win UNAB",
            "✓ Gana puntos por participar en actividades, asistir a eventos y completar retos",
            "✓ Avanza en tu carrera Play&Win y conviértete en parte de una comunidad activa",
            "✓ Participa en trivias, talleres, deportes, ferias y muchas otras dinámicas"
        };
        
        for (String item : infoItems) {
            JLabel label = new JLabel(item);
            label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            infoPanel.add(label);
        }
        
        return infoPanel;
    }
    
    // PANEL DE ESTUDIANTE
    private JPanel crearPanelEstudiante() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        
        JPanel sidebar = crearSidebar();
        JPanel mainContent = crearContenidoEstudiante();
        
        panel.add(sidebar, BorderLayout.WEST);
        panel.add(mainContent, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearContenidoEstudiante() {
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBackground(COLOR_FONDO);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel header = new JLabel("Panel de Estudiantes — " + (usuarioActual != null ? usuarioActual.getNombre() : ""));
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Panel de puntos
        JPanel puntosPanel = crearPanelPuntosEstudiante();
        
        // Panel de progreso
        JPanel progresoPanel = crearPanelProgreso();
        
        // Panel de actividades próximas
        JPanel actividadesPanel = crearPanelActividadesProximas();
        
        // Botones de acción
        JPanel botonesPanel = crearBotonesNavegacionEstudiante();
        
        mainContent.add(header);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(puntosPanel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 10)));
        mainContent.add(progresoPanel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(actividadesPanel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(botonesPanel);
        
        return mainContent;
    }
    
    private JPanel crearPanelPuntosEstudiante() {
        JPanel puntosPanel = new JPanel(new GridLayout(2, 1));
        puntosPanel.setBackground(Color.WHITE);
        puntosPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel puntosLabel = new JLabel("Puntos Totales", SwingConstants.CENTER);
        puntosLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        JLabel puntosValor = new JLabel((usuarioActual != null ? usuarioActual.getPuntos() : 0) + " APUNAB", SwingConstants.CENTER);
        puntosValor.setFont(new Font("Arial", Font.BOLD, 24));
        puntosValor.setForeground(COLOR_PRIMARIO);
        
        puntosPanel.add(puntosLabel);
        puntosPanel.add(puntosValor);
        
        return puntosPanel;
    }
    
    private JPanel crearPanelProgreso() {
        JPanel progresoPanel = new JPanel(new BorderLayout());
        progresoPanel.setBackground(Color.WHITE);
        progresoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        double progreso = usuarioActual != null ? (Math.min(usuarioActual.getPuntos(), 100000) / 100000.0) * 100 : 0;
        JLabel progresoLabel = new JLabel("Progreso hacia 100.000 puntos");
        JProgressBar barraProgreso = new JProgressBar(0, 100);
        barraProgreso.setValue((int)progreso);
        barraProgreso.setStringPainted(true);
        barraProgreso.setForeground(COLOR_PRIMARIO);
        
        progresoPanel.add(progresoLabel, BorderLayout.NORTH);
        progresoPanel.add(barraProgreso, BorderLayout.CENTER);
        
        return progresoPanel;
    }
    
    private JPanel crearPanelActividadesProximas() {
        JPanel actividadesPanel = new JPanel();
        actividadesPanel.setLayout(new BoxLayout(actividadesPanel, BoxLayout.Y_AXIS));
        actividadesPanel.setBackground(Color.WHITE);
        actividadesPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Actividades próximas"),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        List<Actividad> actividades = sistema.getActividades();
        int count = 0;
        for (Actividad actividad : actividades) {
            if (!actividad.getTipo().equals("JUEGO") && count < 5) {
                JLabel actLabel = new JLabel("• " + actividad.getNombre() + " (" + actividad.getLugar() + ") — " + actividad.getPuntos() + " APUNAB");
                actLabel.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
                actividadesPanel.add(actLabel);
                count++;
            }
        }
        
        if (count == 0) {
            actividadesPanel.add(new JLabel("No hay actividades disponibles"));
        }
        
        return actividadesPanel;
    }
    
    private JPanel crearBotonesNavegacionEstudiante() {
        JPanel botonesPanel = new JPanel(new FlowLayout());
        botonesPanel.setBackground(COLOR_FONDO);
        
        JButton btnJuegos = crearBoton("Jugar Juegos", COLOR_PRIMARIO);
        JButton btnActividades = crearBoton("Lugares y Actividades", new Color(155, 89, 182));
        JButton btnPerfil = crearBoton("Mi Perfil", new Color(39, 174, 96));
        JButton btnReportes = crearBoton("Mis Reportes", new Color(241, 196, 15));
        
        btnJuegos.addActionListener(e -> cardLayout.show(mainPanel, "juegos"));
        btnActividades.addActionListener(e -> cardLayout.show(mainPanel, "Actividades"));
        btnPerfil.addActionListener(e -> cardLayout.show(mainPanel, "perfil"));
        btnReportes.addActionListener(e -> cardLayout.show(mainPanel, "reportes"));
        
        botonesPanel.add(btnJuegos);
        botonesPanel.add(btnActividades);
        botonesPanel.add(btnPerfil);
        botonesPanel.add(btnReportes);
        
        return botonesPanel;
    }
    
    // PANEL DE ADMINISTRACIÓN
    private JPanel crearPanelAdministracion() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        
        JPanel sidebar = crearSidebar();
        JPanel mainContent = crearContenidoAdministracion();
        
        panel.add(sidebar, BorderLayout.WEST);
        panel.add(mainContent, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearContenidoAdministracion() {
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBackground(COLOR_FONDO);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("Panel de Administración");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Estadísticas
        JPanel statsPanel = crearPanelEstadisticasAdmin();
        
        // Crecimiento
        JPanel crecimientoPanel = crearPanelCrecimientoAdmin();
        
        // Botones de acción
        JPanel botonesPanel = crearBotonesAccionAdmin();
        
        mainContent.add(titulo);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(statsPanel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 10)));
        mainContent.add(crecimientoPanel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(botonesPanel);
        
        return mainContent;
    }
    
    private JPanel crearPanelEstadisticasAdmin() {
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        statsPanel.setBackground(COLOR_FONDO);
        statsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel usuariosPanel = crearPanelEstadistica("Usuarios activos", String.valueOf(sistema.getUsuariosActivos()), COLOR_PRIMARIO);
        JPanel eventosPanel = crearPanelEstadistica("Eventos validados", String.valueOf(sistema.getEventosValidados()), new Color(155, 89, 182));
        JPanel puntosPanel = crearPanelEstadistica("Puntos totales", String.valueOf(sistema.getPuntosTotales()), new Color(39, 174, 96));
        
        statsPanel.add(usuariosPanel);
        statsPanel.add(eventosPanel);
        statsPanel.add(puntosPanel);
        
        return statsPanel;
    }
    
    private JPanel crearPanelCrecimientoAdmin() {
        JPanel crecimientoPanel = new JPanel(new BorderLayout());
        crecimientoPanel.setBackground(Color.WHITE);
        crecimientoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        crecimientoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel crecimientoLabel = new JLabel("Crecimiento semanal");
        JLabel crecimientoValor = new JLabel("+5.3%", SwingConstants.RIGHT);
        crecimientoValor.setForeground(new Color(39, 174, 96));
        crecimientoValor.setFont(new Font("Arial", Font.BOLD, 18));
        
        crecimientoPanel.add(crecimientoLabel, BorderLayout.WEST);
        crecimientoPanel.add(crecimientoValor, BorderLayout.EAST);
        
        return crecimientoPanel;
    }
    
    private JPanel crearBotonesAccionAdmin() {
        JPanel botonesPanel = new JPanel(new FlowLayout());
        botonesPanel.setBackground(COLOR_FONDO);
        botonesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton btnReportes = crearBoton("Reportes de Calidad", COLOR_PRIMARIO);
        JButton btnComentarios = crearBoton("Comentarios Recientes", new Color(155, 89, 182));
        JButton btnUsuarios = crearBoton("Gestionar Usuarios", new Color(39, 174, 96));
        
        btnReportes.addActionListener(e -> cardLayout.show(mainPanel, "reportes"));
        btnComentarios.addActionListener(e -> cardLayout.show(mainPanel, "comentarios"));
        btnUsuarios.addActionListener(e -> gestionarUsuarios());
        
        botonesPanel.add(btnReportes);
        botonesPanel.add(btnComentarios);
        botonesPanel.add(btnUsuarios);
        
        return botonesPanel;
    }
    
    // PANEL DE ACTIVIDADES
    private JPanel crearPanelActividades() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JPanel sidebar = crearSidebar();
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setOpaque(false);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("Lugares y Actividades — Play&Win UNAB");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Panel de pestañas
        JTabbedPane tabbedPane = crearPestanasActividades();
        
        mainContent.add(titulo, BorderLayout.NORTH);
        mainContent.add(tabbedPane, BorderLayout.CENTER);
        
        panel.add(sidebar, BorderLayout.WEST);
        panel.add(mainContent, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JTabbedPane crearPestanasActividades() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(new Color(255, 255, 255, 220));
        tabbedPane.setForeground(COLOR_PRIMARIO);
        
        tabbedPane.addTab("Todas", crearPanelActividadesFiltradas(null));
        tabbedPane.addTab("Académicas", crearPanelActividadesFiltradas("Académico"));
        tabbedPane.addTab("Culturales", crearPanelActividadesFiltradas("Cultural"));
        tabbedPane.addTab("Deportivas", crearPanelActividadesFiltradas("Deportes"));
        tabbedPane.addTab("Ruletas", crearPanelJuegosRuleta());
        tabbedPane.addTab("Apuestas", crearPanelJuegosApuestas());
        tabbedPane.addTab("Otros Juegos", crearPanelOtrosJuegos());
        tabbedPane.addTab("Mis Inscripciones", crearPanelMisInscripciones());
        
        return tabbedPane;
    }
    
    // ========== MÉTODOS AUXILIARES PARA ACTIVIDADES ==========
    
    private JPanel crearPanelActividadesFiltradas(String categoria) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(255, 255, 255, 220));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        List<Actividad> actividadesFiltradas = obtenerActividadesFiltradas(categoria);
        
        for (Actividad actividad : actividadesFiltradas) {
            if (!actividad.getTipo().equals("JUEGO")) {
                panel.add(crearPanelActividad(actividad));
                panel.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }
        
        if (actividadesFiltradas.stream().noneMatch(a -> !a.getTipo().equals("JUEGO"))) {
            panel.add(new JLabel("No hay actividades disponibles en esta categoría", SwingConstants.CENTER));
        }
        
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(scrollPane, BorderLayout.CENTER);
        return wrapper;
    }
    
    private List<Actividad> obtenerActividadesFiltradas(String categoria) {
        if (categoria == null) return sistema.getActividades();
        
        switch (categoria) {
            case "Académico": return sistema.getActividadesAcademicas();
            case "Cultural": return sistema.getActividadesCulturales();
            case "Deportes": return sistema.getActividadesDeportivas();
            default: return sistema.getActividades();
        }
    }
    
    private JPanel crearPanelJuegosRuleta() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 255, 255, 220));
        
        JLabel titulo = new JLabel("Juegos de Ruleta", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titulo, BorderLayout.NORTH);
        
        JPanel juegosPanel = new JPanel();
        juegosPanel.setLayout(new BoxLayout(juegosPanel, BoxLayout.Y_AXIS));
        juegosPanel.setBackground(new Color(255, 255, 255, 200));
        
        List<Actividad> ruletas = sistema.getJuegosRuleta();
        if (ruletas.isEmpty()) {
            juegosPanel.add(new JLabel("No hay juegos de ruleta disponibles", SwingConstants.CENTER));
        } else {
            for (Actividad ruleta : ruletas) {
                JButton btnRuleta = crearBoton(ruleta.getNombre(), COLOR_PRIMARIO);
                btnRuleta.addActionListener(e -> jugarRuleta(ruleta));
                juegosPanel.add(btnRuleta);
                juegosPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(juegosPanel);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelJuegosApuestas() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 255, 255, 220));
        
        JLabel titulo = new JLabel("💰 Juegos de Apuestas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titulo, BorderLayout.NORTH);
        
        JPanel apuestasPanel = new JPanel();
        apuestasPanel.setLayout(new BoxLayout(apuestasPanel, BoxLayout.Y_AXIS));
        
        List<Actividad> apuestas = sistema.getJuegosApuestas();
        if (apuestas.isEmpty()) {
            apuestasPanel.add(new JLabel("No hay juegos de apuestas disponibles", SwingConstants.CENTER));
        } else {
            for (Actividad apuesta : apuestas) {
                JButton btnApuesta = crearBoton(apuesta.getNombre(), new Color(155, 89, 182));
                btnApuesta.addActionListener(e -> jugarApuesta(apuesta));
                apuestasPanel.add(btnApuesta);
                apuestasPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(apuestasPanel);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelOtrosJuegos() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 255, 255, 220));
        
        JLabel titulo = new JLabel("Otros Juegos", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titulo, BorderLayout.NORTH);
        
        JPanel juegosPanel = new JPanel();
        juegosPanel.setLayout(new BoxLayout(juegosPanel, BoxLayout.Y_AXIS));
        
        List<Actividad> otrosJuegos = sistema.getOtrosJuegos();
        if (otrosJuegos.isEmpty()) {
            juegosPanel.add(new JLabel("No hay otros juegos disponibles", SwingConstants.CENTER));
        } else {
            for (Actividad juego : otrosJuegos) {
                JButton btnJuego = crearBoton(juego.getNombre(), new Color(39, 174, 96));
                btnJuego.addActionListener(e -> jugarOtroJuego(juego));
                juegosPanel.add(btnJuego);
                juegosPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(juegosPanel);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelMisInscripciones() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 255, 255, 220));
        
        JLabel titulo = new JLabel("Mis Inscripciones", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titulo, BorderLayout.NORTH);
        
        JPanel inscripcionesPanel = new JPanel();
        inscripcionesPanel.setLayout(new BoxLayout(inscripcionesPanel, BoxLayout.Y_AXIS));
        
        if (usuarioActual != null) {
            List<Actividad> inscripciones = sistema.getActividadesInscritas(usuarioActual);
            if (inscripciones.isEmpty()) {
                inscripcionesPanel.add(new JLabel("No tienes actividades inscritas", SwingConstants.CENTER));
            } else {
                for (Actividad actividad : inscripciones) {
                    JLabel lblActividad = new JLabel("• " + actividad.getNombre() + " - " + actividad.getPuntos() + " puntos");
                    lblActividad.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                    inscripcionesPanel.add(lblActividad);
                }
            }
        } else {
            inscripcionesPanel.add(new JLabel("Inicia sesión para ver tus inscripciones", SwingConstants.CENTER));
        }
        
        JScrollPane scrollPane = new JScrollPane(inscripcionesPanel);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelActividad(Actividad actividad) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel nombreLabel = new JLabel(actividad.getNombre());
        nombreLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        JLabel infoLabel = new JLabel(actividad.getLugar() + " - " + actividad.getPuntos() + " puntos - " + actividad.getCategoria());
        
        JButton btnInscribir = crearBoton("Participar", COLOR_PRIMARIO);
        btnInscribir.addActionListener(e -> {
            sistema.inscribirEnActividad(usuarioActual, actividad);
        });
        
        panel.add(nombreLabel, BorderLayout.NORTH);
        panel.add(infoLabel, BorderLayout.CENTER);
        panel.add(btnInscribir, BorderLayout.EAST);
        
        return panel;
    }
    
    // ========== PANEL DE PERFIL ==========
    private JPanel crearPanelPerfil() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        
        JPanel sidebar = crearSidebar();
        JPanel mainContent = crearContenidoPerfil();
        
        panel.add(sidebar, BorderLayout.WEST);
        panel.add(mainContent, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearContenidoPerfil() {
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBackground(COLOR_FONDO);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("Preferencias");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        mainContent.add(titulo);
        mainContent.add(Box.createRigidArea(new Dimension(0, 10)));
        mainContent.add(crearPanelIdioma());
        mainContent.add(Box.createRigidArea(new Dimension(0, 10)));
        mainContent.add(crearPanelTema());
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(crearPanelInfoPerfil());
        mainContent.add(Box.createRigidArea(new Dimension(0, 10)));
        mainContent.add(crearPanelSeguridad());
        
        return mainContent;
    }
    
    private JPanel crearPanelIdioma() {
        JPanel idiomaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        idiomaPanel.setBackground(Color.WHITE);
        idiomaPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        idiomaPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        idiomaPanel.add(new JLabel("Idioma"));
        JComboBox<String> comboIdioma = new JComboBox<>(new String[]{"Español (CO)", "English", "Português"});
        idiomaPanel.add(comboIdioma);
        
        return idiomaPanel;
    }
    
    private JPanel crearPanelTema() {
        JPanel temaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        temaPanel.setBackground(Color.WHITE);
        temaPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        temaPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        temaPanel.add(new JLabel("Tema"));
        JRadioButton rbOscuro = new JRadioButton("Oscuro");
        JRadioButton rbClaro = new JRadioButton("Claro", true);
        ButtonGroup grupoTema = new ButtonGroup();
        grupoTema.add(rbOscuro);
        grupoTema.add(rbClaro);
        temaPanel.add(rbOscuro);
        temaPanel.add(rbClaro);
        
        return temaPanel;
    }
    
    private JPanel crearPanelInfoPerfil() {
        JPanel perfilPanel = new JPanel(new GridLayout(3, 1));
        perfilPanel.setBackground(Color.WHITE);
        perfilPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Mi perfil"),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        perfilPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        if (usuarioActual != null) {
            perfilPanel.add(new JLabel("Nombre: " + usuarioActual.getNombre()));
            perfilPanel.add(new JLabel("Correo: " + usuarioActual.getCorreo()));
            perfilPanel.add(new JLabel("Puntos: " + usuarioActual.getPuntos() + " APUNAB"));
        } else {
            perfilPanel.add(new JLabel("No hay usuario logueado"));
        }
        
        return perfilPanel;
    }
    
    private JPanel crearPanelSeguridad() {
        JPanel seguridadPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        seguridadPanel.setBackground(Color.WHITE);
        seguridadPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        seguridadPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton btnCambiarPass = crearBoton("Cambiar contraseña", COLOR_PRIMARIO);
        JButton btn2FA = crearBoton("Autenticación de dos factores", COLOR_SECUNDARIO);
        
        seguridadPanel.add(btnCambiarPass);
        seguridadPanel.add(btn2FA);
        
        return seguridadPanel;
    }
    

    // ========== PANEL DE HISTORIAL ==========
private JPanel crearPanelHistorial() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(COLOR_FONDO);
    
    JPanel sidebar = crearSidebar();
    
    if (usuarioActual != null) {
        PanelHistorial panelHistorial = new PanelHistorial(usuarioActual, sistema);
        panel.add(sidebar, BorderLayout.WEST);
        panel.add(panelHistorial, BorderLayout.CENTER);
    } else {
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(COLOR_FONDO);
        
        JLabel mensaje = new JLabel(
            "<html><div style='text-align: center;'>" +
            "<h3 style='color: #7f8c8d;'>📝 Inicia sesión para ver tu historial</h3>" +
            "<p style='color: #95a5a6;'>Tu historial de actividades aparecerá aquí</p>" +
            "</div></html>", 
            SwingConstants.CENTER
        );
        
        mainContent.add(mensaje, BorderLayout.CENTER);
        panel.add(sidebar, BorderLayout.WEST);
        panel.add(mainContent, BorderLayout.CENTER);
    }
    
    return panel;
}
    
    // ========== PANEL DE REPORTES ==========
/**
 * @return
 */
private JPanel crearPanelReportes() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(COLOR_FONDO);
    
    JPanel sidebar = crearSidebar();
    JPanel mainContent = new JPanel(new BorderLayout());
    mainContent.setBackground(COLOR_FONDO);
    mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    

    // Verificar si hay usuario logueado
    if (usuarioActual != null) {
        JLabel titulo = new JLabel("Reportes y Estadísticas - " + usuarioActual.getNombre());
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(COLOR_PRIMARIO);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
    

        // Panel de pestañas para diferentes tipos de reportes
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(new Color(255, 255, 255, 220));
        tabbedPane.setForeground(COLOR_PRIMARIO);
        
        // Pestaña de Estadísticas de Progreso
        PanelEstadisticas panelEstadisticas = new PanelEstadisticas(usuarioActual);
        tabbedPane.addTab("Progreso Personal", panelEstadisticas);
        
        // Pestaña de Historial Detallado
        PanelHistorial panelHistorial = new PanelHistorial(usuarioActual, sistema);
        tabbedPane.addTab("Historial Completo", panelHistorial);
        
        // Pestaña de Estadísticas Generales
        JPanel panelEstadisticasGenerales = crearPanelEstadisticasGenerales();
        tabbedPane.addTab("Estadísticas Generales", panelEstadisticasGenerales);
        
        mainContent.add(titulo, BorderLayout.NORTH);
        mainContent.add(tabbedPane, BorderLayout.CENTER);
        
    } else {
        // Mostrar mensaje cuando no hay usuario
        JPanel panelNoUsuario = new JPanel(new BorderLayout());
        panelNoUsuario.setBackground(COLOR_FONDO);
        
        JLabel mensaje = new JLabel(
            "<html><div style='text-align: center;'>" +
            "<h2 style='color: #7f8c8d;'>Acceso Requerido</h2>" +
            "<p style='color: #95a5a6; font-size: 16px;'>" +
            "Para ver los reportes y estadísticas,<br>" +
            "debes iniciar sesión en el sistema." +
            "</p>" +
            "<p style='color: #bdc3c7; margin-top: 20px;'>" +
            " Ve a la pantalla de inicio y usa tus credenciales" +
            "</p>" +
            "</div></html>", 
            SwingConstants.CENTER
        );
        
        panelNoUsuario.add(mensaje, BorderLayout.CENTER);
        mainContent.add(panelNoUsuario, BorderLayout.CENTER);
    }
    
    panel.add(sidebar, BorderLayout.WEST);
    panel.add(mainContent, BorderLayout.CENTER);
    
    return panel;
}

    
    // ========== PANEL DE ESTADÍSTICAS GENERALES ==========
    private JPanel crearPanelEstadisticasGenerales() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("Estadísticas Generales del Sistema");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Estadísticas del sistema
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsPanel.setMaximumSize(new Dimension(600, 200));
        
        statsPanel.add(crearTarjetaEstadistica("Usuarios Registrados", 
            String.valueOf(sistema.getUsuariosActivos()), COLOR_PRIMARIO));
        statsPanel.add(crearTarjetaEstadistica("Actividades Disponibles", 
            String.valueOf(sistema.getEventosValidados()), new Color(155, 89, 182)));
        statsPanel.add(crearTarjetaEstadistica("Puntos Totales", 
            String.valueOf(sistema.getPuntosTotales()), new Color(39, 174, 96)));
        statsPanel.add(crearTarjetaEstadistica("Comentarios", 
            String.valueOf(sistema.getComentarios().size()), new Color(241, 196, 15)));
        
        // Información adicional
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createTitledBorder("Información del Sistema"));
        
        String infoTexto = "<html><div style='text-align: center;'>"
            + "<h3>Play&Win UNAB</h3>"
            + "<p>Sistema de gestión de actividades y puntos</p>"
            + "<p>Versión: 1.0</p>"
            + "<p>Usuarios demo disponibles para testing</p>"
            + "</div></html>";
        
        JLabel infoLabel = new JLabel(infoTexto);
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(titulo);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(statsPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        panel.add(infoLabel);
        
        return panel;
    }
    
    // ========== TARJETA DE ESTADÍSTICA ==========
    private JPanel crearTarjetaEstadistica(String titulo, String valor, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 14));
        tituloLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel valorLabel = new JLabel(valor, SwingConstants.CENTER);
        valorLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valorLabel.setForeground(color);
        
        panel.add(tituloLabel, BorderLayout.NORTH);
        panel.add(valorLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ========== PANEL DE COMENTARIOS ==========
    private JPanel crearPanelComentarios() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        
        JPanel sidebar = crearSidebar();
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBackground(COLOR_FONDO);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("Comentarios Recientes");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        
        JTextArea areaComentarios = new JTextArea(15, 50);
        areaComentarios.setEditable(false);
        areaComentarios.setFont(new Font("Arial", Font.PLAIN, 12));
        areaComentarios.setLineWrap(true);
        areaComentarios.setWrapStyleWord(true);
        
        // Cargar comentarios
        StringBuilder comentariosStr = new StringBuilder();
        for (Comentario comentario : sistema.getComentarios()) {
            comentariosStr.append("").append(comentario.getUsuario()).append("\n");
            comentariosStr.append("").append(comentario.getJuego()).append("\n");
            comentariosStr.append("").append(comentario.getTexto()).append("\n");
            comentariosStr.append("").append(comentario.getTiempoRelativo()).append("\n");
            comentariosStr.append("----------------------------------------\n\n");
        }
        areaComentarios.setText(comentariosStr.toString());
        
        mainContent.add(titulo);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(new JScrollPane(areaComentarios));
        
        panel.add(sidebar, BorderLayout.WEST);
        panel.add(mainContent, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelJuegos() {
        return crearPanelActividades();
    }
    
    // ========== COMPONENTES REUTILIZABLES ==========
    
    private JPanel crearSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(50, 50, 50));
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        JLabel titulo = new JLabel("Play&Win UNAB");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        sidebar.add(titulo);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        
        String[] opciones = {"Inicio", "Reportes", "Actividades", "Configuración", "Historial"};
        
        for (String opcion : opciones) {
            JButton btn = crearBotonSidebar(opcion);
            sidebar.add(btn);
            sidebar.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        
        sidebar.add(Box.createVerticalGlue());
        
        JButton btnCerrar = crearBotonCerrarSesion();
        sidebar.add(btnCerrar);
        
        return sidebar;
    }
    
    private JButton crearBotonSidebar(String opcion) {
        JButton btn = new JButton(opcion);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(70, 70, 70));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(180, 40));
        btn.setFocusPainted(false);
        
        // Asignar acciones según la opción
        switch (opcion) {
            case "Inicio":
                btn.addActionListener(e -> navegarAInicio());
                break;
            case "Reportes":
                btn.addActionListener(e -> cardLayout.show(mainPanel, "reportes"));
                break;
            case "Actividades":
                btn.addActionListener(e -> cardLayout.show(mainPanel, "Actividades"));
                break;
            case "Configuración":
                btn.addActionListener(e -> cardLayout.show(mainPanel, "perfil"));
                break;
            case "Historial":
                btn.addActionListener(e -> cardLayout.show(mainPanel, "Historial"));
                break;
        }
        
        return btn;
    }
    
    private JButton crearBotonCerrarSesion() {
        JButton btnCerrar = new JButton("Cerrar sesión");
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setBackground(new Color(192, 57, 43));
        btnCerrar.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btnCerrar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCerrar.setMaximumSize(new Dimension(180, 40));
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(e -> confirmarCerrarSesion());
        
        return btnCerrar;
    }
    
    private JPanel crearPanelEstadistica(String titulo, String valor, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        JLabel valorLabel = new JLabel(valor, SwingConstants.CENTER);
        valorLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valorLabel.setForeground(color);
        
        panel.add(tituloLabel, BorderLayout.NORTH);
        panel.add(valorLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(color.darker());
            }
            public void mouseExited(MouseEvent e) {
                boton.setBackground(color);
            }
        });
        
        return boton;
    }
    
    // ========== MÉTODOS DE ACCIÓN ==========
    
private void realizarLogin(JTextField campoCorreo, JPasswordField campoContrasena) {
    String correo = campoCorreo.getText();
    String contrasena = new String(campoContrasena.getPassword());
    usuarioActual = sistema.iniciarSesion(correo, contrasena);
    
    if (usuarioActual != null) {
        // ACTUALIZAR TODOS LOS PANELES DESPUÉS DEL LOGIN
        actualizarPanelesDespuesLogin();
        
        if (usuarioActual.isAdmin()) {
            cardLayout.show(mainPanel, "administracion");
        } else {
            cardLayout.show(mainPanel, "estudiante");
        }
        
        // Mostrar mensaje de bienvenida
        JOptionPane.showMessageDialog(frame, 
            "¡Bienvenido " + usuarioActual.getNombre() + "!\n\n" +
            "Puntos actuales: " + usuarioActual.getPuntos() + " APUNAB\n" +
            "¡Disfruta de todas las actividades!",
            "Login Exitoso",
            JOptionPane.INFORMATION_MESSAGE);
            
    } else {
        JOptionPane.showMessageDialog(frame, 
            "Credenciales incorrectas\n\n" +
            "Verifique su correo y contraseña.",
            "Error de Login", 
            JOptionPane.ERROR_MESSAGE);
    }
}
    
    private void navegarAInicio() {
        if (usuarioActual != null && usuarioActual.isAdmin()) {
            cardLayout.show(mainPanel, "administracion");
        } else {
            cardLayout.show(mainPanel, "estudiante");
        }
    }
    
    private void recuperarContrasena() {
        String correo = JOptionPane.showInputDialog("Ingrese su correo institucional:");
        if (correo != null && !correo.trim().isEmpty()) {
            sistema.recuperarContrasena(correo);
        }
    }
    
    private void mostrarDialogoRegistro() {
        sistema.mostrarDialogoRegistro();
    }
    
    private void gestionarUsuarios() {
        sistema.gestionarUsuarios();
    }
    
    private void confirmarCerrarSesion() {
        int confirmacion = JOptionPane.showConfirmDialog(frame,
            "¿Está seguro de que desea cerrar sesión?\n\n" +
            "Se perderán los datos no guardados en la sesión actual.",
            "Cerrar Sesión - Play&Win UNAB", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            usuarioActual = null;
            
            // Actualizar paneles para mostrar estado "sin sesión"
            actualizarPanelesDespuesLogin();
            
            // Volver a pantalla de bienvenida
            cardLayout.show(mainPanel, "bienvenida");
            
            JOptionPane.showMessageDialog(frame, 
                "✅ Sesión cerrada exitosamente\n\n" +
                "Gracias por usar Play&Win UNAB\n" +
                "¡Vuelve pronto!",
                "Sesión Cerrada", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    // ========== MÉTODOS DE JUEGO ==========
    
    private void jugarRuleta(Actividad ruleta) {
        if (usuarioActual == null) {
            JOptionPane.showMessageDialog(frame, "Debe iniciar sesión para jugar");
            return;
        }
        sistema.jugarRuleta(usuarioActual, ruleta, frame);
    }
    
    private void jugarApuesta(Actividad apuesta) {
        if (usuarioActual == null) {
            JOptionPane.showMessageDialog(frame, "Debe iniciar sesión para jugar");
            return;
        }
        
        String puntosStr = JOptionPane.showInputDialog(frame, 
            "¿Cuántos puntos quieres apostar?\nPuntos disponibles: " + usuarioActual.getPuntos());
        
        if (puntosStr == null) return; // Usuario canceló
        
        try {
            int puntosApostados = Integer.parseInt(puntosStr);
            if (puntosApostados <= 0) {
                JOptionPane.showMessageDialog(frame, "Debe apostar un número positivo de puntos");
                return;
            }
            sistema.jugarApuesta(usuarioActual, apuesta, puntosApostados, frame);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Cantidad de puntos no válida");
        }
    }
    
    private void jugarOtroJuego(Actividad juego) {
        if (usuarioActual == null) {
            JOptionPane.showMessageDialog(frame, "Debe iniciar sesión para jugar");
            return;
        }
        
        if (juego.getNombre().contains("Trivia")) {
            sistema.jugarTrivia(usuarioActual, frame);
        } else if (juego.getNombre().contains("Adivinanza")) {
            sistema.jugarAdivinanzas(usuarioActual, frame);
        } else {
            JOptionPane.showMessageDialog(frame, 
                "Unido a: " + juego.getNombre() + "\n¡Juega para ganar puntos!");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PlayWinUNAB();
        });
    }
}