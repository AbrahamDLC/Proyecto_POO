package frontend.PanelesMetodos;

import Raices.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class PanelSecante extends JPanel{
    //Panel titulo
    private JLabel lbTitulo;
    //Panel Seleccion Ejemplo
    private JComboBox<String> cbEjemplos;
    private JLabel lbEjemplos;
    //Panel descripcion
    private JLabel lbDescripcion;
    private JTextArea txtDescripcion;
    //Panel Caputra de datos
    private JLabel lbValorInicial1;
    private JTextField txtValorInicial1;
    private JLabel lbValorInicial2;
    private JTextField txtValorInicial2;
    private JButton btnCalcular;
    //Panel modelo
    private JTable tablaBiseccion;
    private DefaultTableModel modelo;
    //Panel Opciones
    private JButton btnBorrar;
    private JButton btnSalir;
    private JLabel lbSolucion;
    private JTextField txtSolucion;

    //Instanceamos el metodo a usar
    MetodoSecante secante = new MetodoSecante();
    private ArrayList<String[]> tablaFormat;
    private String solucionStrFormat;

    //Constructor
    public PanelSecante() {
        setLayout(new BorderLayout());
        TitledBorder border = BorderFactory.createTitledBorder("");
        border.setTitleColor(Color.BLACK);
        setBorder(border);

        JPanel panelTitulo = new JPanel();
        JPanel panelEjemplos = new JPanel();
        JPanel panelDescripcion = new JPanel();
        JPanel panelCapturaDatos = new JPanel();
        JPanel panelTabla = new JPanel();
        JPanel panelFinal = new JPanel();

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

        panelPrincipal.add(panelTitulo);
        panelPrincipal.add(panelEjemplos);
        panelPrincipal.add(panelDescripcion);
        panelPrincipal.add(panelCapturaDatos);
        panelPrincipal.add(panelTabla);
        panelPrincipal.add(panelFinal);

        add(panelPrincipal);

        //Misma alineacion horizontal para los 4 paneles; si no, BoxLayout desplaza alguno
        for (JPanel p : new JPanel[]{panelTitulo, panelEjemplos, panelDescripcion, panelCapturaDatos, panelTabla, panelFinal}) {
            p.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        //*PANEL TITULO*//
        lbTitulo = new JLabel("MÉTODO DE LA SECANTE");
        lbTitulo.setFont(new Font("Arial", Font.BOLD, 40));//Tipo de letra
        lbTitulo.setForeground(Color.WHITE);//Color de la letra
        lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lbTitulo.setVerticalAlignment(SwingConstants.CENTER);
        panelTitulo.setBackground(new Color(29, 70, 115));
        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.add(lbTitulo, BorderLayout.CENTER);

        //*PANEL SELECCION EJEMPLO*//
        panelEjemplos.setLayout(new BorderLayout());
        panelEjemplos.setBackground(new Color(233, 235, 240));
        panelEjemplos.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        String[] funciones = {Ejemplo1.toStringFunc(), Ejemplo2.toStringFunc(), Ejemplo3.toStringFunc(), Ejemplo4.toStringFunc()};
        cbEjemplos = new JComboBox<>();
        cbEjemplos.addItem("Seleccione un ejemplo");
        for (int i = 0; i < funciones.length; i++) {
            cbEjemplos.addItem("<html>" + funciones[i] + "</html>");
        }
        lbEjemplos = new JLabel("Ejemplos: ");
        //La descripcion se actualiza al elegir una opcion del combo
        cbEjemplos.addActionListener(e -> btnSeleccionarAction(funciones));

        panelEjemplos.add(lbEjemplos, BorderLayout.WEST);
        panelEjemplos.add(cbEjemplos, BorderLayout.CENTER);

        //*PANEL DESCRIPCION*//
        panelDescripcion.setLayout(new BorderLayout());
        panelDescripcion.setBackground(new Color(233, 235, 240));
        panelDescripcion.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        lbDescripcion = new JLabel("");
        lbDescripcion.setFont(new Font("Arial", Font.PLAIN, 13));

        panelDescripcion.add(lbDescripcion, BorderLayout.CENTER);

        //*PANEL CAPTURA DE DATOS*//
        panelCapturaDatos.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelCapturaDatos.setBackground(new Color(233, 235, 240));
        panelCapturaDatos.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        lbValorInicial1 = new JLabel("Valor inicial: ");
        txtValorInicial1 = new JTextField(8);
        lbValorInicial2 = new JLabel("Segundo valor: ");
        txtValorInicial2 = new JTextField(8);

        panelCapturaDatos.add(lbValorInicial1);
        panelCapturaDatos.add(txtValorInicial1);
        panelCapturaDatos.add(lbValorInicial2);
        panelCapturaDatos.add(txtValorInicial2);

        //Panel tabla
        panelTabla.setLayout(new BorderLayout());
        panelTabla.setBackground(new Color(233,235,240));
        panelTabla.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        String[] columnas = {"n","xn","f(xn)"};
        modelo  = new DefaultTableModel(columnas,0);
        tablaBiseccion = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tablaBiseccion);
        panelTabla.add(scroll,BorderLayout.CENTER);

        //*PANEL FINAL*/
        panelFinal.setLayout(new BoxLayout(panelFinal,BoxLayout.X_AXIS));

        JPanel panelOpciones = new JPanel();
        JPanel panelSolucion =  new JPanel();

        panelFinal.add(panelSolucion);
        panelFinal.add(panelOpciones);

        //*Panel opciones*/
        panelOpciones.setLayout(new FlowLayout(FlowLayout.RIGHT,10,0));
        panelOpciones.setBackground(new Color(233,235,240));
        panelOpciones.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        btnBorrar = new JButton("BORRAR");
        btnCalcular = new JButton("CALCULAR");
        btnSalir = new JButton("REGRESAR");
        btnSalir.setForeground(Color.RED);
        btnCalcular.setForeground(new Color(16, 96, 6));

        btnBorrar.addActionListener(e -> btnBorrarAction());
        btnCalcular.addActionListener(e -> btnCalcularAction());

        panelOpciones.add(btnSalir);
        panelOpciones.add(btnBorrar);
        panelOpciones.add(btnCalcular);
        //*Panel Solucion*/
        panelSolucion.setLayout(new BoxLayout(panelSolucion,BoxLayout.X_AXIS));
        panelSolucion.setBackground(new Color(233,235,240));
        panelSolucion.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 0));

        lbSolucion = new JLabel("Solución: ");
        txtSolucion = new JTextField(8);
        txtSolucion.setFocusable(false);
        txtSolucion.setEditable(false);
        txtSolucion.setFont(new Font("Arial",Font.PLAIN,13));

        panelSolucion.add(lbSolucion);
        panelSolucion.add(txtSolucion);

        //Definir el tamanio de todos los paneles
        panelTitulo.setPreferredSize(new Dimension(800, 90));
        panelTitulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        panelEjemplos.setPreferredSize(new Dimension(800, 70));
        panelEjemplos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

        panelDescripcion.setPreferredSize(new Dimension(800,70));
        panelDescripcion.setMaximumSize(new Dimension(Integer.MAX_VALUE,70));

        panelCapturaDatos.setPreferredSize(new Dimension(800,40));
        panelCapturaDatos.setMaximumSize(new Dimension(Integer.MAX_VALUE,70));

        panelTabla.setPreferredSize(new Dimension(800,359));
        panelTabla.setMaximumSize(new Dimension(Integer.MAX_VALUE,Integer.MAX_VALUE));

        panelOpciones.setPreferredSize(new Dimension(800,70));
        panelOpciones.setMaximumSize(new Dimension(Integer.MAX_VALUE,70));
    }

    //Acciones de los botones
    public void btnBorrarAction(){
        txtValorInicial1.setText("");
        txtValorInicial2.setText("");
        lbDescripcion.setText("");
        cbEjemplos.setSelectedIndex(0);
        modelo.setRowCount(0);
        txtSolucion.setText("");
    }
    public void btnSeleccionarAction(String funciones[]){
        int itemSeleccionado = cbEjemplos.getSelectedIndex();
        if (itemSeleccionado > 0 && itemSeleccionado <= funciones.length){
            lbDescripcion.setText("<html> Solución de "+funciones[itemSeleccionado - 1]+" por el metodo de biseccion, ingrese valores para continuar: </html>");
        }else{
            lbDescripcion.setText("");
        }
    }
    public void btnCalcularAction(){
        int valorInicial1 = 0;
        int valorInicial2 = 0;
        int ejemploSelccionado = cbEjemplos.getSelectedIndex() - 1;

        //Borra los valores anteriormente puestos en la tabla
        modelo.setRowCount(0);

        try {
            valorInicial1 = Integer.parseInt(txtValorInicial1.getText());
            valorInicial2 = Integer.parseInt(txtValorInicial2.getText());
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null,"Ingrese un numero valido.");
            txtValorInicial1.setText("");
            txtValorInicial2.setText("");
            return;
        }

        if(ejemploSelccionado < 0){
            JOptionPane.showMessageDialog(null,"Seleccione un ejemplo.");
            return;
        }

        if(valorInicial1 > valorInicial2){
            JOptionPane.showMessageDialog(null,"Ingrese numeros válidos");
            btnBorrarAction();
            return;
        }

        tablaFormat = formatoRetorno(secante.secante(ejemploSelccionado,valorInicial1,valorInicial2));


        for(int i = 0; i < tablaFormat.size();i++){
            modelo.addRow(new Object[]{i + 1,tablaFormat.get(i)[0],tablaFormat.get(i)[1]});
        }

        //Actualizamos panel con la solucion
        solucionStrFormat = String.format("%.4f",secante.getXn());
        txtSolucion.setText(solucionStrFormat);
    }
    //Getter
    public JButton getBtnSalir() {
        return btnSalir;
    }
    //Formato tabla
    public ArrayList<String[]> formatoRetorno(ArrayList<double[]> tablaRetorno){
        ArrayList<String[]> tablaConFormato = new ArrayList<>();

        for(int i = 0; i < tablaRetorno.size(); i++){
            double[]  filaAux = tablaRetorno.get(i);
            String[] filaStrAux = new String[filaAux.length];
            for(int j = 0; j < filaAux.length;j++){
                filaStrAux[j] = String.format("%.4f",filaAux[j]);
            }
            tablaConFormato.add(filaStrAux);
        }

        return tablaConFormato;
    }
}