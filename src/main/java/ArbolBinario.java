
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;



// Clase principal
public class ArbolBinario extends JFrame {

    JTextField txtNumero;
    JTextArea txtResultado;
    JButton btnAgregar, btnInOrden, btnPreOrden, btnPostOrden;

    Nodo raiz; // raíz del árbol

    PanelArbol panelArbol; // panel donde se dibuja el árbol

    // Constructor
    public ArbolBinario() {
        setTitle("Árbol Binario Visual");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔹 PANEL SUPERIOR
        JPanel panelTop = new JPanel(new GridLayout(2,1));

        // INPUT
        JPanel panelInput = new JPanel();
        txtNumero = new JTextField(10);
        btnAgregar = new JButton("Agregar");

        panelInput.add(new JLabel("Número:"));
        panelInput.add(txtNumero);
        panelInput.add(btnAgregar);

        // BOTONES
        JPanel panelBotones = new JPanel();
        btnInOrden = new JButton("InOrden");
        btnPreOrden = new JButton("PreOrden");
        btnPostOrden = new JButton("PostOrden");

        panelBotones.add(btnInOrden);
        panelBotones.add(btnPreOrden);
        panelBotones.add(btnPostOrden);

        panelTop.add(panelInput);
        panelTop.add(panelBotones);

        add(panelTop, BorderLayout.NORTH);

        // 🔹 PANEL DEL ÁRBOL (CENTRO)
        panelArbol = new PanelArbol();
        add(panelArbol, BorderLayout.CENTER);

        // 🔹 RESULTADO ABAJO
        txtResultado = new JTextArea(3,20);
        txtResultado.setFont(new Font("Arial", Font.BOLD, 16));
        add(new JScrollPane(txtResultado), BorderLayout.SOUTH);

        // 🔹 EVENTO AGREGAR
        btnAgregar.addActionListener(e -> {
            int valor = Integer.parseInt(txtNumero.getText());
            raiz = insertar(raiz, valor);
            txtNumero.setText("");
            panelArbol.repaint(); // redibuja el árbol
        });

        // 🔹 RECORRIDOS
        btnInOrden.addActionListener(e -> {
            txtResultado.setText("");
            inOrden(raiz);
        });

        btnPreOrden.addActionListener(e -> {
            txtResultado.setText("");
            preOrden(raiz);
        });

        btnPostOrden.addActionListener(e -> {
            txtResultado.setText("");
            postOrden(raiz);
        });
    }

    // 🔹 CLASE NODO
    class Nodo {
        int valor;
        Nodo izq, der;

        Nodo(int v) {
            valor = v;
        }
    }

    // 🔹 INSERTAR EN ÁRBOL BINARIO
    Nodo insertar(Nodo nodo, int valor) {
        if (nodo == null) return new Nodo(valor);

        if (valor < nodo.valor)
            nodo.izq = insertar(nodo.izq, valor);
        else
            nodo.der = insertar(nodo.der, valor);

        return nodo;
    }

    // 🔹 RECORRIDOS
    void inOrden(Nodo n) {
        if (n != null) {
            inOrden(n.izq);
            txtResultado.append(n.valor + " ");
            inOrden(n.der);
        }
    }

    void preOrden(Nodo n) {
        if (n != null) {
            txtResultado.append(n.valor + " ");
            preOrden(n.izq);
            preOrden(n.der);
        }
    }

    void postOrden(Nodo n) {
        if (n != null) {
            postOrden(n.izq);
            postOrden(n.der);
            txtResultado.append(n.valor + " ");
        }
    }

    // 🔹 PANEL PARA DIBUJAR EL ÁRBOL
    class PanelArbol extends JPanel {

        @Override
        public void paint(Graphics g) {
            super.paint(g);
            dibujarArbol(g, raiz, getWidth()/2, 40, getWidth()/4);
        }

        // Método recursivo para dibujar
        void dibujarArbol(Graphics g, Nodo n, int x, int y, int espacio) {
            if (n == null) return;

            // dibuja nodo
            g.setColor(Color.CYAN);
            g.fillOval(x-15, y-15, 30, 30);

            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(n.valor), x-6, y+5);

            // línea izquierda
            if (n.izq != null) {
                g.drawLine(x, y, x-espacio, y+60);
                dibujarArbol(g, n.izq, x-espacio, y+60, espacio/2);
            }

            // línea derecha
            if (n.der != null) {
                g.drawLine(x, y, x+espacio, y+60);
                dibujarArbol(g, n.der, x+espacio, y+60, espacio/2);
            }
        }
    }

    // 🔹 MAIN
    public static void main(String[] args) {
        new ArbolBinario().setVisible(true);
    }
}