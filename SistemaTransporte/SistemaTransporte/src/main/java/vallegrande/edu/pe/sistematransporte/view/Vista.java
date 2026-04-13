package vallegrande.edu.pe.sistematransporte.view;

import vallegrande.edu.pe.sistematransporte.controller.VehiculoController;
import vallegrande.edu.pe.sistematransporte.model.Vehiculo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Vista extends JFrame {

    // ── Paleta de colores ────────────────────────────────────────────────────
    private static final Color BG_APP        = new Color(15,  23,  42);   // azul muy oscuro
    private static final Color BG_PANEL      = new Color(30,  41,  59);   // panel oscuro
    private static final Color BG_CARD       = new Color(51,  65,  85);   // tarjeta
    private static final Color ACCENT        = new Color(56, 189, 248);   // azul cielo
    private static final Color ACCENT_HOVER  = new Color(14, 165, 233);
    private static final Color BTN_GREEN     = new Color(34, 197,  94);
    private static final Color BTN_GREEN_H   = new Color(22, 163,  74);
    private static final Color BTN_BLUE      = new Color(99, 179, 237);
    private static final Color BTN_BLUE_H    = new Color(66, 153, 225);
    private static final Color BTN_RED       = new Color(239,  68,  68);
    private static final Color BTN_RED_H     = new Color(220,  38,  38);
    private static final Color TXT_MAIN      = new Color(226, 232, 240);
    private static final Color TXT_MUTED     = new Color(148, 163, 184);
    private static final Color TBL_HEADER_BG = new Color(56, 189, 248);
    private static final Color TBL_ROW_ODD   = new Color(30,  41,  59);
    private static final Color TBL_ROW_EVEN  = new Color(51,  65,  85);
    private static final Color TBL_SEL       = new Color(14, 165, 233, 120);
    private static final Color FIELD_BG      = new Color(15,  23,  42);
    private static final Color FIELD_BORDER  = new Color(56, 189, 248, 80);

    // ── Componentes ──────────────────────────────────────────────────────────
    private JComboBox<String> cbTipo;
    private JTextField txtMarca, txtModelo, txtBuscar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotal;
    private JButton btnAdd, btnEdit, btnDelete, btnClear;

    private final VehiculoController controller = new VehiculoController();
    private int filaSeleccionada = -1;

    // ── Fuentes ──────────────────────────────────────────────────────────────
    private static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD, 20);
    private static final Font FONT_LABEL  = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BOLD   = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_BTN    = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_FIELD  = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 13);

    public Vista() {
        configurarVentana();
        JPanel root = crearRoot();
        root.add(crearHeader(), BorderLayout.NORTH);
        root.add(crearCuerpo(), BorderLayout.CENTER);
        add(root);
        setVisible(true);
    }

    // ── Ventana principal ────────────────────────────────────────────────────
    private void configurarVentana() {
        setTitle("🚌 Sistema de Transporte");
        setSize(780, 620);
        setMinimumSize(new Dimension(700, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private JPanel crearRoot() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG_APP);
        return root;
    }

    // ── HEADER ───────────────────────────────────────────────────────────────
    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_PANEL);
        header.setBorder(new EmptyBorder(18, 28, 18, 28));

        JLabel titulo = new JLabel("🚌  Sistema de Transporte");
        titulo.setFont(FONT_TITLE);
        titulo.setForeground(ACCENT);
        header.add(titulo, BorderLayout.WEST);

        lblTotal = new JLabel("Total: 0 vehículos");
        lblTotal.setFont(FONT_LABEL);
        lblTotal.setForeground(TXT_MUTED);
        header.add(lblTotal, BorderLayout.EAST);

        // línea inferior decorativa
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, ACCENT),
                new EmptyBorder(16, 28, 16, 28)
        ));
        return header;
    }

    // ── CUERPO ───────────────────────────────────────────────────────────────
    private JPanel crearCuerpo() {
        JPanel body = new JPanel(new BorderLayout(0, 16));
        body.setBackground(BG_APP);
        body.setBorder(new EmptyBorder(20, 24, 20, 24));
        body.add(crearPanelFormulario(), BorderLayout.NORTH);
        body.add(crearPanelTabla(),      BorderLayout.CENTER);
        return body;
    }

    // ── FORMULARIO ───────────────────────────────────────────────────────────
    private JPanel crearPanelFormulario() {
        JPanel card = new JPanel(new BorderLayout(0, 14));
        card.setBackground(BG_PANEL);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(FIELD_BORDER, 1, true),
                new EmptyBorder(18, 20, 18, 20)
        ));

        // título del formulario
        JLabel lbl = new JLabel("Registrar vehículo");
        lbl.setFont(FONT_BOLD);
        lbl.setForeground(ACCENT);
        card.add(lbl, BorderLayout.NORTH);

        // campos
        JPanel campos = new JPanel(new GridBagLayout());
        campos.setBackground(BG_PANEL);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 8, 6, 8);
        g.fill   = GridBagConstraints.HORIZONTAL;

        // fila 0 – etiquetas
        g.gridy = 0; g.weightx = 0;
        agregarLabel(campos, g, 0, "Tipo:");
        agregarLabel(campos, g, 1, "Marca:");
        agregarLabel(campos, g, 2, "Modelo:");

        // fila 1 – campos
        g.gridy = 1;
        cbTipo = new JComboBox<>(new String[]{"Bus", "Taxi", "Motocicleta"});
        estilizarCombo(cbTipo);
        g.gridx = 0; g.weightx = 0.8;
        campos.add(cbTipo, g);

        txtMarca = crearCampo("Ej: Toyota");
        g.gridx = 1; g.weightx = 1.2;
        campos.add(txtMarca, g);

        txtModelo = crearCampo("Ej: Corolla 2023");
        g.gridx = 2; g.weightx = 1.5;
        campos.add(txtModelo, g);

        card.add(campos, BorderLayout.CENTER);

        // botones
        card.add(crearPanelBotones(), BorderLayout.SOUTH);
        return card;
    }

    private void agregarLabel(JPanel p, GridBagConstraints g, int col, String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(FONT_LABEL);
        l.setForeground(TXT_MUTED);
        g.gridx = col;
        p.add(l, g);
    }

    private JPanel crearPanelBotones() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        p.setBackground(BG_PANEL);

        btnAdd    = crearBoton("➕  Agregar",  BTN_GREEN,  BTN_GREEN_H);
        btnEdit   = crearBoton("✏️  Editar",   BTN_BLUE,   BTN_BLUE_H);
        btnDelete = crearBoton("🗑️  Eliminar", BTN_RED,    BTN_RED_H);
        btnClear  = crearBoton("🔄  Limpiar",  BG_CARD,    ACCENT);
        btnClear.setForeground(TXT_MUTED);

        p.add(btnAdd);
        p.add(btnEdit);
        p.add(btnDelete);
        p.add(btnClear);

        // Eventos
        btnAdd.addActionListener(e -> accionAgregar());
        btnEdit.addActionListener(e -> accionEditar());
        btnDelete.addActionListener(e -> accionEliminar());
        btnClear.addActionListener(e -> limpiarCampos());

        return p;
    }

    // ── TABLA ────────────────────────────────────────────────────────────────
    private JPanel crearPanelTabla() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 10));
        wrapper.setBackground(BG_APP);

        // buscador
        wrapper.add(crearBarraBusqueda(), BorderLayout.NORTH);

        // tabla
        modeloTabla = new DefaultTableModel(
                new String[]{"#", "Tipo", "Marca", "Modelo"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tabla = new JTable(modeloTabla) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int col) {
                Component c = super.prepareRenderer(renderer, row, col);
                if (isRowSelected(row)) {
                    c.setBackground(new Color(56, 189, 248, 80));
                    c.setForeground(Color.WHITE);
                } else {
                    c.setBackground(row % 2 == 0 ? TBL_ROW_ODD : TBL_ROW_EVEN);
                    c.setForeground(TXT_MAIN);
                }
                return c;
            }
        };

        tabla.setBackground(TBL_ROW_ODD);
        tabla.setForeground(TXT_MAIN);
        tabla.setFont(FONT_FIELD);
        tabla.setRowHeight(36);
        tabla.setGridColor(new Color(51, 65, 85));
        tabla.setShowVerticalLines(false);
        tabla.setIntercellSpacing(new Dimension(0, 1));
        tabla.setSelectionBackground(new Color(56, 189, 248, 100));
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setFillsViewportHeight(true);

        // centrar celdas
        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++)
            tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);

        // columna # más estrecha
        tabla.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabla.getColumnModel().getColumn(0).setMaxWidth(55);

        // encabezado personalizado
        JTableHeader header = tabla.getTableHeader();
        header.setBackground(TBL_HEADER_BG);
        header.setForeground(new Color(15, 23, 42));
        header.setFont(FONT_HEADER);
        header.setPreferredSize(new Dimension(0, 38));
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.CENTER);

        // selección de fila
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                filaSeleccionada = tabla.getSelectedRow();
                if (filaSeleccionada >= 0) cargarFilaEnCampos(filaSeleccionada);
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(FIELD_BORDER, 1, true));
        scroll.getViewport().setBackground(TBL_ROW_ODD);
        scroll.setBackground(TBL_ROW_ODD);

        wrapper.add(scroll, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel crearBarraBusqueda() {
        JPanel p = new JPanel(new BorderLayout(8, 0));
        p.setBackground(BG_APP);

        JLabel lbl = new JLabel("🔍 Buscar por marca:");
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TXT_MUTED);
        p.add(lbl, BorderLayout.WEST);

        txtBuscar = crearCampo("Escribe una marca...");
        p.add(txtBuscar, BorderLayout.CENTER);

        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override public void keyReleased(KeyEvent e) { actualizarTabla(); }
        });

        return p;
    }

    // ── ACCIONES ─────────────────────────────────────────────────────────────
    private void accionAgregar() {
        if (!validarCampos()) return;
        controller.agregar(new Vehiculo(
                cbTipo.getSelectedItem().toString(),
                txtMarca.getText().trim(),
                txtModelo.getText().trim()
        ));
        actualizarTabla();
        limpiarCampos();
        mostrarToast("✅ Vehículo registrado correctamente.");
    }

    private void accionEditar() {
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un vehículo de la tabla para editar.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validarCampos()) return;

        // índice real (puede diferir si hay búsqueda activa)
        String marcaBusqueda = txtBuscar.getText().trim();
        ArrayList<Vehiculo> listaMostrada = controller.buscarPorMarca(marcaBusqueda);
        Vehiculo v = listaMostrada.get(filaSeleccionada);
        int realIdx = controller.getLista().indexOf(v);

        controller.editar(realIdx,
                cbTipo.getSelectedItem().toString(),
                txtMarca.getText().trim(),
                txtModelo.getText().trim());
        actualizarTabla();
        limpiarCampos();
        mostrarToast("✏️ Vehículo actualizado.");
    }

    private void accionEliminar() {
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un vehículo de la tabla para eliminar.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Confirmación obligatoria
        String marcaBusqueda = txtBuscar.getText().trim();
        ArrayList<Vehiculo> listaMostrada = controller.buscarPorMarca(marcaBusqueda);
        Vehiculo v = listaMostrada.get(filaSeleccionada);

        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas eliminar el vehículo?\n\n" +
                "  Tipo:   " + v.getTipo()   + "\n" +
                "  Marca:  " + v.getMarca()  + "\n" +
                "  Modelo: " + v.getModelo(),
                "🗑️ Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            int realIdx = controller.getLista().indexOf(v);
            controller.eliminar(realIdx);
            actualizarTabla();
            limpiarCampos();
            mostrarToast("🗑️ Vehículo eliminado.");
        }
    }

    // ── UTILIDADES UI ────────────────────────────────────────────────────────
    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        String busqueda = (txtBuscar != null) ? txtBuscar.getText().trim() : "";
        ArrayList<Vehiculo> lista = controller.buscarPorMarca(busqueda);
        int n = 1;
        for (Vehiculo v : lista) {
            modeloTabla.addRow(new Object[]{n++, v.getTipo(), v.getMarca(), v.getModelo()});
        }
        lblTotal.setText("Total: " + controller.totalVehiculos() + " vehículo(s)");
        filaSeleccionada = -1;
    }

    private void cargarFilaEnCampos(int fila) {
        String busqueda = txtBuscar.getText().trim();
        ArrayList<Vehiculo> listaMostrada = controller.buscarPorMarca(busqueda);
        if (fila >= 0 && fila < listaMostrada.size()) {
            Vehiculo v = listaMostrada.get(fila);
            cbTipo.setSelectedItem(v.getTipo());
            txtMarca.setText(v.getMarca());
            txtModelo.setText(v.getModelo());
        }
    }

    private void limpiarCampos() {
        cbTipo.setSelectedIndex(0);
        txtMarca.setText("");
        txtModelo.setText("");
        tabla.clearSelection();
        filaSeleccionada = -1;
    }

    private boolean validarCampos() {
        if (txtMarca.getText().trim().isEmpty() || txtModelo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor completa los campos Marca y Modelo.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void mostrarToast(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Sistema de Transporte",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ── HELPERS DE ESTILO ────────────────────────────────────────────────────
    private JTextField crearCampo(String placeholder) {
        JTextField tf = new JTextField() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !isFocusOwner()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setColor(TXT_MUTED);
                    g2.setFont(getFont().deriveFont(Font.ITALIC));
                    g2.drawString(placeholder, 10, getHeight() / 2 + 5);
                    g2.dispose();
                }
            }
        };
        tf.setFont(FONT_FIELD);
        tf.setBackground(FIELD_BG);
        tf.setForeground(TXT_MAIN);
        tf.setCaretColor(ACCENT);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(FIELD_BORDER, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
        tf.setPreferredSize(new Dimension(0, 34));
        return tf;
    }

    private void estilizarCombo(JComboBox<String> cb) {
        cb.setBackground(FIELD_BG);
        cb.setForeground(TXT_MAIN);
        cb.setFont(FONT_FIELD);
        cb.setBorder(BorderFactory.createLineBorder(FIELD_BORDER, 1, true));
        cb.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean sel, boolean focus) {
                JLabel l = (JLabel) super.getListCellRendererComponent(
                        list, value, index, sel, focus);
                l.setBackground(sel ? ACCENT : FIELD_BG);
                l.setForeground(sel ? new Color(15, 23, 42) : TXT_MAIN);
                l.setBorder(new EmptyBorder(5, 10, 5, 10));
                return l;
            }
        });
    }

    private JButton crearBoton(String texto, Color bg, Color hover) {
        JButton btn = new JButton(texto) {
            private boolean hovered = false;
            { addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                @Override public void mouseExited (MouseEvent e) { hovered = false; repaint(); }
            }); }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(hovered ? hover : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BTN);
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        btn.setPreferredSize(new Dimension(btn.getPreferredSize().width, 36));
        return btn;
    }
}
