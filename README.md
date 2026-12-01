# 🏨 Hotel Los Chigüiros

Sistema web de gestión hotelera desarrollado para optimizar los procesos administrativos del Hotel Los Chigüiros, ubicado en la Vereda Pompeya, Villavicencio (Meta), Colombia.

El sistema permite gestionar clientes, habitaciones, reservas y usuarios mediante una aplicación web basada en Java utilizando arquitectura MVC.

---

# 🎯 Objetivo del Proyecto

Desarrollar una plataforma web que permita centralizar la información administrativa del hotel, facilitando la gestión de huéspedes, reservas y habitaciones, reduciendo procesos manuales y mejorando la organización de la información.

---

# 🚀 Tecnologías Utilizadas

| Tecnología | Uso |
| --- | --- |
| Java JDK 21              | Lenguaje principal de desarrollo |
| Jakarta EE 10            | Desarrollo de aplicaciones empresariales |
| Servlets                 | Gestión de peticiones HTTP |
| JSP                      | Generación dinámica de contenido |
| MySQL 8                  | Sistema gestor de base de datos |
| JDBC                     | Conexión entre Java y MySQL |
| Maven                    | Gestión de dependencias y compilación |
| GlassFish 7              | Servidor de aplicaciones |
| HTML5                    | Estructura de interfaces |
| CSS3                     | Diseño de la interfaz |
| JavaScript               | Funcionalidades del cliente |

---

# 🏗 Arquitectura

El proyecto utiliza el patrón de diseño MVC (Modelo \- Vista \- Controlador).

Usuario

   │

   ▼

Vista (JSP)

   │

   ▼

Controladores (Servlets)

   │

   ▼

DAO

   │

   ▼

MySQL

### Modelo (Model)

Representa las entidades de negocio:

- Usuario
- Cliente
- Habitacion
- Reserva

### Vista (View)

Interfaces JSP utilizadas para la interacción con el usuario.

### Controlador (Controller)

Servlets encargados de procesar solicitudes y coordinar la comunicación entre las vistas y la base de datos.

### DAO

Clases responsables de realizar operaciones CRUD sobre MySQL.

---

# 📋 Requisitos del Sistema

- Java JDK 21 o superior
- Apache NetBeans 25
- Eclipse GlassFish 7
- Maven
- MySQL Server 8
- MySQL Workbench (opcional)

---

# ⚙️ Instalación

## 1\. Clonar el repositorio

