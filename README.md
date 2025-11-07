# 🏋️‍♀️ Sistema de Gestión de Gimnasio  

## 📘 Descripción General

Este proyecto fue desarrollado en **Java**, aplicando **patrones de diseño** (Singleton, Facade y Strategy) y utilizando **archivos JSON** para el almacenamiento de datos.  
Además, el sistema puede ejecutarse dentro de un **contenedor Docker**, garantizando portabilidad y un entorno controlado.  

El objetivo principal es gestionar un gimnasio, permitiendo registrar clientes, crear clases, reservar turnos y calcular precios según el nivel del cliente.

---

## 🧩 Acerca del Proyecto

El sistema está compuesto por varias clases que interactúan para simular el funcionamiento de un gimnasio:  

- 🧍‍♀️ **Cliente:** almacena el nombre, nivel y registro de los usuarios.  
- 🏋️‍♂️ **ClaseGimnasio:** define clases de entrenamiento con su nivel y cupo disponible.  
- 📅 **Turno:** vincula un cliente con una clase y una fecha.  
- 📁 **JsonRepository:** gestiona la lectura y escritura de datos persistentes en formato JSON.  
- 🧠 **GimnasioFacade:** centraliza las operaciones principales del sistema.  
- 🔒 **DataStoreSingleton:** asegura una única instancia de acceso a los datos.  
- 💰 **StrategyPrecio / PrecioPorNivelStrategy:** aplica estrategias de cálculo según el nivel del cliente.  

---

## ⚙️ Funciones Principales

✅ Registrar nuevos **clientes**.  
✅ Crear **clases de gimnasio** con nivel y cupo.  
✅ Reservar **turnos** para los clientes.  
✅ Calcular el **precio final** según el nivel.  
✅ Guardar y cargar datos desde archivos `.json`.  
✅ Ejecutar el sistema dentro de **Docker**.  

---

## 🧠 Tecnologías Utilizadas

- ☕ **Java 17 (Eclipse Temurin)**  
- 🧰 **Maven**  
- 🧾 **Gson** (para el manejo de archivos JSON)  
- 🐳 **Docker**  

---

## 🐳 Ejecución con Docker

Estrcutura del Proyecto
```bash
# Construir la imagen
docker build -t sistema-gimnasio .
src/
 └── main/
      └── java/com/example/gimnasio/
           ├── model/
           │    ├── Cliente.java
           │    ├── ClaseGimnasio.java
           │    ├── Turno.java
           ├── repo/
           │    ├── JsonRepository.java
           ├── patterns/
           │    ├── DataStoreSingleton.java
           │    ├── StrategyPrecio.java
           │    ├── PrecioPorNivelStrategy.java
           │    ├── GimnasioFacade.java
           └── Main.java
👩‍💻 Autoras

Daisi Flores Ivana y Humpiri Mariana
📍 Instituto Manuel Belgrano – Mendoza
📚 Práctica Profesionalizante II
🕓 Año 2025
# Ejecutar el contenedor
docker run --name gimnasio-container sistema-gimnasio
