package frontend.PanelesMetodos;

import Matrices.Gauss;
import Matrices.Matriz;
import frontend.PersistenciaDatos.GuardarCargarDatos;
import frontend.PersistenciaDatos.ManejoTxt;
import frontend.PersistenciaDatos.SistemaGuardado;

import java.awt.*;
import java.io.IOException;
import java.util.List;
import javax.swing.*;
import javax.swing.border.Border;

public class PanelPrueba extends JPanel implements GuardarCargarDatos{
    // ===================== CONSTANTES =====================
    private static final Color FONDO = new Color(233, 235, 240);
    private static final Color AZUL_TITULO = new Color(29, 70, 115);
    private static final Color VERDE_CALCULAR = new Color(16, 96, 6);
    private static final Border MARGEN = BorderFactory.createEmptyBorder(10, 30, 10, 30);

    private static final int MIN_N = 2;
    private static final int MAX_N = 5;
    private static final int N_INICIAL = 5;
    private static final int ANCHO = 800;

    // Nombres de las "tarjetas" del CardLayout
    private static final String CARD_TAMANIO = "N";
    private static final String CARD_EJEMPLO = "EJEMPLO";

    // ===================== ESTADO =====================
    private final Gauss gauss = new Gauss();
    private int n = N_INICIAL;
    private boolean cargarActivo;   // true = se está viendo un sistema guardado

    // ===================== COMPONENTES =====================
    // Paneles de la pantalla (de arriba hacia abajo)
    private final JPanel panelTitulo = new JPanel();
    private final JPanel panelDescripcion = new JPanel();
    private final JPanel panelCapturaSistema = new JPanel();
    private final JPanel panelResultado = new JPanel();
    private final JPanel panelOpciones = new JPanel();

    // Contenedor que alterna entre "elegir tamaño" y "elegir sistema guardado"
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contenedor = new JPanel(cardLayout);
    private final JPanel panelCapturaN = new JPanel();
    private final JPanel panelSeleccionEjemplo = new JPanel();

    // Captura y resultado
    private final JPanel panelSistema = new JPanel();
    private final JTextField txtTamanioSistema = new JTextField(1);
    private final JComboBox<SistemaGuardado> cbSistemas = new JComboBox<>();
    private JTextField[][] txtSistemaCompleto;
    private JTextField[] txtVectorSolucion;

    // Botones
    private final JButton btnSalir = new JButton("REGRESAR");
    private final JButton btnLimpiar = new JButton("LIMPIAR");
    private final JButton btnCargar = new JButton("CARGAR");
    private final JButton btnGuardar = new JButton("GUARDAR");
    private final JButton btnSalirCargar = new JButton("INGRESAR SISTEMA");

