package frontend.MenuInicial;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.BorderFactory;

public class PanelDescripciones extends JPanel{
    //Panel Titulo
    private JLabel lbTitulo;
    //Panel Subtitulo
    private JTextArea txtDescripcionMetodo;
    //Panel boton
    JPanel panelBoton;
    private JButton btnSeleccion;
    private JButton btnRegresar;
    private JButton btnSiguiente;
    private JButton btnAnterior;

    //DESCRIPCIONES Y TITULOS
    private Descripciones desc = new Descripciones();
    private int minNumMetodo = 0;
    private int maxNumMetodo = 0;
    private int numMetodo = 0;
    private String[] descripciones = desc.getDescripcionesMetodos();
    private String[] titulos = desc.getTitulosMetodos();

    public PanelDescripciones(){
        setLayout(new BorderLayout());

        JPanel panelPrincipal =  new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal,BoxLayout.Y_AXIS));

        JPanel panelTitulo = new JPanel();
        JPanel panelDescripcion = new JPanel();
        panelBoton = new JPanel();

        panelPrincipal.add(panelTitulo);
        panelPrincipal.add(panelDescripcion);
        panelPrincipal.add(panelBoton);
        add(panelPrincipal);

        //Misma alineacion horizontal para los 4 paneles; si no, BoxLayout desplaza alguno
        for (JPanel p : new JPanel[]{panelTitulo,panelDescripcion,panelBoton}) {
            p.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        //*PANEL TITULO*//
        lbTitulo = new JLabel("");
        lbTitulo.setFont(new Font("Arial",Font.BOLD,40));//Tipo de letra
        lbTitulo.setForeground(Color.WHITE);//Color de la letra
        //Personalizacion del panel
        panelTitulo.setBackground(new Color(29, 70, 115));
        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.add(lbTitulo,BorderLayout.CENTER);
        lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lbTitulo.setVerticalAlignment(SwingConstants.CENTER);

        //*PANEL DESCRIPCION*//
        panelDescripcion.setLayout(new BorderLayout());
        panelDescripcion.setBackground(new Color(233, 235, 240));
        panelDescripcion.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));

        txtDescripcionMetodo = new JTextArea(descripciones[numMetodo]);
        txtDescripcionMetodo.setFocusable(false); // quita el cursor parpadeante
        txtDescripcionMetodo.setLineWrap(true);//Ajusta automaticamente el texto al ancho disponible
        txtDescripcionMetodo.setWrapStyleWord(true);//Evita cortar palabras a la mitad
        txtDescripcionMetodo.setEditable(false);
        txtDescripcionMetodo.setOpaque(false);//Hace transparente el fondo
        txtDescripcionMetodo.setFont(new Font("ARIAL",Font.PLAIN,14));

        panelDescripcion.add(txtDescripcionMetodo, BorderLayout.CENTER);

        //*PANEL BOTON*//
        btnSiguiente = new JButton(">");
        btnAnterior = new JButton("<");
        btnSeleccion = new JButton("SELECCIONAR");
        btnRegresar = new JButton("REGRESAR");
        btnRegresar.setForeground(Color.RED);
        btnSeleccion.setForeground(new Color(16, 96, 6));

        panelBoton.setLayout(new FlowLayout(FlowLayout.CENTER,10,0));
        panelBoton.add(btnAnterior);
        panelBoton.add(btnRegresar);
        panelBoton.add(btnSeleccion);
        panelBoton.add(btnSiguiente);
        panelBoton.setBackground(new Color(233, 235, 240));

        //Definir el tamanio de todos los paneles
        panelTitulo.setPreferredSize(new Dimension(800, 90));
        panelTitulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        // La descripcion absorbe el espacio sobrante de la ventana
        panelDescripcion.setPreferredSize(new Dimension(800, 450));
        panelDescripcion.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        panelBoton.setPreferredSize(new Dimension(800, 50));
        panelBoton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        //Aciones de los botones
        btnSiguiente.addActionListener(e -> btnSiguienteAction());
        btnAnterior.addActionListener(e -> btnAnteriorAction());
    }

    public void actualizarTexto(){
        lbTitulo.setText(titulos[numMetodo]);
        txtDescripcionMetodo.setText(descripciones[numMetodo]);
        actualizarBotonesNavegacion();
    }
    public void setRango(int min, int max) {
        this.minNumMetodo = min;
        this.maxNumMetodo = max;
        this.numMetodo = min;
        actualizarTexto();
    }
    public void btnSiguienteAction() {
        if (numMetodo < maxNumMetodo) {
            numMetodo++;
        }
        actualizarTexto();
    }

    public void btnAnteriorAction() {
        if (numMetodo > minNumMetodo) {
            numMetodo--;
        }
        actualizarTexto();
    }
    private void actualizarBotonesNavegacion() {
        btnAnterior.setEnabled(numMetodo > minNumMetodo);
        btnSiguiente.setEnabled(numMetodo < maxNumMetodo);
    }

    //Getters
    public JButton getBtnSeleccion() {
        return btnSeleccion;
    }
    public JButton getBtnRegresar(){return btnRegresar;}
    public int getNumMetodo() {
        return numMetodo;
    }
}