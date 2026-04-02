# actividad-6
Simulador de Juego de Cartas "La Ronda"
Implementación con Lista Enlazada Circular en Java
Descripción del Proyecto

Este proyecto consiste en el desarrollo de un simulador de juego de cartas basado en turnos continuos. Los jugadores participan en una ronda en la cual acumulan puntos y son eliminados si superan un límite establecido.

La solución utiliza una lista enlazada circular para gestionar los turnos de manera eficiente, garantizando que el flujo del juego sea continuo sin interrupciones.

Objetivo

Aplicar los principios de las listas enlazadas circulares para:

Gestionar turnos de forma continua
Permitir eliminación dinámica de jugadores
Mantener la estructura circular en todo momento
Simular un entorno de ejecución cíclico
Fundamento Teórico

Una lista enlazada circular es una estructura de datos en la cual:

Cada nodo contiene una referencia al siguiente nodo
El último nodo apunta nuevamente al primero
No existen referencias nulas en el recorrido

Esta estructura permite iterar de manera indefinida, lo cual es útil en sistemas donde los elementos deben procesarse en ciclos, como en juegos por turnos.

Funcionamiento del Sistema
Se crean los jugadores del juego.
Los jugadores se insertan en una lista circular.
Se establece un nodo como jugador actual.
En cada turno:
Se generan puntos aleatorios
Se suman al jugador actual
Si el jugador supera el límite de puntos, es eliminado
El turno pasa al siguiente jugador.
El proceso continúa hasta que quede un solo jugador.
Estructura del Proyecto
Jugador.java

Clase que representa a cada participante del juego.

Atributos:

nombre
puntos
NodoCircular.java

Clase que representa un nodo de la lista enlazada circular.

Atributos:

dato (Jugador)
siguiente (referencia al siguiente nodo)
ListaCircular.java

Clase encargada de la lógica del sistema.

Responsabilidades:

Insertar jugadores
Eliminar el jugador actual
Avanzar el turno
Ejecutar la simulación del juego
Main.java

Clase principal que inicializa el sistema y ejecuta la simulación.

Algoritmos Clave
Inserción de jugadores

Para insertar un nuevo jugador:

Si la lista está vacía, el nodo se apunta a sí mismo.
Si la lista contiene elementos, se recorre hasta el último nodo.
Se enlaza el nuevo nodo manteniendo la referencia circular.
Eliminación del jugador actual

Para eliminar el nodo actual:

Se busca el nodo anterior al actual.
Se redirige la referencia del nodo anterior al siguiente del actual.
Se actualiza el nodo actual.

Caso especial: si solo existe un nodo, la lista se vacía.

Avance de turno

El turno se mueve simplemente avanzando al siguiente nodo de la lista.

Ejemplo de Ejecución

Salida en consola:

Juan tiene 5
Pedro tiene 8
Ana tiene 12
Luis tiene 21
Eliminado: Luis
...
Ganador: Ana

Ejecución del Proyecto

Compilar:
javac *.java

Ejecutar:
java Main

Ventajas de la Lista Circular
Permite gestionar turnos sin reinicio manual
Facilita la iteración continua
Mantiene la estructura incluso tras eliminaciones
Evita el uso de estructuras adicionales para ciclos
Consideraciones
Se debe manejar correctamente el caso de lista con un solo nodo
Es fundamental mantener la referencia circular en todo momento
Evitar errores de referencia al eliminar nodos
Conclusión

La lista enlazada circular es una estructura eficiente para modelar sistemas de turnos continuos. En este proyecto, permite simular un juego dinámico donde los jugadores son eliminados progresivamente sin afectar el flujo de ejecución.

Autor

Estudiante:juan camilo puentes lara
Asignatura: Estructuras de Datos