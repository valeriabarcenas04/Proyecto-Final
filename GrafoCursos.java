import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GrafoCursos {

    public static class Arista {
        int idDestino;
        int peso;

        public Arista(int idDestino, int peso) {
            this.idDestino = idDestino;
            this.peso = peso;
        }
    }

    private Map<Integer, List<Arista>> listaAdyacencia;

    public GrafoCursos() {
        listaAdyacencia = new LinkedHashMap<>();
    }

    public void agregarVertice(int idCurso) {
        listaAdyacencia.putIfAbsent(idCurso, new ArrayList<>());
    }

    public boolean agregarRelacion(int idOrigen, int idDestino, int peso) {
        if (!listaAdyacencia.containsKey(idOrigen) || !listaAdyacencia.containsKey(idDestino)) {
            return false; // alguno de los cursos no existe como vertice
        }
        listaAdyacencia.get(idOrigen).add(new Arista(idDestino, peso));
        return true;
    }

    public boolean existeVertice(int idCurso) {
        return listaAdyacencia.containsKey(idCurso);
    }

    public Map<Integer, List<Arista>> getListaAdyacencia() {
        return listaAdyacencia;
    }

    public void mostrarListaAdyacencia(List<Curso> cursos) {
        if (listaAdyacencia.isEmpty()) {
            System.out.println("El grafo aun no tiene cursos (vertices) registrados.");
            return;
        }
        System.out.println("----- Lista de adyacencia (relaciones entre cursos) -----");
        for (Map.Entry<Integer, List<Arista>> entrada : listaAdyacencia.entrySet()) {
            int idOrigen = entrada.getKey();
            StringBuilder sb = new StringBuilder();
            sb.append("Curso ").append(idOrigen).append(" (").append(nombreDe(cursos, idOrigen)).append(") -> ");
            if (entrada.getValue().isEmpty()) {
                sb.append("sin relaciones salientes");
            } else {
                for (Arista a : entrada.getValue()) {
                    sb.append("[").append(a.idDestino).append(" '").append(nombreDe(cursos, a.idDestino))
                      .append("' peso=").append(a.peso).append("] ");
                }
            }
            System.out.println(sb.toString());
        }
    }

    public void mostrarMatrizAdyacencia(List<Curso> cursos) {
        if (listaAdyacencia.isEmpty()) {
            System.out.println("El grafo aun no tiene cursos (vertices) registrados.");
            return;
        }
        List<Integer> ids = new ArrayList<>(listaAdyacencia.keySet());

        System.out.print("Matriz de adyacencia (peso, 0 = sin relacion):\n\n      ");
        for (int id : ids) {
            System.out.printf("%6d", id);
        }
        System.out.println();

        for (int origen : ids) {
            System.out.printf("%6d", origen);
            for (int destino : ids) {
                int peso = 0;
                for (Arista a : listaAdyacencia.get(origen)) {
                    if (a.idDestino == destino) {
                        peso = a.peso;
                        break;
                    }
                }
                System.out.printf("%6d", peso);
            }
            System.out.println();
        }
    }

    private String nombreDe(List<Curso> cursos, int idCurso) {
        for (Curso c : cursos) {
            if (c.getIdCurso() == idCurso) {
                return c.getNombre();
            }
        }
        return "?";
    }
}
