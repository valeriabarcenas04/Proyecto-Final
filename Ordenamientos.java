import java.util.List;

public class Ordenamientos {
    
    public static int comparar(Curso a, Curso b, String criterio) {
        switch (criterio.toLowerCase()) {
            case "id":
                return Integer.compare(a.getIdCurso(), b.getIdCurso());
            case "clave":
                return a.getClave().compareToIgnoreCase(b.getClave());
            case "nombre":
                return a.getNombre().compareToIgnoreCase(b.getNombre());
            case "cupo":
                return Integer.compare(a.getCupoMaximo(), b.getCupoMaximo());
            case "inscritos":
                return Integer.compare(a.getNumeroInscritos(), b.getNumeroInscritos());
            default:
                return Integer.compare(a.getIdCurso(), b.getIdCurso());
        }
    }

    private static void intercambiar(List<Curso> cursos, int i, int j) {
        Curso temp = cursos.get(i);
        cursos.set(i, cursos.get(j));
        cursos.set(j, temp);
    }

    public static void bubbleSortDirecto(List<Curso> cursos, String criterio) {
        int n = cursos.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (comparar(cursos.get(j), cursos.get(j + 1), criterio) > 0) {
                    intercambiar(cursos, j, j + 1);
                }
            }
        }
    }

    public static void bubbleSortInverso(List<Curso> cursos, String criterio) {
        int n = cursos.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (comparar(cursos.get(j), cursos.get(j + 1), criterio) < 0) {
                    intercambiar(cursos, j, j + 1);
                }
            }
        }
    }

    public static void insercionDirecta(List<Curso> cursos, String criterio) {
        int n = cursos.size();
        for (int i = 1; i < n; i++) {
            Curso actual = cursos.get(i);
            int j = i - 1;
            while (j >= 0 && comparar(cursos.get(j), actual, criterio) > 0) {
                cursos.set(j + 1, cursos.get(j));
                j--;
            }
            cursos.set(j + 1, actual);
        }
    }

    public static void seleccionDirecta(List<Curso> cursos, String criterio) {
        int n = cursos.size();
        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < n; j++) {
                if (comparar(cursos.get(j), cursos.get(indiceMenor), criterio) < 0) {
                    indiceMenor = j;
                }
            }
            if (indiceMenor != i) {
                intercambiar(cursos, i, indiceMenor);
            }
        }
    }
}
