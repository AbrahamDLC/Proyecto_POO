package frontend.PanelesMetodos;

import Matrices.GaussSeidel;
import Matrices.Matriz;
import frontend.PersistenciaDatos.ManejoTxt;
import frontend.PersistenciaDatos.GuardarCargarDatos;
import frontend.PersistenciaDatos.SistemaGuardado;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.IOException;

public class PanelGaussSeidel extends JPanel implements GuardarCargarDatos {
    //==== CONSTANTES====///
    private static final Color FONDO = new Color(233, 235, 240);
    private static final Color AZUL_TITULO = new Color(29, 70, 115);
    private static final Color VERDE_CALCULAR = new Color(16, 96, 6);
    private static final Border MARGEN = BorderFactory.createEmptyBorder(10, 30, 10, 30);
    private static final int N_INICIAL = 5;
    private static final int ANCHO = 800;

    //====PANELES====///
    private final JPanel panelTitulo = new JPanel();
    private final JPanel panelDescripcion = new JPanel();
    private final JPanel panelCapturaSistema = new JPanel();
    private final JPanel panelResultado = new JPanel();
    private final JPanel panelOpciones = new JPanel();

    //Instanceamos el metodo a usar
    private final GaussSeidel gaussSeidel = new GaussSeidel();
    private int n = N_INICIAL;
    private boolean cargarActivo;

    // Nombres de las tarjetas del CardLayout
    private static final String CARD_TAMANIO = "CARD_TAMANIO";
    private static final String CARD_EJEMPLO = "CARD_EJEMPLO";
    // Contenedor que alterna entre "elegir tamaño" y "elegir sistema guardado"
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contenedor = new JPanel(cardLayout);
    private final JPanel panelCapturaN = new JPanel();
    private final JPanel panelSeleccionEjemplo = new JPanel();

    //Panel titulo
    private JLabel lbTitulo;
    //PanelDescripcion
    private JLabel lbDescripcion;
    //Panel Caputra sistema
    private JLabel lbTamanioSistema;
    private JTextField txtTamanioSistema;
    //Panel captura sistema
    JPanel panelSistema;
    private JTextField[][] txtSistemaCompleto;
    //Panel Solucion
    private JLabel lbResultado = new JLabel("Solución: ");
    private JTextField[] txtVectorSolucion;

    //====BOTOTNES====//
    private JButton btnSalir;
    private JButton btnSalirCargar;
    private JButton btnLimpiar;
    private JButton btnCargar;
    private JButton btnGuardar;
    private JButton btnCalcular;

    private JButton btnSiguienteN;
    private JButton btnAnteriorN;

    //Panel seleccion Ejemplo
    private JComboBox<SistemaGuardado> cbSistemas = new JComboBox<>();
    private JLabel lbSeleccionSistema = new JLabel("Seleccione un sistema: ");

    //Sistemas gaurdados
    List<SistemaGuardado> sistemas;

