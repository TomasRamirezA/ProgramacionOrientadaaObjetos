# Programación Orientada a Objetos – Repositorio

## 📖 Descripción General
Este repositorio contiene todo el material del curso **Programación Orientada a Objetos (POOB)**. Incluye una serie de laboratorios (lab1‑lab6) que introducen y profundizan en los conceptos clave del paradigma orientado a objetos, así como dos proyectos finales donde se aplican dichos conceptos de forma integrada.

---

## 🧪 Laboratorios

| Laboratorio | Tema principal | Breve descripción | Archivos clave |
|-------------|----------------|-------------------|---------------|
| **lab1** | Clases y objetos básicos | Creación de una pequeña aplicación de consola que modela jugadores y enemigos. Se introducen constructores, atributos y métodos simples. | `Lab1.java`, `Jugador.java`, `Enemigo.java` |
| **lab2** | Herencia y polimorfismo | Se amplía el modelo anterior con una jerarquía de clases `Arma`, `Espada`, `Arco`. Demostración de sobrescritura de métodos y uso de referencias de tipo superclase. | `Arma.java`, `Espada.java`, `Arco.java` |
| **lab3** | Encapsulamiento y modificadores de acceso | Implementación de una agenda de contactos. Se muestra cómo proteger datos con `private` y exponerlos mediante getters/setters y métodos de validación. | `Agenda.java`, `Contacto.java` |
| **lab4** | Interfaces y clases abstractas | Simulación de un sistema de pago con múltiples métodos (`Tarjeta`, `PayPal`). Se utilizan interfaces para definir el contrato y clases abstractas para comportamiento común. | `MetodoPago.java`, `Tarjeta.java`, `PayPal.java` |
| **lab5** | Colecciones genéricas y iteradores | Uso de `List`, `Set` y `Map` para gestionar catálogos de productos. Se incluyen ejemplos de iteración con `for‑each` y `Iterator`. | `Catalogo.java`, `Producto.java` |
| **lab6** | Excepciones y manejo de errores | Construcción de un parser sencillo que lee datos de un archivo y lanza excepciones personalizadas (`FormatoIncorrectoException`). Se muestra el uso de `try/catch/finally`. | `Parser.java`, `FormatoIncorrectoException.java` |

---

## 🚀 Proyectos Finales

# Proyecto Programación Orientada a Objetos

## ✨ Introducción
Este repositorio contiene todos los laboratorios y el proyecto final de la asignatura **Programación Orientada a Objetos** del curso de Ingeniería de Software. Cada laboratorio está diseñado para practicar conceptos clave de la POO y patrones de diseño, mientras que el proyecto final integra todos los aprendizajes en una aplicación coherente.

---

## 📚 Laboratorios

| Laboratorio | Tema | Descripción detallada |
|-------------|------|------------------------|
| **lab1** | Clases básicas y relaciones **Jugador‑Enemigo** | Implementación de un juego sencillo donde se modelan objetos `Jugador` y `Enemigo`, gestión de movimientos y colisiones.
| **lab2** | **Herencia** y **Polimorfismo** | Creación de una jerarquía de armas (`Arma`, `Espada`, `Arco`) que utilizan polimorfismo para definir comportamientos de ataque diferentes.
| **lab3** | **Interfaces** y **Clases abstractas** | Definición de la interfaz `Colisionable` y una clase abstracta `Entidad` para manejar objetos que pueden colisionar en el juego.
| **lab4** | **Patrones de diseño** – *Factory* y *Singleton* | Implementación de un `Factory` para crear niveles y un `Singleton` para gestionar el estado global del juego.
| **lab5** | **Manejo de excepciones** y validación de entrada | Uso de excepciones personalizadas para validar datos de configuración y entradas del usuario.
| **lab6** | **Persistencia** con JSON y **Serialización** | Guardado y carga de partidas usando archivos JSON, demostrando serialización de objetos complejos.

---

## 🚀 Proyecto Final

El proyecto final combina los conceptos de todos los laboratorios en una arquitectura **MVC (Modelo‑Vista‑Controlador)** con los siguientes componentes:

- **Modelo**: Representa la lógica del juego, entidades, y gestión del estado.
- **Vista**: Interfaz gráfica basada en Swing que muestra el juego y permite interacción.
- **Controlador**: Coordina las acciones del usuario con el modelo, implementando los patrones **Observer** y **Command** para comunicaciones desacopladas.
- **Características clave**:
  - Guardado/ carga de partidas.
  - Sistema de niveles con generación dinámica.
  - Registro de eventos y pruebas unitarias extensas.

---

## 🛠️ Cómo ejecutar el proyecto

1. **Clonar el repositorio**
   ```bash
   git clone https://github.com/TomasRamirezA/ProgramacionOrientadaaObjetos.git
   cd ProgramacionOrientadaaObjetos
   ```
2. **Compilar y ejecutar** (requiere JDK 17 o superior)
   ```bash
   javac -d bin $(find . -name "*.java")
   java -cp bin Main
   ```
3. **Ejecutar pruebas**
   ```bash
   javac -d test-bin $(find . -name "*Test.java")
   java -cp test-bin org.junit.runner.JUnitCore <TestClassName>
   ```

---

## 🤝 Contribuir
- Forkea el repositorio.
- Crea una rama para tu mejora (`git checkout -b feature/nueva‑funcionalidad`).
- Realiza tus cambios, asegúrate de que los tests pasen (`./gradlew test` o el comando que corresponda). 
- Abre un **Pull Request** describiendo los cambios y actualiza este README si añades nuevos laboratorios o funcionalidades.

---

## 📄 Licencia
Este proyecto está bajo la Licencia MIT. Consulta el archivo `LICENSE` para más detalles.
