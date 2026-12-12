# BibliotecaVideojuegos

## Descripción

BibliotecaVideojuegos es una aplicación desarrollada en Java que permite gestionar videojuegos, plataformas y desarrolladoras mediante una base de datos MySQL.

La aplicación utiliza JDBC para la conexión con la base de datos y permite realizar operaciones CRUD sobre los videojuegos almacenados.

## Problema que resuelve

Esta aplicación permite gestionar una colección de videojuegos de forma organizada mediante una base de datos relacional.

## Tecnologías utilizadas

- Java
- MySQL
- JDBC
- NetBeans
- Git
- GitHub
- Draw.io

## Funcionalidades

### Videojuegos

- Insertar videojuegos
- Mostrar videojuegos
- Actualizar estado de videojuegos
- Eliminar videojuegos
- Buscar videojuegos por título
- Validar videojuegos duplicados

### Plataformas

- Insertar plataformas
- Mostrar plataformas

### Desarrolladoras

- Insertar desarrolladoras
- Mostrar desarrolladoras

## Estructura del proyecto

- BibliotecaVideojuegos.java
- ConexionBD.java
- VideojuegoDAO.java
- PlataformaDAO.java
- DesarrolladoraDAO.java
- Videojuego.java
- Plataforma.java
- Desarrolladora.java

## Base de datos

El proyecto utiliza tres tablas relacionadas:

- videojuego
- plataforma
- desarrolladora

Cada videojuego está relacionado con una plataforma y una desarrolladora mediante claves foráneas.

## Requisitos

- Java JDK
- MySQL Server
- MySQL Connector/J
- NetBeans

## Instalación

1. Clonar o descargar el proyecto.
2. Abrir el proyecto en NetBeans.
3. Crear la base de datos en MySQL.
4. Configurar los datos de conexión en ConexionBD.java.
5. Ejecutar la aplicación.

## Diagrama UML

El proyecto incluye un diagrama de clases UML realizado con Draw.io.

## Autor

Raúl García Ortega
