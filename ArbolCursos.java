import java.util.ArrayList;
import java.util.List;

public class ArbolCursos {

    private NodoArbolCurso raiz;

    public ArbolCursos() {
        this.raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public void insertar(Curso curso) {
        raiz = insertarRecursivo(raiz, curso);
    }

    private NodoArbolCurso insertarRecursivo(NodoArbolCurso nodo, Curso curso) {
        if (nodo == null) {
            return new NodoArbolCurso(curso);
        }
        if (curso.getIdCurso() < nodo.curso.getIdCurso()) {
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, curso);
        } else if (curso.getIdCurso() > nodo.curso.getIdCurso()) {
            nodo.derecho = insertarRecursivo(nodo.derecho, curso);
        } else {
            System.out.println("El curso con id " + curso.getIdCurso() + " ya existe en el arbol, no se inserta de nuevo.");
        }
        return nodo;
    }

    public Curso buscar(int idCurso) {
        return buscarRecursivo(raiz, idCurso);
    }

    private Curso buscarRecursivo(NodoArbolCurso nodo, int idCurso) {
        if (nodo == null) {
            return null;
        }
        if (idCurso == nodo.curso.getIdCurso()) {
            return nodo.curso;
        } else if (idCurso < nodo.curso.getIdCurso()) {
            return buscarRecursivo(nodo.izquierdo, idCurso);
        } else {
            return buscarRecursivo(nodo.derecho, idCurso);
        }
    }

    public List<Curso> recorridoInorden() {
        List<Curso> resultado = new ArrayList<>();
        inordenRecursivo(raiz, resultado);
        return resultado;
    }

    private void inordenRecursivo(NodoArbolCurso nodo, List<Curso> resultado) {
        if (nodo != null) {
            inordenRecursivo(nodo.izquierdo, resultado);
            resultado.add(nodo.curso);
            inordenRecursivo(nodo.derecho, resultado);
        }
    }
}