    // ===================== CONSTRUCTOR =====================
    public PanelPrueba() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(""));

        crearPanelTitulo();
        crearPanelDescripcion();
        crearPanelCapturaN();
        crearPanelSeleccionSistema();
        crearPanelCapturaSistema();
        crearPanelResultado();
        crearPanelOpciones();
        armarPanelPrincipal();
    }

    // ===================== CONSTRUCCIÓN DE LA INTERFAZ =====================
    private void crearPanelTitulo() {
        JLabel lbTitulo = new JLabel("MÉTODO DE GAUSS", SwingConstants.CENTER);
        lbTitulo.setFont(new Font("Arial", Font.BOLD, 40));
        lbTitulo.setForeground(Color.WHITE);

        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.setBackground(AZUL_TITULO);
        panelTitulo.add(lbTitulo, BorderLayout.CENTER);
        fijarAltura(panelTitulo, 90);
    }

    private void crearPanelDescripcion() {
        JLabel lbDescripcion = new JLabel("Ingrese el sistema de ecuaciones: ");
        lbDescripcion.setFont(new Font("Arial", Font.BOLD, 13));

        estilizar(panelDescripcion, new BorderLayout(), MARGEN);
        panelDescripcion.add(lbDescripcion, BorderLayout.WEST);
        fijarAltura(panelDescripcion, 30);
    }

    /** Fila "Tamaño del sistema: [n] < >". */
    private void crearPanelCapturaN() {
        JButton btnAnterior = new JButton("<");
        JButton btnSiguiente = new JButton(">");
        btnAnterior.addActionListener(e -> cambiarN(n - 1));
        btnSiguiente.addActionListener(e -> cambiarN(n + 1));

        txtTamanioSistema.setText(String.valueOf(n));
        txtTamanioSistema.setEditable(false);
        txtTamanioSistema.setFocusable(false); // quita el cursor parpadeante

        JPanel panelMostrarN = new JPanel();
        estilizar(panelMostrarN, new FlowLayout(FlowLayout.LEFT, 5, 10), null);
        panelMostrarN.add(new JLabel("Tamaño del sistema de ecuaciones (nxn):"));
        panelMostrarN.add(txtTamanioSistema);
        panelMostrarN.add(btnAnterior);
        panelMostrarN.add(btnSiguiente);

        estilizar(panelCapturaN, new BorderLayout(), MARGEN);
        panelCapturaN.add(panelMostrarN, BorderLayout.NORTH);
    }

    /** Fila "Seleccione un sistema: [combo]". */
    private void crearPanelSeleccionSistema() {
        estilizar(panelSeleccionEjemplo, new FlowLayout(FlowLayout.LEFT, 0, 10), MARGEN);

        cbSistemas.setPreferredSize(new Dimension(450, 20));
        cbSistemas.addActionListener(e -> mostrarSistemaSeleccionado());

        panelSeleccionEjemplo.add(new JLabel("Seleccione un sistema: "));
        panelSeleccionEjemplo.add(cbSistemas);
    }

    private void crearPanelCapturaSistema() {
        estilizar(panelCapturaSistema, new BorderLayout(), MARGEN);
        panelSistema.setBackground(FONDO);
        actualizarPanelSistema();
        panelCapturaSistema.add(panelSistema, BorderLayout.CENTER);
        fijarAltura(panelCapturaSistema, 359);
    }

    private void crearPanelResultado() {
        estilizar(panelResultado, new FlowLayout(FlowLayout.LEFT, 10, 0),
                BorderFactory.createEmptyBorder(10, 30, 20, 30));
        actualizarPanelResultado();
        fijarAltura(panelResultado, 50);
    }

    private void crearPanelOpciones() {
        JButton btnCalcular = new JButton("CALCULAR");

        btnSalir.setForeground(Color.RED);
        btnCalcular.setForeground(VERDE_CALCULAR);

        btnLimpiar.addActionListener(e -> limpiar());
        btnCargar.addActionListener(e -> entrarModoCarga());
        btnGuardar.addActionListener(e -> guardarDatos());
        btnSalirCargar.addActionListener(e -> salirModoCarga());
        btnCalcular.addActionListener(e -> calcular());

        // Todos los botones se agregan UNA sola vez; después solo se muestran u ocultan
        btnGuardar.setVisible(false);
        btnSalirCargar.setVisible(false);

        estilizar(panelOpciones, new FlowLayout(FlowLayout.CENTER, 10, 0), MARGEN);
        panelOpciones.add(btnSalir);
        panelOpciones.add(btnLimpiar);
        panelOpciones.add(btnCargar);
        panelOpciones.add(btnGuardar);
        panelOpciones.add(btnSalirCargar);
        panelOpciones.add(btnCalcular);
        fijarAltura(panelOpciones, 70);
    }

    private void armarPanelPrincipal() {
        contenedor.add(panelCapturaN, CARD_TAMANIO);
        contenedor.add(panelSeleccionEjemplo, CARD_EJEMPLO);
        cardLayout.show(contenedor, CARD_TAMANIO);
        fijarAltura(contenedor, 100);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.add(panelTitulo);
        panelPrincipal.add(panelDescripcion);
        panelPrincipal.add(panelCapturaSistema);
        panelPrincipal.add(contenedor);
        panelPrincipal.add(panelResultado);
        panelPrincipal.add(panelOpciones);

        add(panelPrincipal, BorderLayout.CENTER);
    }

    // ===================== AYUDANTES DE ESTILO =====================
    private static void estilizar(JPanel panel, LayoutManager layout, Border borde) {
        panel.setLayout(layout);
        panel.setBackground(FONDO);
        if (borde != null) {
            panel.setBorder(borde);
        }
    }

    /** Alto fijo, ancho flexible y misma alineación horizontal (si no, BoxLayout desplaza alguno). */
    private static void fijarAltura(JComponent componente, int alto) {
        componente.setPreferredSize(new Dimension(ANCHO, alto));
        componente.setMaximumSize(new Dimension(Integer.MAX_VALUE, alto));
        componente.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // ===================== CAMPOS DEL SISTEMA Y DE LA SOLUCIÓN =====================
    private void actualizarPanelSistema() {
        panelSistema.removeAll();
        panelSistema.setLayout(new GridLayout(n, 1, 0, 10));
        txtSistemaCompleto = new JTextField[n][n + 1];

        for (int i = 0; i < n; i++) {
            JPanel fila = new JPanel();
            estilizar(fila, new FlowLayout(FlowLayout.CENTER, 5, 0), null);

            for (int j = 0; j < n; j++) {
                txtSistemaCompleto[i][j] = new JTextField(5);
                txtSistemaCompleto[i][j].setPreferredSize(new Dimension(15, 20));
                fila.add(txtSistemaCompleto[i][j]);

                String operador = (j == n - 1) ? " = " : " + ";
                fila.add(new JLabel(String.valueOf(Matriz.INCOGNITAS[j]) + operador));
            }

            txtSistemaCompleto[i][n] = new JTextField(5);
            fila.add(txtSistemaCompleto[i][n]);
            panelSistema.add(fila);
        }

        panelSistema.revalidate();
        panelSistema.repaint();
    }

    private void actualizarPanelResultado() {
        txtVectorSolucion = new JTextField[n];
        panelResultado.removeAll();
        panelResultado.add(new JLabel("Solución: "));

        for (int i = 0; i < n; i++) {
            txtVectorSolucion[i] = new JTextField(5);
            txtVectorSolucion[i].setPreferredSize(new Dimension(60, 25));
            txtVectorSolucion[i].setEditable(false);
            txtVectorSolucion[i].setFocusable(false);

            panelResultado.add(new JLabel(Matriz.INCOGNITAS[i] + " = "));
            panelResultado.add(txtVectorSolucion[i]);
        }

        panelResultado.revalidate();
        panelResultado.repaint();
    }

    private void setCamposEditables(boolean editable) {
        for (JTextField[] fila : txtSistemaCompleto) {
            for (JTextField campo : fila) {
                campo.setEditable(editable);
                campo.setFocusable(editable);
            }
        }
    }

    // ===================== TAMAÑO DEL SISTEMA =====================
    /** Cambia el tamaño solo si el nuevo valor está dentro del rango permitido. */
    private void cambiarN(int nuevoN) {
        if (nuevoN < MIN_N || nuevoN > MAX_N) {
            return;
        }
        establecerN(nuevoN);
    }

    /** Reconstruye los campos para un tamaño dado y actualiza lo que se muestra en pantalla. */
    private void establecerN(int nuevoN) {
        n = nuevoN;
        txtTamanioSistema.setText(String.valueOf(n));
        actualizarPanelSistema();
        actualizarPanelResultado();
        mostrarBotonGuardar(false);
    }

    // ===================== ACCIONES DE LOS BOTONES =====================
    private void limpiar() {
        for (JTextField[] fila : txtSistemaCompleto) {
            for (JTextField campo : fila) {
                campo.setText("");
            }
        }
        for (JTextField campo : txtVectorSolucion) {
            campo.setText("");
        }
        mostrarBotonGuardar(false);
    }

    private void calcular() {
        double[][] matriz = obtenerMatriz();
        if (matriz == null) {
            return;
        }

        String[] resultado = gauss.gauss(matriz);
        for (int i = 0; i < n; i++) {
            txtVectorSolucion[i].setText(resultado[i]);
        }

        // Solo tiene sentido guardar un sistema capturado a mano, no uno ya guardado
        mostrarBotonGuardar(!cargarActivo);
    }

    /** Lee la matriz aumentada de los campos. Devuelve null (y avisa) si hay un dato inválido. */
    private double[][] obtenerMatriz() {
        double[][] matriz = new double[n][n + 1];
        try {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j <= n; j++) {
                    matriz[i][j] = Double.parseDouble(txtSistemaCompleto[i][j].getText());
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese datos correctos");
            return null;
        }
        return matriz;
    }

    // ===================== MODO "SISTEMA GUARDADO" =====================
    private void entrarModoCarga() {
        if (!recargarSistemas()) {
            return;
        }
        if (cbSistemas.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "Todavía no hay sistemas guardados");
            return;
        }
        activarModoCarga(true);
        mostrarSistemaSeleccionado();   // muestra de una vez el que quedó elegido en el combo
    }

    private void salirModoCarga() {
        activarModoCarga(false);
        establecerN(N_INICIAL);         // campos nuevos, vacíos y editables
    }

    /** Muestra u oculta los botones y la tarjeta que corresponden a cada modo. */
    private void activarModoCarga(boolean activo) {
        cargarActivo = activo;
        cardLayout.show(contenedor, activo ? CARD_EJEMPLO : CARD_TAMANIO);

        btnSalir.setVisible(!activo);
        btnLimpiar.setVisible(!activo);
        btnCargar.setVisible(!activo);
        btnSalirCargar.setVisible(activo);
        mostrarBotonGuardar(false);
    }

    private void mostrarBotonGuardar(boolean visible) {
        btnGuardar.setVisible(visible);
        panelOpciones.revalidate();
        panelOpciones.repaint();
    }

    private void mostrarSistemaSeleccionado() {
        SistemaGuardado sistema = (SistemaGuardado) cbSistemas.getSelectedItem();
        if (sistema != null) {
            cargarSistemaEnCampos(sistema);
        }
    }

    private void cargarSistemaEnCampos(SistemaGuardado sistema) {
        double[][] matriz = sistema.getMatriz();

        n = matriz.length;
        txtTamanioSistema.setText(String.valueOf(n));

        // Primero generamos los campos necesarios
        actualizarPanelSistema();
        actualizarPanelResultado();

        // Después colocamos los valores recuperados
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n; j++) {
                txtSistemaCompleto[i][j].setText(String.valueOf(matriz[i][j]));
            }
        }

        setCamposEditables(false);
    }

    // ===================== GUARDAR Y CARGAR (archivo) =====================
    @Override
    public void guardarDatos() {
        double[][] matriz = obtenerMatriz();
        if (matriz == null) {
            return;
        }

        String nombre = JOptionPane.showInputDialog(this, "Nombre del sistema:");
        if (nombre == null || nombre.isBlank()) {
            return;
        }

        try {
            ManejoTxt.guardar(nombre.trim(), matriz);
            JOptionPane.showMessageDialog(this, "Sistema guardado correctamente");
        } catch (IOException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el sistema: " + e.getMessage());
        }
    }

    @Override
    public void cargarDatos() {
        recargarSistemas();
    }

    /** Lee el archivo y rellena el combo. Devuelve false si hubo un error al leerlo. */
    private boolean recargarSistemas() {
        try {
            List<SistemaGuardado> sistemas = ManejoTxt.cargarTodos();
            // Se cambia el modelo completo: así no se duplican elementos ni se disparan eventos
            cbSistemas.setModel(new DefaultComboBoxModel<>(sistemas.toArray(new SistemaGuardado[0])));
            return true;
        } catch (IOException e) {
            cbSistemas.setModel(new DefaultComboBoxModel<>());
            JOptionPane.showMessageDialog(this,
                    "No se pudieron cargar los sistemas: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    // ===================== GETTER =====================
    public JButton getBtnSalir() {
        return btnSalir;
    }
}