    public PanelGaussSeidel() {
        cargarDatos();

        setLayout(new BorderLayout());
        TitledBorder border = BorderFactory.createTitledBorder("");
        border.setTitleColor(Color.BLACK);
        setBorder(border);

        contenedor.add(panelCapturaN,CARD_TAMANIO);
        contenedor.add(panelSeleccionEjemplo,CARD_EJEMPLO);

        cardLayout.show(contenedor,CARD_TAMANIO);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

        panelPrincipal.add(panelTitulo);
        panelPrincipal.add(panelDescripcion);
        panelPrincipal.add(panelCapturaSistema);
        panelPrincipal.add(contenedor);
        panelPrincipal.add(panelResultado);
        panelPrincipal.add(panelOpciones);

        add(panelPrincipal);

        //Misma alineacion horizontal para los 4 paneles; si no, BoxLayout desplaza alguno
        for (JPanel p : new JPanel[]{panelTitulo, panelDescripcion, panelCapturaSistema, contenedor, panelResultado, panelOpciones}) {
            p.setAlignmentX(Component.LEFT_ALIGNMENT);
        }
        //*PANEL TITULO*//
        lbTitulo = new JLabel("MÉTODO DE GAUSS-SEIDEL");
        lbTitulo.setFont(new Font("Arial", Font.BOLD, 40));//Tipo de letra
        lbTitulo.setForeground(Color.WHITE);//Color de la letra
        lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lbTitulo.setVerticalAlignment(SwingConstants.CENTER);
        panelTitulo.setBackground(AZUL_TITULO);
        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.add(lbTitulo, BorderLayout.CENTER);

        //*PANEL DESCRIPCION*//
        panelDescripcion.setLayout(new BorderLayout());
        panelDescripcion.setBackground(FONDO);
        panelDescripcion.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        lbDescripcion = new JLabel("Ingrese el sistema de ecuaciones (debe ser estrictamente dominante): ");
        lbDescripcion.setFont(new Font("Arial", Font.BOLD, 13));
        panelDescripcion.add(lbDescripcion, BorderLayout.WEST);

        //*PANEL CAPTURA DE DATOS*//
        JPanel panelBotonesN = new JPanel();
        panelBotonesN.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 10));
        panelBotonesN.setBackground(FONDO);
        btnSiguienteN = new JButton(">");
        btnSiguienteN.setMaximumSize(new Dimension(5, 20));
        btnAnteriorN = new JButton("<");
        btnAnteriorN.setMaximumSize(new Dimension(5, 20));
        btnSiguienteN.addActionListener(e -> siguienteN());
        btnAnteriorN.addActionListener(e -> anteriorN());

        JPanel panelMostrarN = new JPanel();
        panelMostrarN.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 10));
        panelMostrarN.setBackground(FONDO);
        lbTamanioSistema = new JLabel("Tamaño del sistema de ecuaciones (nxn):");
        txtTamanioSistema = new JTextField(1);
        txtTamanioSistema.setText("" + n);
        txtTamanioSistema.setEditable(false);
        txtTamanioSistema.setFocusable(false); // quita el cursor parpadeante
        txtTamanioSistema.setMaximumSize(new Dimension(10, 10));
        panelMostrarN.add(lbTamanioSistema);
        panelMostrarN.add(txtTamanioSistema);
        panelMostrarN.add(btnAnteriorN);
        panelMostrarN.add(btnSiguienteN);

        panelCapturaN.setLayout(new GridLayout(2, 1, 15, 0));
        panelCapturaN.setBackground(FONDO);
        panelCapturaN.setBorder(MARGEN);
        panelCapturaN.add(panelMostrarN);

        //*PANEL SELECCION SISTEMA*//
        panelSeleccionEjemplo.setBackground(FONDO);
        panelSeleccionEjemplo.setLayout(new FlowLayout(FlowLayout.LEFT,0,10));
        panelSeleccionEjemplo.setBorder(MARGEN);
        cbSistemas.setPreferredSize(new Dimension(450,20));
        panelSeleccionEjemplo.add(lbSeleccionSistema);
        panelSeleccionEjemplo.add(cbSistemas);

        cbSistemas.addActionListener(e -> {
            SistemaGuardado seleccionado = (SistemaGuardado) cbSistemas.getSelectedItem();
            if (seleccionado != null) {
                cargarSistemaEnCampos(seleccionado);
            }
            cargarActivo = true;

            for(int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    txtSistemaCompleto[i][j].setEditable(false);
                    txtSistemaCompleto[i][j].setFocusable(false);
                }
                txtSistemaCompleto[i][n].setEditable(false);
                txtSistemaCompleto[i][n].setFocusable(false);
            }
        });

        //**PANEL CAPTURA SISTEMA*//
        panelCapturaSistema.setLayout(new BorderLayout());
        panelCapturaSistema.setBackground(FONDO);
        panelCapturaSistema.setBorder(MARGEN);

        panelSistema = new JPanel();
        actualizarPanelSistema(n);
        panelSistema.setBackground(FONDO);

        panelCapturaSistema.add(panelSistema, BorderLayout.CENTER);

        //*PANEL RESULTADO*//
        actualizarPanelResultado(n);
        panelResultado.setBackground(FONDO);
        panelResultado.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelResultado.setBorder(MARGEN);

        //*PANEL OPCIONES*//
        panelOpciones.setBackground(FONDO);
        panelOpciones.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelOpciones.setBorder(MARGEN);

        btnSalir = new JButton("REGRESAR");

        btnSalirCargar = new JButton("INGRESAR SISTEMA");
        btnSalirCargar.addActionListener(e -> {
            cargarActivo = false;
            for(int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    txtSistemaCompleto[i][j].setEditable(true);
                    txtSistemaCompleto[i][j].setFocusable(true);
                }
                txtSistemaCompleto[i][n].setEditable(true);
                txtSistemaCompleto[i][n].setFocusable(true);
            }
            cardLayout.show(contenedor,CARD_TAMANIO);

            panelOpciones.remove(btnSalirCargar);
            panelOpciones.remove(btnCalcular);

            panelOpciones.add(btnSalir);
            panelOpciones.add(btnLimpiar);
            panelOpciones.add(btnCargar);
            panelOpciones.add(btnCalcular);
            panelOpciones.revalidate();
            panelOpciones.repaint();

            limpiar();
            n = 5;
            txtTamanioSistema.setText(String.valueOf(n));
            actualizarPanelResultado(n);
            actualizarPanelSistema(n);
        });

        btnLimpiar = new JButton("LIMPIAR");
        btnLimpiar.addActionListener(e -> limpiar());

        btnCargar = new JButton("CARGAR");
        btnCargar.addActionListener(e -> {
            cargarDatos();
            cardLayout.show(contenedor,CARD_EJEMPLO);
            cargarActivo = true;

            panelOpciones.remove(btnSalir);
            panelOpciones.remove(btnLimpiar);
            panelOpciones.remove(btnCargar);
            panelOpciones.remove(btnCalcular);

            panelOpciones.add(btnSalirCargar);
            panelOpciones.add(btnCalcular);
            panelOpciones.revalidate();
            panelOpciones.repaint();
            limpiar();

        });

        btnGuardar = new JButton("GUARDAR");
        btnGuardar.addActionListener(e -> guardarDatos());

        btnCalcular = new JButton("CALCULAR");
        btnCalcular.addActionListener(e -> calcular());

        btnSalir.setForeground(Color.RED);
        btnCalcular.setForeground(VERDE_CALCULAR);

        panelOpciones.add(btnSalir);
        panelOpciones.add(btnLimpiar);
        panelOpciones.add(btnCargar);
        panelOpciones.add(btnCalcular);

        //Definir el tamanio de todos los paneles
        panelTitulo.setPreferredSize(new Dimension(ANCHO, 90));
        panelTitulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        panelDescripcion.setPreferredSize(new Dimension(ANCHO, 30));
        panelDescripcion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        panelCapturaSistema.setPreferredSize(new Dimension(ANCHO, 359));
        panelCapturaSistema.setMaximumSize(new Dimension(Integer.MAX_VALUE, 359));

        contenedor.setPreferredSize(new Dimension(ANCHO, 100));
        contenedor.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        panelResultado.setPreferredSize(new Dimension(ANCHO, 50));
        panelResultado.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        panelOpciones.setPreferredSize(new Dimension(ANCHO, 70));
        panelOpciones.setMaximumSize(new Dimension(Integer.MAX_VALUE,70));
    }

    //Metodos de los botones
    private void siguienteN() {
        if (n < 5) {
            n++;
        }
        txtTamanioSistema.setText(String.valueOf(n));
        actualizarPanelSistema(n);
        actualizarPanelResultado(n);
        limpiar();
        panelOpciones.remove(btnGuardar);
        panelOpciones.revalidate();
        panelOpciones.repaint();
    }
    private void anteriorN() {
        if (n > 2) {
            n--;
        }
        txtTamanioSistema.setText(String.valueOf(n));
        actualizarPanelSistema(n);
        actualizarPanelResultado(n);
        limpiar();
        panelOpciones.remove(btnGuardar);
        panelOpciones.revalidate();
        panelOpciones.repaint();
    }
    private void limpiar() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                txtSistemaCompleto[i][j].setText("");
            }
            txtSistemaCompleto[i][n].setText("");
            txtVectorSolucion[i].setText("");
        }

        panelOpciones.remove(btnGuardar);
        panelOpciones.revalidate();
        panelOpciones.repaint();
    }
    private void calcular() {
        double[][] matriz = obtenerMatriz();
        if(matriz ==  null){
            return;
        }

        String[] resultadoStr;
        try {
            resultadoStr = gaussSeidel.gaussSeidel(matriz);
        } catch (IllegalArgumentException ex) {
            //No es estrictamente dominante o no convergio
            for (int i = 0; i < n; i++) {
                txtVectorSolucion[i].setText("");
            }
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return;
        }

        for(int i  = 0; i < n; i++){
            txtVectorSolucion[i].setText(resultadoStr[i]);
        }

        if(!cargarActivo){
            panelOpciones.remove(btnCalcular);
            panelOpciones.add(btnGuardar);
            panelOpciones.add(btnCalcular);
            panelOpciones.revalidate();
            panelOpciones.repaint();
        }else{
            panelOpciones.remove(btnSalir);
            panelOpciones.remove(btnLimpiar);
            panelOpciones.remove(btnCargar);
            panelOpciones.remove(btnCalcular);

            panelOpciones.add(btnSalirCargar);
            panelOpciones.add(btnCalcular);
            panelOpciones.revalidate();
            panelOpciones.repaint();
        }


    }

    //Metodos para actualizar paneles
    private void actualizarPanelSistema(int n) {
        panelSistema.removeAll();
        panelSistema.setLayout(new GridLayout(n, 1, 0, 10));
        txtSistemaCompleto = new JTextField[n][n+1];

        for (int i = 0; i < n; i++) {
            JPanel fila = new JPanel();
            fila.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
            fila.setBackground(new Color(233, 235, 240));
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
    private void actualizarPanelResultado(int n){
        txtVectorSolucion = new JTextField[n];
        panelResultado.removeAll();
        panelResultado.add(lbResultado);
        for(int i = 0; i < n; i++){
            txtVectorSolucion[i] = new JTextField(5);
            txtVectorSolucion[i].setPreferredSize(new Dimension(60, 25));
            txtVectorSolucion[i].setEditable(false);
            txtVectorSolucion[i].setFocusable(false);
            panelResultado.add(new JLabel(Matriz.INCOGNITAS[i]+" = "));
            panelResultado.add(txtVectorSolucion[i]);
        }
        panelResultado.revalidate();
        panelResultado.repaint();
    }

    //Metodo para obtener matriz ingresada por el usurario
    private double[][] obtenerMatriz(){
        double[][] matriz = new double[n][n + 1];
        for(int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                try {
                    matriz[i][j] =  Double.parseDouble(txtSistemaCompleto[i][j].getText());
                }catch (Exception e){
                    JOptionPane.showMessageDialog(null,"Ingrese datos correctos");
                    return null;
                }
            }
            try {
                matriz[i][n] =  Double.parseDouble(txtSistemaCompleto[i][n].getText());
            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"Ingrese datos correctos");
                return null;
            }
        }

        return matriz;
    }

    //Guardar y cargar datos
    @Override
    public void guardarDatos(){
        try {

            String nombre = JOptionPane.showInputDialog(this, "Nombre del sistema:");

            if (nombre == null || nombre.isBlank()) {
                return;
            }

            double[][] matriz = obtenerMatriz();
            if (matriz == null){
                return;
            }
            ManejoTxt.guardar(nombre, matriz);
            JOptionPane.showMessageDialog(this, "Sistema guardado correctamente");

        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el sistema: " + e.getMessage());
        }
    }
    public void cargarDatos(){
        cbSistemas.removeAllItems();
        try {
            sistemas = ManejoTxt.cargarTodos();

        } catch (IOException e) {
            sistemas = new ArrayList<>();
            JOptionPane.showMessageDialog(this, "No se pudieron cargar los sistemas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        for(SistemaGuardado sistemas: sistemas){
            cbSistemas.addItem(sistemas);
        }
    }
    private void cargarSistemaEnCampos(SistemaGuardado sistema) {

        double[][] matriz = sistema.getMatriz();

        n = matriz.length;

        // Primero generamos los campos necesarios
        actualizarPanelSistema(n);
        actualizarPanelResultado(n);

        // Después colocamos los valores recuperados
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n + 1; j++) {

                txtSistemaCompleto[i][j].setText(
                        String.valueOf(matriz[i][j])
                );
            }
        }
    }

    //Getter
    public JButton getBtnSalir() {
        return btnSalir;
    }
}