git clone [https://github.com/difer1742/Hotel\-\-los\-\-\-chiguiros.git](https://github.com/difer1742/Hotel--los---chiguiros.git)

Ingresar al proyecto:

cd Hotel\-\-los\-\-\-chiguiros

---

## 2\. Crear base de datos

CREATE DATABASE hotel\_chiguiros;

Seleccionar la base de datos:

USE hotel\_chiguiros;

---

## 3\. Ejecutar script SQL

Ejecutar el archivo:

database/scripts.sql

Este script crea las tablas necesarias para el sistema.

---

## 4\. Configurar conexión

Editar:

src/main/java/com/hotel\_los\_chiguiros/config/Conexion.java

Configurando:

private static final String URL =

        "jdbc:mysql://localhost:3306/hotel\_chiguiros";

private static final String USER =

        "root";

private static final String PASSWORD =

        "123456";

---

## 5\. Configurar GlassFish

Desde NetBeans:

Services

 └── Servers

      └── Add Server

Seleccionar:

GlassFish Server 7

---

## 6\. Ejecutar el proyecto

Run Project

---

# 🗄 Modelo de Datos

Actualmente el sistema incluye las siguientes entidades:

## Usuarios

Gestiona el acceso al sistema.

Campos principales:

- id\_usuario
- usuario
- password
- estado

---

## Clientes

Información de huéspedes.

Campos principales:

- id\_cliente
- nombres
- apellidos
- documento
- telefono
- correo

---

## Habitaciones

Información de habitaciones del hotel.

Campos principales:

- id\_habitacion
- numero\_habitacion
- tipo
- precio
- estado

---

## Reservas

Registro de hospedajes.

Campos principales:

- id\_reserva
- id\_cliente
- id\_habitacion
- fecha\_ingreso
- fecha\_salida
- estado

---

# ✅ Funcionalidades Implementadas

## Login

- Validación de usuarios.
- Conexión a MySQL.
- Acceso al dashboard.

---

## Gestión de Habitaciones

- Registrar habitación.
- Listar habitaciones.
- Editar habitación.
- Eliminar habitación.

---

## Gestión de Clientes

- Registrar cliente.
- Listar clientes.
- Editar cliente.
- Eliminar cliente.

---

## Gestión de Reservas

- Registrar reserva.
- Listar reservas.
- Editar reserva.
- Eliminar reserva.
- Relación Cliente\-Habitación mediante JOIN.

---

# 📁 Estructura Actual del Proyecto

com.hotel\_los\_chiguiros

├── config

│   └── Conexion.java

│

├── controller

│   ├── LoginServlet.java

│   ├── PruebaConexion.java

│   └── PruebaLogin.java

│

├── controller.clientes

│   ├── ClienteServlet.java

│   ├── EditarClienteServlet.java

│   ├── EliminarClienteServlet.java

│   └── ListarClientesServlet.java

│

├── controller.habitaciones

│   ├── HabitacionServlet.java

│   ├── EditarHabitacionServlet.java

│   ├── EliminarHabitacionServlet.java

│   └── ListarHabitacionesServlet.java

│

├── controller.reservas

│   ├── CrearReservaServlet.java

│   ├── ReservaServlet.java

│   ├── EditarReservaServlet.java

│   ├── EliminarReservaServlet.java

│   └── ListarReservasServlet.java

│

├── dao

│   ├── UsuarioDAO.java

│   ├── ClienteDAO.java

│   ├── HabitacionDAO.java

│   └── ReservaDAO.java

│

└── model

    ├── Usuario.java

    ├── Cliente.java

    ├── Habitacion.java

    └── Reserva.java

---

# 🔒 Seguridad Implementada

- Uso de PreparedStatement.
- Validación básica de formularios.
- Separación de responsabilidades mediante MVC.
- Manejo de excepciones.

---

# ⚠️ Mejoras Futuras

- Implementación de HttpSession.
- Restricción de acceso al Dashboard.
- Encriptación de contraseñas.
- Gestión de empleados.
- Gestión de turnos.
- Gestión de nómina.
- Dashboard dinámico.
- Reportes administrativos.

---

# 📊 Estado del Proyecto

## Funcionalidades Implementadas

### Login

- ✅ Inicio de sesión
- ✅ Validación de usuarios

### Habitaciones

- ✅ Crear
- ✅ Listar
- ✅ Editar
- ✅ Eliminar

### Clientes

- ✅ Crear
- ✅ Listar
- ✅ Editar
- ✅ Eliminar

### Reservas

- ✅ Crear
- ✅ Listar
- ✅ Editar
- ✅ Eliminar

---

## Funcionalidades Planificadas

### Empleados

- ⬜ Registrar
- ⬜ Editar
- ⬜ Eliminar

### Turnos

- ⬜ Programación de horarios
- ⬜ Malla de turnos

### Nómina

- ⬜ Liquidación salarial
- ⬜ Horas extras
- ⬜ Reportes

---

# 🌐 Repositorio GitHub

[https://github.com/difer1742/Hotel\-\-los\-\-\-chiguiros](https://github.com/difer1742/Hotel--los---chiguiros)

---

# 👨‍💻 Autor

**Diego Fernando Cardozo Polania**

Proyecto desarrollado para apoyar la digitalización de los procesos administrativos del Hotel Los Chigüiros, Vereda Pompeya, Villavicencio (Meta), Colombia.


