import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class HistorialAcciones {

    private static class NodoHistorial {
        String accion;
        NodoHistorial siguiente;

        NodoHistorial(String accion) {
            this.accion = accion;
        }
    }

    private NodoHistorial cabeza;
    private NodoHistorial cola;
    private int total;

    public HistorialAcciones() {
        cabeza = null;
        cola = null;
        total = 0;
    }

    public void agregar(String accion) {
        NodoHistorial nuevo = new NodoHistorial(accion);
        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        total++;
    }

    public boolean estaVacio() {
        return cabeza == null;
    }

    public void mostrarHistorial() {
        if (estaVacio()) {
            System.out.println("Aun no se ha registrado ninguna accion.");
            return;
        }
        System.out.println("----- Historial de acciones (" + total + ") -----");
        mostrarRecursivo(cabeza, 1);
    }

    private void mostrarRecursivo(NodoHistorial nodo, int numero) {
        if (nodo == null) {
            return;
        }
        System.out.println(numero + ". " + nodo.accion);
        mostrarRecursivo(nodo.siguiente, numero + 1);
    }

    public void guardarEnArchivo(String rutaArchivo) {
        try (PrintWriter escritor = new PrintWriter(new FileWriter(rutaArchivo))) {
            NodoHistorial actual = cabeza;
            int numero = 1;
            while (actual != null) {
                escritor.println(numero + ". " + actual.accion);
                actual = actual.siguiente;
                numero++;
            }
            System.out.println("Historial guardado correctamente en: " + rutaArchivo);
        } catch (IOException e) {
            System.out.println("No se pudo guardar el historial: " + e.getMessage());
        }
    }
}
