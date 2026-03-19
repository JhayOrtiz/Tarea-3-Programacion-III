import javax.swing.*; 
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

// Clase Nodo que representa cada elemento del árbol
class Nodo {
    int valor; 
    Nodo izquierdo, derecho; 

    public Nodo(int valor) { 
        this.valor = valor; 
    }
}


public class ArbolBinario extends JFrame {

    Nodo raiz; 
    JTextArea area; 
    JPanel panel; 

    // Constructor
    public ArbolBinario() {

        setTitle("Árbol Binario"); 
        setSize(800, 600); 
        setDefaultCloseOperation(EXIT_ON_CLOSE); 
        setLayout(new BorderLayout()); 

        JPanel botones = new JPanel(); 

        JButton in = new JButton("InOrden"); 
        JButton pre = new JButton("PreOrden"); 
        JButton post = new JButton("PostOrden"); 

        botones.add(in); 
        botones.add(pre); 
        botones.add(post); 

        add(botones, BorderLayout.NORTH); // Botones arriba

        area = new JTextArea(3, 20);
        area.setFont(new Font("Arial", Font.BOLD, 16)); 
        area.setEditable(false); 

        add(area, BorderLayout.SOUTH);

        // Panel del árbol
        panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g); // Limpia el panel
                dibujar(g, raiz, getWidth() / 2, 40, getWidth() / 4);
            }
        };

        add(panel, BorderLayout.CENTER); 

        // Evento botón InOrden
        in.addActionListener(e -> {
            List<Integer> lista = new ArrayList<>(); 
            inOrden(raiz, lista); 
            area.setText("InOrden: " + lista);
        });

        // Evento botón PreOrden
        pre.addActionListener(e -> {
            List<Integer> lista = new ArrayList<>();
            preOrden(raiz, lista);
            area.setText("PreOrden: " + lista);
        });

        // Evento botón PostOrden
        post.addActionListener(e -> {
            List<Integer> lista = new ArrayList<>();
            postOrden(raiz, lista);
            area.setText("PostOrden: " + lista);
        });
    }

    // INsertar
    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor); 
    }

    // Inserción recursiva tipo BST
    private Nodo insertarRec(Nodo r, int v) {
        if (r == null) return new Nodo(v);

        if (v < r.valor) // Si es menor
            r.izquierdo = insertarRec(r.izquierdo, v); 
        else
            r.derecho = insertarRec(r.derecho, v);

        return r;
    }

    // Recorrido InOrden
    private void inOrden(Nodo n, List<Integer> l) {
        if (n != null) {
            inOrden(n.izquierdo, l);
            l.add(n.valor); 
            inOrden(n.derecho, l);
        }
    }

    // Recorrido PreOrden
    private void preOrden(Nodo n, List<Integer> l) {
        if (n != null) {
            l.add(n.valor); 
            preOrden(n.izquierdo, l); 
            preOrden(n.derecho, l);
        }
    }

    // Recorrido PostOrden
    private void postOrden(Nodo n, List<Integer> l) {
        if (n != null) {
            postOrden(n.izquierdo, l); 
            postOrden(n.derecho, l);
            l.add(n.valor); 
        }
    }

    // Método para dibujar el árbol bien distribuido
    private void dibujar(Graphics g, Nodo n, int x, int y, int espacio) {
        if (n == null) return; 

        g.drawOval(x - 15, y - 15, 30, 30); // círculo
        g.drawString(String.valueOf(n.valor), x - 7, y + 5); // valor

        if (n.izquierdo != null) {
            g.drawLine(x, y, x - espacio, y + 70);
            dibujar(g, n.izquierdo, x - espacio, y + 70, espacio / 2); 
        }

        if (n.derecho != null) {
            g.drawLine(x, y, x + espacio, y + 70); 
            dibujar(g, n.derecho, x + espacio, y + 70, espacio / 2); 
        }
    }


    public static void main(String[] args) {

        ArbolBinario app = new ArbolBinario(); 

        String input = JOptionPane.showInputDialog("Ingresa números separados por coma:");
        String[] valores = input.split(",");

        for (String v : valores) {
            app.insertar(Integer.parseInt(v.trim()));
        }

        app.setVisible(true); 
    }
}