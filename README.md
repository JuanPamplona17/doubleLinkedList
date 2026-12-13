# Lista Doblemente Enlazada (Java)

Implementación genérica de una **Lista Doblemente Enlazada** (`DoublyLinkedList<T>`) en Java junto con una clase de prueba.

## Archivos

- `DoublyLinkedList.java`: clase genérica con punteros `head`, `tail` y contador `size`, e implementa:
  - `getSize()`: devuelve el número de elementos.
  - `insert(T data)`: inserta un elemento al final de la lista.
  - `get(int index)`: obtiene el elemento en la posición indicada.
  - `contains(T data)`: verifica si un elemento está en la lista.
  - `printList()`: imprime todos los elementos por consola.
  - `remove(T data)`: elimina la primera ocurrencia de un elemento.
  - `replace(T oldData, T newData)`: reemplaza la primera ocurrencia de un valor por otro.
  - `concatenate(DoublyLinkedList<T> otherList)`: concatena otra lista al final de la actual.
- `Main.java`: programa de demostración que crea dos listas de `String` y prueba todas las operaciones.

## Requisitos

- Java (JDK).

## Cómo ejecutar

```bash
java Main.java
```
