import java.util.List;

public class Busquedas {

    public static class ResultadoBusqueda {
        public Curso curso;
        public int pasos;

        public ResultadoBusqueda(Curso curso, int pasos) {
            this.curso = curso;
            this.pasos = pasos;
        }
    }

    public static ResultadoBusqueda busquedaSecuencial(List<Curso> cursos, int idBuscado) {
        int pasos = 0;
        for (Curso c : cursos) {
            pasos++;
            if (c.getIdCurso() == idBuscado) {
                return new ResultadoBusqueda(c, pasos);
            }
        }
        return new ResultadoBusqueda(null, pasos);
    }

    public static ResultadoBusqueda busquedaBinaria(List<Curso> cursosOrdenados, int idBuscado) {
        int pasos = 0;
        int inicio = 0;
        int fin = cursosOrdenados.size() - 1;

        while (inicio <= fin) {
            pasos++;
            int medio = (inicio + fin) / 2;
            Curso actual = cursosOrdenados.get(medio);

            if (actual.getIdCurso() == idBuscado) {
                return new ResultadoBusqueda(actual, pasos);
            } else if (actual.getIdCurso() < idBuscado) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return new ResultadoBusqueda(null, pasos);
    }
}
