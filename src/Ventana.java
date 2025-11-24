import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JSpinner spnID;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JButton AGREGARButton;
    private JList lstLista1;
    private JList lstLista2;
    private JButton btnOrdenarID;
    private JButton btnOrdenarPrecio;
    private JTextField textField1;
    private JTextField textField2;
    private JButton btnBuscarnombre;
    private JButton btnBuscarID;

    private InventarioProductos inventario;
    private DefaultListModel<String> listModel;
    private JList<String> jListProductos;

    public void llenarJList(){
        DefaultListModel dlm = new DefaultListModel<>();
        for (Producto producto: inventario.getProductos()){
            dlm.addElement(producto);
        }
        lstLista1.setModel(dlm);
    }
    public void llenarJList2(){
        DefaultListModel dlm = new DefaultListModel<>();
        for (Producto producto: inventario.getProductos()){
            dlm.addElement(producto);
        }
        lstLista2.setModel(dlm);
    }

    public Ventana() {
        inventario = new InventarioProductos();
        AGREGARButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarProductos();
                llenarJList();

            }
        });
        btnBuscarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPorId();
            }
        });


        btnBuscarnombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPorNombre();
            }
        });

        btnOrdenarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarPorId();
                llenarJList2();

            }
        });
        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarPorPrecio();
                llenarJList2();
            }
        });
    }

    private void buscarPorNombre() {
        String nombre = textField1.getText();
        if (nombre != null) {
            Producto p = inventario.busquedaNombre(nombre);
            if (p != null) {
                JOptionPane.showMessageDialog(null, "ENCONTRADO:\n" + p);
            } else {
                JOptionPane.showMessageDialog(null, "Producto no encontrado.");
            }
        }
    }

    private void agregarProductos() {
        try {
            int id = (int) spnID.getValue();
            String nombre = txtNombre.getText();
            double precio = Double.parseDouble(txtPrecio.getText());

            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.");
                return;
            }

            boolean agregado = inventario.agregarProducto(id, nombre, precio);
            if (agregado) {
                JOptionPane.showMessageDialog(null, "Producto agregado correctamente.");
                //actualizarLista();
                txtNombre.setText("");
                txtPrecio.setText("");
            } else {
                JOptionPane.showMessageDialog(null, "Error: El ID ya existe.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Por favor ingrese un precio válido.");
        }
    }



    private void buscarPorId() {

            try {
                int id = Integer.parseInt(textField2.getText());
                Producto p = inventario.busquedaBinariaId(id);
                if (p != null) {
                    JOptionPane.showMessageDialog(null, "ENCONTRADO:\n" + p);
                } else {
                    JOptionPane.showMessageDialog(null, "Producto no encontrado.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "ID inválido.");
            }

    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
