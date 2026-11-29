package frontend.MenuInicial;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.BorderFactory;

public class PanelExplicacion extends JPanel{
    //Panel Titulo
    private JLabel lbTitulo;
    //Panel Subtitulo
    private JLabel lbSubtitulo;
    //Panel Descripcion
    private JTextArea txtDescripcion;
    //Panel Boton
    private JButton btnRegresar;

    String textoCuerpo = "Los métodos numéricos son técnicas matemáticas que permiten encontrar " +
            "soluciones aproximadas a problemas que, por su complejidad, no pueden resolverse fácilmente " +
            "mediante métodos algebraicos tradicionales. Se utilizan para realizar cálculos, " +
            "analizar fenómenos y resolver problemas matemáticos mediante procedimientos " +
            "numéricos y algoritmos computacionales. Su aplicación consiste en " +
            "introducir los datos de un problema en un algoritmo que realiza " +
            "una serie de operaciones hasta obtener una solución aproximada con " +
            "un margen de error determinado. Son ampliamente utilizados en áreas como la " +
            "ingeniería, física, economía, informática y matemáticas para resolver problemas " +
            "como sistemas de ecuaciones, cálculo de raíces, integración, derivación y análisis de funciones.\n\n" +
            "En este programa se proporciona  una calculadora para los siguientes métodos: \n" +
            "1.Bisección.\n2.Newton.\n3.Secante.\n4.Gauss.\n5.Gauss-Seidel.\n6.Jacobi.\n7.Doolitle.\n8.Crout.\n9.Potencia." +
            "\n10.Potencia inversa.";;

    public PanelExplicacion(){
        setLayout(new BorderLayout());

        JPanel panelPrincipal =  new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal,BoxLayout.Y_AXIS));

        JPanel panelTitulo = new JPanel();
        JPanel panelDescripcion = new JPanel();
        JPanel panelBoton = new JPanel();

        panelPrincipal.add(panelTitulo);
        panelPrincipal.add(panelDescripcion);
        panelPrincipal.add(panelBoton);
        add(panelPrincipal);

        //Misma alineacion horizontal para los 4 paneles; si no, BoxLayout desplaza alguno
        for (JPanel p : new JPanel[]{panelTitulo,panelDescripcion,panelBoton}) {
            p.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        //*PANEL TITULO*//
        lbTitulo = new JLabel("¿QUÉ SON LOS MÉTODOS NUMÉRICOS?");
        lbTitulo.setFont(new Font("Arial",Font.BOLD,35));//Tipo de letra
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

        txtDescripcion = new JTextArea(textoCuerpo);
        txtDescripcion.setFocusable(false); // quita el cursor parpadeante
        txtDescripcion.setLineWrap(true);//Ajusta automaticamente el texto al ancho disponible
        txtDescripcion.setWrapStyleWord(true);//Evita cortar palabras a la mitad
        txtDescripcion.setEditable(false);
        txtDescripcion.setOpaque(false);//Hace transparente el fondo
        txtDescripcion.setFont(new Font("ARIAL",Font.PLAIN,14));

        panelDescripcion.add(txtDescripcion, BorderLayout.CENTER);

        //PANEL BOTON//
        panelBoton.setBackground(new Color(233, 235, 240));
        panelBoton.setLayout(new FlowLayout(FlowLayout.CENTER));
        btnRegresar = new JButton("REGRESAR");
        btnRegresar.setForeground(Color.RED);
        btnRegresar.setPreferredSize(new Dimension(100,50));
        panelBoton.add(btnRegresar);

        //Definir el tamanio de todos los paneles
        panelTitulo.setPreferredSize(new Dimension(800, 90));
        panelTitulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        // La descripcion absorbe el espacio sobrante de la ventana
        panelTitulo.setPreferredSize(new Dimension(800, 90));
        panelTitulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        panelDescripcion.setPreferredSize(new Dimension(800, 450));
        panelDescripcion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 520));

        panelBoton.setPreferredSize(new Dimension(800, 50));
        panelBoton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
    }

    public JButton getBtnRegresar() {
        return btnRegresar;
    }
}
