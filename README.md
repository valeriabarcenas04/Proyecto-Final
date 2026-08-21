# Proyecto-Final
3 Parcial

Actualización del Sistema de Gestión de Cursos UTC que integra **árboles
binarios de búsqueda, grafos, métodos de ordenamiento y métodos de
búsqueda**, en Java, en modalidad de consola.

## Estructura del proyecto

```
Parcial3/
├── src/
│   ├── Main.java              -> Menú principal e integración de todos los módulos
│   ├── Curso.java              -> Clase entidad (idCurso, clave, nombre, docente, cupo, inscritos)
│   ├── NodoArbolCurso.java     -> Nodo del árbol binario de búsqueda
│   ├── ArbolCursos.java        -> Árbol binario: insertar, buscar, recorrido inorden
│   ├── GrafoCursos.java        -> Grafo dirigido y ponderado (lista/matriz de adyacencia)
│   ├── Ordenamientos.java      -> Bubble Sort directo/inverso, inserción y selección directa
│   ├── Busquedas.java          -> Búsqueda secuencial y binaria (con conteo de pasos)
│   └── HistorialAcciones.java  -> Historial de acciones con lista enlazada propia
├── capturas/                   -> (agregar aquí las capturas de pantalla para el documento/README)
└── README.md
```

## Qué incluye cada módulo

- **Árbol binario de búsqueda**: los cursos se insertan usando `idCurso`
  como criterio. Permite insertar, buscar y mostrar el recorrido inorden
  (cursos ordenados por id).
- **Grafo**: dirigido y ponderado. Cada vértice es un curso y cada arista
  representa una relación (por ejemplo, prerrequisito) con un peso
  (dificultad/prioridad/créditos). Se puede visualizar como lista o como
  matriz de adyacencia.
- **Ordenamientos**: Bubble Sort directo, Bubble Sort inverso, inserción
  directa y selección directa, seleccionando el criterio (`id`, `clave`,
  `nombre`, `cupo`, `inscritos`).
- **Búsquedas**: secuencial, binaria (requiere lista ordenada por id —
  el programa la ordena automáticamente antes de buscar) y búsqueda en el
  árbol binario.
- **Historial de acciones**: lista enlazada propia que registra cada
  operación relevante; se puede mostrar en consola (recorrido recursivo)
  o exportar a `historial.txt`.

## Casos de prueba sugeridos

1. Registrar al menos 5 cursos (opción 1).
2. Buscar un curso existente e inexistente (opciones 7, 15 o 16).
3. Insertar cursos en el árbol e imprimir el recorrido inorden
   (opciones 6 y 8).
4. Buscar un curso en el árbol binario (opción 7).
5. Crear al menos 4 relaciones entre cursos en el grafo (opción 9).
6. Mostrar la matriz o lista de adyacencia (opción 10).
7. Ordenar con Bubble Sort directo e inverso (opciones 11 y 12).
8. Ordenar con inserción directa o selección directa (opciones 13 y 14).
9. Ejecutar búsqueda secuencial y binaria (opciones 15 y 16).
10. Mostrar el historial de acciones y actualizar el repositorio
    (opción 17).
