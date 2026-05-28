📘 PROYECTO FINAL
PROGRAMACIÓN 3

1. DATOS GENERALES

Nombre del proyecto: Sistema de Gestión de Restaurante
Materia: Programación 3
Institución: Universidad Autónoma de Aguascalientes
Departamento: Centro de Ciencias Básicas
Lenguaje de programación: Java
IDE utilizado: Visual Studio Code
Versión del JDK: Java SE 17 (LTS)

Integrantes del equipo

Héctor Abraham Aguilar Galindo
Erick Gustavo Gallardo Cuevas
Paul Daniel González Herrada


2. OBJETIVO GENERAL
Aplicar de manera integral los conceptos fundamentales de la Programación Orientada a Objetos, mediante el desarrollo de un sistema funcional para la gestión de un restaurante, incorporando clases, herencia, polimorfismo, colecciones dinámicas, manejo de archivos, concurrencia e interfaz gráfica.

3. DESCRIPCIÓN DEL PROYECTO
El proyecto consiste en el desarrollo de un Sistema de Gestión de Restaurante, el cual permite administrar pedidos, productos y ventas a través de una aplicación desarrollada en Java con interfaz gráfica utilizando Swing.
El sistema simula el funcionamiento básico de un restaurante, permitiendo la creación de pedidos, el cálculo automático del total, el registro de ventas y la persistencia de la información mediante archivos de texto y binarios.

4. FUNCIONALIDADES DEL SISTEMA

Registro de pedidos
Agregado de platillos y bebidas
Cálculo automático del total del pedido
Generación de ventas
Almacenamiento de ventas en archivos de texto (ventas.txt)
Almacenamiento de ventas en archivos binarios (ventas.bin)
Simulación de la preparación de pedidos mediante hilos
Interfaz gráfica interactiva desarrollada con Java Swing


5. CONCEPTOS DE PROGRAMACIÓN ORIENTADA A OBJETOS IMPLEMENTADOS

Concepto                -   Implementación
Clases y objetos        -   Producto, Platillo, Bebida, Pedido, Venta
Herencia                -   Platillo y Bebida heredan de Producto
Polimorfismo            -   Uso del método getDescripcion() sobreescrito
Encapsulamiento         -   Atributos privados y protegidos
Colecciones dinámicas   -   ArrayList para productos del pedido
Manejo de archivos      -   Archivos de texto y binarios
Concurrencia            -   Uso de hilos (Thread)
Interfaz gráfica        -   Java Swing

🗂️ Estructura del proyecto

restaurante/
│
├── src/
│   ├── app/
│   │   └── Main.java
│   ├── modelo/
│   │   ├── Producto.java
│   │   ├── Platillo.java
│   │   ├── Bebida.java
│   │   ├── Pedido.java
│   │   └── Venta.java
│   ├── persistencia/
│   │   ├── ArchivoTexto.java
│   │   └── ArchivoBinario.java
│   ├── hilos/
│   │   └── HiloCocina.java
│   └── vista/
│       └── VentanaPrincipal.java
│
├── ventas.txt
├── ventas.bin
└── README.md

7. REQUISITOS PARA EJECUTAR EL PROYECTO

Java JDK 17 (LTS)
Visual Studio Code
Extension Pack for Java
Sistema operativo Windows, macOS o Linux


8. EJECUCIÓN DEL SISTEMA

Abrir la carpeta del proyecto en Visual Studio Code
Verificar que el JDK 17 esté correctamente configurado
Ejecutar la clase Main.java
Utilizar la interfaz gráfica para agregar productos y finalizar ventas


9. MANEJO DE ERRORES

Validación para evitar finalizar una venta sin productos
Manejo de excepciones en archivos de texto y binarios
Control de errores en la ejecución de hilos


10. CONCLUSIÓN
El sistema desarrollado cumple con todos los requisitos establecidos para el Proyecto Final de Programación Orientada a Objetos, integrando de manera correcta los principios de POO, el uso de colecciones dinámicas, el manejo de archivos, la concurrencia y una interfaz gráfica funcional, demostrando una aplicación práctica y estructurada de los conocimientos adquiridos durante el curso.