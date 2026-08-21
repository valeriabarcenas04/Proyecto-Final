import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Curso> cursos = new ArrayList<>();
    private static ArbolCursos arbol = new ArbolCursos();
    private static GrafoCursos grafo = new GrafoCursos();
    private static HistorialAcciones historial = new HistorialAcciones();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1: agregarCurso(); break;
                case 2: mostrarCursos(); break;
                case 3: eliminarCurso(); break;
                case 4: inscribirEstudiante(); break;
                case 5: darDeBajaEstudiante(); break;
                case 6: insertarEnArbol(); break;
                case 7: buscarEnArbol(); break;
                case 8: mostrarInorden(); break;
                case 9: crearRelacionGrafo(); break;
                case 10: mostrarGrafo(); break;
                case 11: ordenar("bubbleDirecto"); break;
                case 12: ordenar("bubbleInverso"); break;
                case 13: ordenar("insercion"); break;
                case 14: ordenar("seleccion"); break;
                case 15: busquedaSecuencialMenu(); break;
                case 16: busquedaBinariaMenu(); break;
                case 17: historial.mostrarHistorial(); break;
                case 18: compararBusquedas(); break;
                case 19: funcionalidadesExtra(); break;
                case 20: guardarHistorialEnArchivo(); break;
                case 21:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion invalida, intente de nuevo.");
            }
        } while (opcion != 21);
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== SISTEMA DE GESTION DE CURSOS UTC 3.0 =====");
        System.out.println("1.  Agregar curso");
        System.out.println("2.  Mostrar cursos");
        System.out.println("3.  Eliminar curso");
        System.out.println("4.  Inscribir estudiante");
        System.out.println("5.  Dar de baja estudiante");
        System.out.println("6.  Insertar cursos en arbol binario");
        System.out.println("7.  Buscar curso en arbol binario");
        System.out.println("8.  Mostrar recorrido inorden del arbol");
        System.out.println("9.  Crear relacion entre cursos (grafo)");
        System.out.println("10. Mostrar grafo o matriz de adyacencia");
        System.out.println("11. Ordenar cursos con Bubble Sort directo");
        System.out.println("12. Ordenar cursos con Bubble Sort inverso");
        System.out.println("13. Ordenar cursos con insercion directa");
        System.out.println("14. Ordenar cursos con seleccion directa");
        System.out.println("15. Busqueda secuencial");
        System.out.println("16. Busqueda binaria");
        System.out.println("17. Mostrar historial de acciones");
        System.out.println("18. Comparar pasos: busqueda secuencial vs binaria (extra)");
        System.out.println("19. Otras funcionalidades extra");
        System.out.println("20. Guardar historial en archivo de texto (extra)");
        System.out.println("21. Salir");
    }

    // ================= MODULO 1: GESTION BASICA DE CURSOS =================

    private static void agregarCurso() {
        System.out.println("--- Agregar curso ---");
        int id = leerEntero("ID del curso: ");
        if (existeId(id)) {
            System.out.println("Error: ya existe un curso con ese ID.");
            return;
        }
        String clave = leerTexto("Clave del curso: ");
        if (existeClave(clave)) {
            System.out.println("Error: ya existe un curso con esa clave.");
            return;
        }
        String nombre = leerTexto("Nombre del curso: ");
        String docente = leerTexto("Docente: ");
        int cupo = leerEntero("Cupo maximo: ");

        Curso nuevo = new Curso(id, clave, nombre, docente, cupo);
        cursos.add(nuevo);
        historial.agregar("Se agrego el curso '" + nombre + "' (ID " + id + ").");
        System.out.println("Curso agregado correctamente.");
    }

    private static void mostrarCursos() {
        System.out.println("--- Lista de cursos ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        for (Curso c : cursos) {
            System.out.println(c);
        }
    }

    private static void eliminarCurso() {
        System.out.println("--- Eliminar curso ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        int id = leerEntero("ID del curso a eliminar: ");
        Curso encontrado = obtenerPorId(id);
        if (encontrado == null) {
            System.out.println("No se encontro un curso con ese ID.");
            return;
        }
        cursos.remove(encontrado);
        historial.agregar("Se elimino el curso '" + encontrado.getNombre() + "' (ID " + id + ").");
        System.out.println("Curso eliminado correctamente.");
    }

    private static void inscribirEstudiante() {
        System.out.println("--- Inscribir estudiante ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        int id = leerEntero("ID del curso: ");
        Curso curso = obtenerPorId(id);
        if (curso == null) {
            System.out.println("No se encontro un curso con ese ID.");
            return;
        }
        if (!curso.tieneCupoDisponible()) {
            System.out.println("Error: el curso ya alcanzo su cupo maximo.");
            return;
        }
        curso.setNumeroInscritos(curso.getNumeroInscritos() + 1);
        historial.agregar("Se inscribio un estudiante en '" + curso.getNombre() + "'.");
        System.out.println("Estudiante inscrito correctamente.");
    }

    private static void darDeBajaEstudiante() {
        System.out.println("--- Dar de baja estudiante ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        int id = leerEntero("ID del curso: ");
        Curso curso = obtenerPorId(id);
        if (curso == null) {
            System.out.println("No se encontro un curso con ese ID.");
            return;
        }
        if (curso.getNumeroInscritos() == 0) {
            System.out.println("Error: el curso no tiene estudiantes inscritos.");
            return;
        }
        curso.setNumeroInscritos(curso.getNumeroInscritos() - 1);
        historial.agregar("Se dio de baja un estudiante en '" + curso.getNombre() + "'.");
        System.out.println("Baja registrada correctamente.");
    }

    // ================= MODULO 2: ARBOL BINARIO DE BUSQUEDA =================

    private static void insertarEnArbol() {
        System.out.println("--- Insertar cursos en el arbol binario ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados para insertar.");
            return;
        }
        for (Curso c : cursos) {
            arbol.insertar(c);
        }
        historial.agregar("Se insertaron los cursos registrados en el arbol binario.");
        System.out.println("Cursos insertados en el arbol binario correctamente.");
    }

    private static void buscarEnArbol() {
        System.out.println("--- Buscar curso en el arbol binario ---");
        if (arbol.estaVacio()) {
            System.out.println("El arbol esta vacio. Primero inserte los cursos (opcion 6).");
            return;
        }
        int id = leerEntero("ID del curso a buscar: ");
        Curso encontrado = arbol.buscar(id);
        if (encontrado == null) {
            System.out.println("No se encontro ningun curso con ID " + id + " en el arbol.");
        } else {
            System.out.println("Curso encontrado: " + encontrado);
        }
        historial.agregar("Se realizo una busqueda en el arbol binario (ID " + id + ").");
    }

    private static void mostrarInorden() {
        System.out.println("--- Recorrido inorden del arbol (ordenado por ID) ---");
        if (arbol.estaVacio()) {
            System.out.println("El arbol esta vacio. Primero inserte los cursos (opcion 6).");
            return;
        }
        for (Curso c : arbol.recorridoInorden()) {
            System.out.println(c);
        }
    }

    // ================= MODULO 3: GRAFO =================

    private static void crearRelacionGrafo() {
        System.out.println("--- Crear relacion entre cursos (grafo) ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        int idOrigen = leerEntero("ID del curso origen (ej. prerrequisito): ");
        Curso origen = obtenerPorId(idOrigen);
        if (origen == null) {
            System.out.println("No se encontro un curso con ese ID.");
            return;
        }
        int idDestino = leerEntero("ID del curso destino: ");
        Curso destino = obtenerPorId(idDestino);
        if (destino == null) {
            System.out.println("No se encontro un curso con ese ID.");
            return;
        }
        int peso = leerEntero("Peso de la relacion (dificultad/prioridad/creditos): ");

        grafo.agregarVertice(idOrigen);
        grafo.agregarVertice(idDestino);
        grafo.agregarRelacion(idOrigen, idDestino, peso);

        historial.agregar("Se creo relacion en el grafo: " + origen.getNombre() + " -> " + destino.getNombre() + " (peso " + peso + ").");
        System.out.println("Relacion creada correctamente.");
    }

    private static void mostrarGrafo() {
        System.out.println("--- Grafo de relaciones entre cursos ---");
        System.out.println("1. Mostrar lista de adyacencia");
        System.out.println("2. Mostrar matriz de adyacencia");
        int opcion = leerEntero("Seleccione una opcion: ");
        if (opcion == 1) {
            grafo.mostrarListaAdyacencia(cursos);
        } else if (opcion == 2) {
            grafo.mostrarMatrizAdyacencia(cursos);
        } else {
            System.out.println("Opcion invalida.");
        }
    }

    // ================= MODULO 4: ORDENAMIENTOS =================

    private static void ordenar(String metodo) {
        System.out.println("--- Ordenar cursos ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        String criterio = pedirCriterio();

        switch (metodo) {
            case "bubbleDirecto":
                Ordenamientos.bubbleSortDirecto(cursos, criterio);
                System.out.println("Cursos ordenados con Bubble Sort directo (criterio: " + criterio + ").");
                break;
            case "bubbleInverso":
                Ordenamientos.bubbleSortInverso(cursos, criterio);
                System.out.println("Cursos ordenados con Bubble Sort inverso (criterio: " + criterio + ").");
                break;
            case "insercion":
                Ordenamientos.insercionDirecta(cursos, criterio);
                System.out.println("Cursos ordenados con insercion directa (criterio: " + criterio + ").");
                break;
            case "seleccion":
                Ordenamientos.seleccionDirecta(cursos, criterio);
                System.out.println("Cursos ordenados con seleccion directa (criterio: " + criterio + ").");
                break;
        }
        historial.agregar("Se ordenaron los cursos con metodo '" + metodo + "' usando criterio '" + criterio + "'.");
        mostrarCursos();
    }

    private static String pedirCriterio() {
        System.out.println("Criterios disponibles: id, clave, nombre, cupo, inscritos");
        String criterio = leerTexto("Ingrese el criterio: ").toLowerCase();
        switch (criterio) {
            case "id": case "clave": case "nombre": case "cupo": case "inscritos":
                return criterio;
            default:
                System.out.println("Criterio no reconocido, se usara 'id' por defecto.");
                return "id";
        }
    }

    // ================= MODULO 5: BUSQUEDAS =================

    private static void busquedaSecuencialMenu() {
        System.out.println("--- Busqueda secuencial (por ID) ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        int id = leerEntero("ID del curso a buscar: ");
        Busquedas.ResultadoBusqueda resultado = Busquedas.busquedaSecuencial(cursos, id);
        if (resultado.curso == null) {
            System.out.println("No se encontro un curso con ID " + id + ". (Pasos realizados: " + resultado.pasos + ")");
        } else {
            System.out.println("Curso encontrado: " + resultado.curso);
            System.out.println("Pasos realizados: " + resultado.pasos);
        }
        historial.agregar("Se realizo busqueda secuencial (ID " + id + ").");
    }

    private static void busquedaBinariaMenu() {
        System.out.println("--- Busqueda binaria (por ID) ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        List<Curso> copiaOrdenada = new ArrayList<>(cursos);
        Ordenamientos.insercionDirecta(copiaOrdenada, "id");
        System.out.println("(La lista se ordeno por ID antes de aplicar la busqueda binaria.)");

        int id = leerEntero("ID del curso a buscar: ");
        Busquedas.ResultadoBusqueda resultado = Busquedas.busquedaBinaria(copiaOrdenada, id);
        if (resultado.curso == null) {
            System.out.println("No se encontro un curso con ID " + id + ". (Pasos realizados: " + resultado.pasos + ")");
        } else {
            System.out.println("Curso encontrado: " + resultado.curso);
            System.out.println("Pasos realizados: " + resultado.pasos);
        }
        historial.agregar("Se realizo busqueda binaria (ID " + id + ").");
    }

    // ================= FUNCIONALIDAD =================

    private static void compararBusquedas() {
        System.out.println("--- Comparar busqueda secuencial vs binaria ---");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        List<Curso> copiaOrdenada = new ArrayList<>(cursos);
        Ordenamientos.insercionDirecta(copiaOrdenada, "id");

        int id = leerEntero("ID del curso a buscar: ");
        Busquedas.ResultadoBusqueda secuencial = Busquedas.busquedaSecuencial(cursos, id);
        Busquedas.ResultadoBusqueda binaria = Busquedas.busquedaBinaria(copiaOrdenada, id);

        System.out.println("Busqueda secuencial -> pasos: " + secuencial.pasos
                + (secuencial.curso == null ? " (no encontrado)" : " (encontrado)"));
        System.out.println("Busqueda binaria     -> pasos: " + binaria.pasos
                + (binaria.curso == null ? " (no encontrado)" : " (encontrado)"));

        if (binaria.pasos < secuencial.pasos) {
            System.out.println("Conclusion: la busqueda binaria fue mas eficiente en este caso.");
        } else if (binaria.pasos > secuencial.pasos) {
            System.out.println("Conclusion: la busqueda secuencial fue mas eficiente en este caso.");
        } else {
            System.out.println("Conclusion: ambas busquedas requirieron el mismo numero de pasos.");
        }
        historial.agregar("Se compararon busqueda secuencial (" + secuencial.pasos + " pasos) y binaria (" + binaria.pasos + " pasos) para ID " + id + ".");
    }

    private static void funcionalidadesExtra() {
        System.out.println("--- Otras funcionalidades extra ---");
        System.out.println("1. Mostrar curso con mayor numero de inscritos");
        System.out.println("2. Mostrar cursos con cupo disponible");
        System.out.println("3. Filtrar cursos por docente");
        int opcion = leerEntero("Seleccione una opcion: ");
        if (cursos.isEmpty()) {
            System.out.println("No existen cursos registrados.");
            return;
        }
        switch (opcion) {
            case 1:
                Curso masInscritos = cursos.get(0);
                for (Curso c : cursos) {
                    if (c.getNumeroInscritos() > masInscritos.getNumeroInscritos()) {
                        masInscritos = c;
                    }
                }
                System.out.println("Curso con mas inscritos: " + masInscritos);
                break;
            case 2:
                System.out.println("Cursos con cupo disponible:");
                boolean hayCupo = false;
                for (Curso c : cursos) {
                    if (c.tieneCupoDisponible()) {
                        System.out.println(c);
                        hayCupo = true;
                    }
                }
                if (!hayCupo) {
                    System.out.println("Ningun curso tiene cupo disponible.");
                }
                break;
            case 3:
                String docente = leerTexto("Nombre del docente a filtrar: ");
                System.out.println("Cursos impartidos por " + docente + ":");
                boolean hayCoincidencia = false;
                for (Curso c : cursos) {
                    if (c.getDocente().equalsIgnoreCase(docente)) {
                        System.out.println(c);
                        hayCoincidencia = true;
                    }
                }
                if (!hayCoincidencia) {
                    System.out.println("No se encontraron cursos de ese docente.");
                }
                break;
            default:
                System.out.println("Opcion invalida.");
        }
    }

    private static void guardarHistorialEnArchivo() {
        if (historial.estaVacio()) {
            System.out.println("El historial esta vacio, no hay nada que guardar.");
            return;
        }
        historial.guardarEnArchivo("historial.txt");
    }

    // ================= UTILIDADES =================

    private static Curso obtenerPorId(int id) {
        for (Curso c : cursos) {
            if (c.getIdCurso() == id) {
                return c;
            }
        }
        return null;
    }

    private static boolean existeId(int id) {
        return obtenerPorId(id) != null;
    }

    private static boolean existeClave(String clave) {
        for (Curso c : cursos) {
            if (c.getClave().equalsIgnoreCase(clave)) {
                return true;
            }
        }
        return false;
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Entrada invalida, ingrese un numero entero: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }
}
