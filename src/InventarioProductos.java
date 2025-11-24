import java.util.ArrayList;

public class InventarioProductos {
    private ArrayList<Producto>  productos;

    public InventarioProductos() {
        this.productos = new ArrayList<>();

        agregarProducto(1, "Teclado", 25.50);
        agregarProducto(2, "Mouse", 15.00);
        agregarProducto(3, "Monitor", 150.00);
        agregarProducto(4, "Laptop", 800.00);
        agregarProducto(5, "Auriculares", 40.00);
    }

    public boolean agregarProducto(int id, String nombre, double precio) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return false;
            }
        }
        productos.add(new Producto(id, nombre, precio));
        return true;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void ordenarPorPrecio(){
        int n = productos.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (productos.get(j).getPrecio() < productos.get(j + 1).getPrecio()) {
                    Producto temp = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, temp);
                }
            }
        }
    }

    public void ordenarPorId() {
        int n = productos.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (productos.get(j).getId() > productos.get(j + 1).getId()) {
                    Producto temp = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, temp);
                }
            }
        }
    }

    public Producto busquedaBinariaId(int idBuscado) {
        ordenarPorId();
        int inicio = 0;
        int fin = productos.size() - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            Producto pMedio = productos.get(medio);

            if (pMedio.getId() == idBuscado) {
                return pMedio;
            }
            if (pMedio.getId() < idBuscado) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return null;
    }

    public Producto busquedaNombre(String nombreBuscado) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombreBuscado)) {
                return p;
            }
        }
        return null;
    }

}
