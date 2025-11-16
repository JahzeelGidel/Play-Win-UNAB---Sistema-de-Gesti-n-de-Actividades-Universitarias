import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PanelActividades extends JPanel {
    @SuppressWarnings("unused")
    private PlayWinUNAB parent;
    private Sistema sistema;
    private Usuario usuarioActual;
    private Actividad actividadSeleccionada;

    public PanelActividades(PlayWinUNAB parent, Sistema sistema, Usuario usuarioActual) {
        this.parent = parent;
        this.sistema = sistema;
        this.usuarioActual = usuarioActual;
        initUI();
    }

    private void initUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(createActividadesList(), gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2; gbc.weighty = 0.2;
        add(createComentariosPanel(), gbc);
    }

    private JScrollPane createActividadesList() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

        for (Actividad a : sistema.getTodasActividades()) {
            JPanel item = new JPanel(new BorderLayout());
            item.setBorder(BorderFactory.createLineBorder(Color.GRAY));

            JLabel lbl = new JLabel(a.getNombre() + " - " + a.getPuntos() + " puntos");
            item.add(lbl, BorderLayout.WEST);

            JButton btnInscribir = new JButton("Inscribirse");
            btnInscribir.setToolTipText("Inscríbete en esta actividad");
            btnInscribir.addActionListener(e -> {
                if (usuarioActual != null) {
                    usuarioActual.inscribirActividad(a.getCodigo());
                    usuarioActual.agregarPuntos(a.getPuntos());
                    JOptionPane.showMessageDialog(this, "Inscrito en " + a.getNombre());
                }
            });
            item.add(btnInscribir, BorderLayout.EAST);

            // ⭐ NUEVO: SELECCIONAR ACTIVIDAD AL HACER CLICK
            item.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    actividadSeleccionada = a;
                    JOptionPane.showMessageDialog(null,
                            "Actividad seleccionada: " + a.getNombre(),
                            "Seleccionada",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            });

            panel.add(item);
        }

        return new JScrollPane(panel);
    }

    private JPanel createComentariosPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        JTextField txtComentario = new JTextField(20);

        JButton btnComentar = new JButton("💬 Comentar");
        btnComentar.addActionListener(e -> {
            if (usuarioActual != null && !txtComentario.getText().isEmpty() && actividadSeleccionada != null) {
                Comentario c = new Comentario(usuarioActual.getNombre(), txtComentario.getText(), "General");
                actividadSeleccionada.agregarComentario(c);
                JOptionPane.showMessageDialog(this, "Comentario agregado");
                txtComentario.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Selecciona una actividad antes de comentar.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(new JLabel("Comentario:"));
        panel.add(txtComentario);
        panel.add(btnComentar);

        return panel;
    }
}
