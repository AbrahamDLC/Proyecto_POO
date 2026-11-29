package frontend.MenuInicial;

import org.apache.commons.math3.analysis.function.Constant;

import java.awt.*;
import java.lang.constant.Constable;
import javax.swing.*;
import javax.swing.text.*;

public class PanelMenuInicial extends JPanel {
    //Panel titulo
    JPanel panelTitulo;
    private JLabel lbTitulo;

    //Panel descripcion
    JPanel panelDescripcion;

    //Panel botones
    JPanel panelBoton;
    private JButton btnExplicacionMetodos;
    private JButton btnUnidad2;
    private JButton btnUnidad3;
    private JButton btnUnidad4;
    private JButton btnUnidad5;
    private JButton btnSalir;

    public PanelMenuInicial(){
        setLayout(new BorderLayout());

        Font fuenteTitulo = new Font("Segoe UI", Font.BOLD, 50);
        Font fuenteSubtitulo = new Font("Segoe UI", Font.BOLD, 18);

        panelTitulo = new JPanel();
        panelDescripcion = new JPanel();
        panelBoton = new JPanel();

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

        panelPrincipal.add(panelTitulo);
        panelPrincipal.add(panelDescripcion);
        panelPrincipal.add(panelBoton);

        //Misma alineacion horizontal para los 4 paneles; si no, BoxLayout desplaza alguno
        for (JPanel p : new JPanel[]{panelTitulo, panelDescripcion,panelBoton}) {
            p.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        add(panelPrincipal);

        //*PANEL TITULO*//
        lbTitulo = new JLabel("ITERATIO");
        lbTitulo.setFont(fuenteTitulo);
        lbTitulo.setForeground(Color.WHITE);
        lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lbTitulo.setVerticalAlignment(SwingConstants.CENTER);
        panelTitulo.setBackground(new Color(29, 70, 115));
        panelTitulo.setLayout(new BorderLayout());
        panelTitulo.add(lbTitulo, BorderLayout.CENTER);


        /*PANEL DESCRIPCION*/
        panelDescripcion.setLayout(new BorderLayout());
        panelDescripcion.setBackground(new Color(120, 167, 218));
        panelDescripcion.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));

        JLabel lbSubtitulo = new JLabel("Calculadora de metodos numericos");
        lbSubtitulo.setForeground(Color.WHITE);
        lbSubtitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        lbSubtitulo.setFont(fuenteSubtitulo);
        lbSubtitulo.setVerticalAlignment(SwingConstants.CENTER);
        lbSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);

        panelDescripcion.add(lbSubtitulo, BorderLayout.CENTER);

        /*PANEL BOTON*/
        btnExplicacionMetodos = new JButton("¿Que son los metodos numericos?");
        btnUnidad2 = new JButton("Solucion numerica de ecuaciones de una variable");
        btnUnidad3 = new JButton("Sistemas de ecuaciones lineales");
        btnUnidad4 = new JButton("Factorizacion LU");
        btnUnidad5 = new JButton("Valores y vectores propios");
        btnSalir = new JButton("SALIR");

        JPanel panelContenedor = new JPanel();
        JPanel fila;
        JButton[] botones = {btnUnidad2,btnUnidad3,btnUnidad4,btnUnidad5,btnExplicacionMetodos,btnSalir};
        panelContenedor.setLayout(new GridLayout(6,1,10,0));

        for(int i = 0; i < 6; i++){
            fila = new JPanel();
            fila.setLayout(new FlowLayout(FlowLayout.CENTER,10,0));
            fila.setBackground(new Color(233, 235, 240));

            botones[i].setPreferredSize(new Dimension(500,50));
            botones[i].setFont(new Font("Segoe UI",Font.PLAIN,15));

            fila.add(botones[i]);
            panelContenedor.add(fila);
        }
        btnSalir.setPreferredSize(new Dimension(250,50));
        btnSalir.setBackground(Color.RED);
        btnSalir.setForeground(Color.RED);


        panelContenedor.setLayout(new GridLayout(6,1,10,0));

        panelBoton.setBackground(new Color(233, 235, 240));
        panelBoton.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panelBoton.setLayout(new BorderLayout());

        panelBoton.add(panelContenedor,BorderLayout.CENTER);

        //Definir tamaño de los paneles
        panelTitulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));
        panelDescripcion.setMaximumSize(new Dimension(Integer.MAX_VALUE,50));
        panelBoton.setMaximumSize(new Dimension(Integer.MAX_VALUE,519));

        panelContenedor.setMaximumSize(new Dimension(450,519));
    }

    public JButton getBtnSalir(){return btnSalir;}
    public JButton getBtnUnidad2(){return btnUnidad2;}
    public JButton getBtnUnidad3(){return btnUnidad3;}
    public JButton getBtnUnidad4(){return btnUnidad4;}
    public JButton getBtnUnidad5(){return btnUnidad5;}
    public JButton getBtnExplicacionMetodos(){return btnExplicacionMetodos;}

}