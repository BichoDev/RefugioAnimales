# 🐾 Refugio de Animales – Sistema en Consola (Java)

Proyecto desarrollado en **Java** que implementa un sistema de gestión en consola para un **Refugio de Animales**.  
El sistema permite administrar animales rescatados, especies, estados de adopción y generar reportes generales de forma **simple, robusta y clara**, pensado para el uso diario por voluntarios.

---

## 🎯 Objetivo del proyecto

- Registrar animales rescatados
- Registrar especies disponibles
- Gestionar estados de adopción
- Consultar animales disponibles y adoptados
- Generar reportes generales
- Aplicar estructuras de datos fundamentales de Java

---

## ⚙️ Tecnologías utilizadas

- Java SDK 21
- Aplicación de consola
- Git y GitHub

---

## 📌 Reglas del desarrollo

- Archivo único: `RefugioAnimales.java`
- Uso de `Scanner` para interacción con el usuario
- Menú principal implementado con `do-while`
- Todas las funciones son `static`
- No se utiliza Programación Orientada a Objetos (POO)
- Validaciones obligatorias de entradas
- El programa no se rompe ante errores del usuario

---

## 🧩 Estructuras de datos utilizadas

El sistema utiliza obligatoriamente las siguientes estructuras:

### 🔹 List
```java
List<String> animales;
Almacena los nombres de los animales registrados en el refugio.

🔹 Map (Animal → Estado)
Map<String, String> estadoAnimal;
Relaciona cada animal con su estado de adopción:

Disponible

Adoptado

🔹 Set
Set<String> especies;
Almacena las especies registradas sin permitir duplicados.

🔹 Map (Animal → Especie)
Map<String, String> animalEspecie;
Relaciona cada animal con su especie correspondiente.

🔹 Array
String[] estados = {"Disponible", "Adoptado"};
Estados fijos utilizados por el sistema.

🧭 Menú principal del sistema
=== REFUGIO DE ANIMALES ===
1. Registrar animal
2. Registrar especie
3. Marcar animal como adoptado
4. Mostrar animales disponibles
5. Mostrar animales adoptados
6. Mostrar reporte general
7. Salir
🔹 Funcionalidades del sistema
1️⃣ Registrar especie
Permite registrar nuevas especies

Evita duplicados automáticamente mediante Set

2️⃣ Registrar animal
Solicita nombre y especie

Valida que la especie exista

No permite animales duplicados

Registra el estado inicial como Disponible

3️⃣ Marcar animal como adoptado
Muestra únicamente animales disponibles

Permite seleccionar un animal

Cambia su estado a Adoptado

4️⃣ Mostrar animales disponibles
Lista solo animales con estado Disponible

5️⃣ Mostrar animales adoptados
Lista solo animales con estado Adoptado

6️⃣ Reporte general
Muestra:

Total de animales registrados

Total de animales disponibles

Total de animales adoptados

Tabla con formato:

Nombre | Especie | Estado
🧪 Validaciones implementadas
No se permite registrar animales si no existen especies

No se permiten animales duplicados

No se permiten especies inexistentes

No se pueden adoptar animales inexistentes

Las entradas inválidas no rompen el programa

Mensajes de error claros para el usuario

▶️ Cómo ejecutar el proyecto
1. Compilar
javac RefugioAnimales.java
2. Ejecutar
java RefugioAnimales
📂 Estructura del proyecto
refugio-animales/
│
├── RefugioAnimales.java
├── README.md
└── .gitignore
💡 Aprendizajes clave
Uso correcto de List, Set, Map y arrays

Validación de datos en aplicaciones de consola

Implementación de menús con do-while

Uso básico de Streams para filtros y conteos

Buenas prácticas de organización y legibilidad

Base sólida para futura Programación Orientada a Objetos

👥 Integrantes del equipo
Vicente Andree Díaz Vergara
(Agregar más integrantes si corresponde)

📌 Nota final
Este proyecto fue desarrollado con fines académicos y formativos, y está pensado como base para evolucionar posteriormente a:

Programación Orientada a Objetos

Persistencia de datos

Interfaces gráficas

Aplicaciones web

🐶🐱 Proyecto educativo – Refugio de Animales