# Simulador de Cola de Atención al Cliente

Autor: Emilio Lima  
Curso: Estructuras de Datos  
Lenguaje: Java JDK 11 o superior

## Descripción

Este proyecto implementa un simulador de atención al cliente para una sucursal bancaria. El sistema utiliza una cola para manejar los clientes en espera y una pila para registrar el historial de clientes atendidos.

Las estructuras de datos fueron implementadas desde cero usando nodos y referencias, sin utilizar `java.util.Stack`, `java.util.Queue`, `java.util.LinkedList` ni colecciones de Java para la lógica de pila y cola.

## Estructura del proyecto

```text
simulador-cola-java/
├── src/
│   ├── Cliente.java
│   ├── Nodo.java
│   ├── Cola.java
│   ├── Pila.java
│   └── Simulador.java
├── data/
│   └── clientes.txt
└── README.md
```

## Funcionalidades

1. Cargar clientes desde archivo `clientes.txt`.
2. Agregar clientes manualmente.
3. Atender al siguiente cliente de la cola.
4. Ver la cola de espera.
5. Ver historial de clientes atendidos.
6. Consultar el último cliente atendido.
7. Retirar el último registro del historial.
8. Salir del sistema.

## Formato del archivo clientes.txt

```text
ID,Nombre,Servicio
001,María López,Ventas
002,Juan Pérez,Soporte
```

## Cómo compilar y ejecutar

Desde la carpeta raíz del proyecto, ejecutar:

```bash
javac src/*.java
java -cp src Simulador
```

## Requisitos

- Java JDK 11 o superior.
- Consola, terminal o IDE como NetBeans, IntelliJ IDEA o VS Code.

## Notas

El archivo `clientes.txt` debe permanecer dentro de la carpeta `data`, ya que el programa lo busca en la ruta:

```text
data/clientes.txt
```
