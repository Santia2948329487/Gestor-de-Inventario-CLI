# 👨‍💻 Proyecto Empleados en Kotlin

## 📌 Descripción
Este es un proyecto de consola en **Kotlin** que gestiona una lista de empleados y permite realizar varias operaciones:

1. Definir una clase `Empleado(nombre, edad, salario, departamento)`.
2. Crear una lista de al menos 5 empleados.
3. Filtrar los mayores de 30 años.
4. Agrupar los empleados por departamento.
5. Calcular el salario promedio por departamento.
6. Convertir la lista en un mapa con la relación `nombre → salario`.

## 📂 Estructura del Proyecto
src/
└── main/
└── kotlin/
├── Main.kt
└── Empleado.kt

markdown
Copiar código

- **Empleado.kt** → Contiene la definición de la clase `Empleado`.
- **Main.kt** → Contiene la función `main` donde se realizan las operaciones.

## ▶️ Ejecución
1. Abrir el proyecto en **IntelliJ IDEA** (o cualquier IDE compatible con Kotlin).
2. Asegurarse de que el archivo `Main.kt` tiene la función principal `fun main()`.
3. Hacer clic derecho en `Main.kt` → **Run 'MainKt'**.
4. Ver la salida en la consola de ejecución.

## 🖥️ Ejemplo de salida
Empleados mayores de 30 años:
Empleado(nombre=Carlos, edad=32, salario=3200.0, departamento=Ventas)
Empleado(nombre=Javier, edad=35, salario=4000.0, departamento=TI)
Empleado(nombre=Marta, edad=42, salario=4500.0, departamento=TI)

Empleados agrupados por departamento:
Ventas: [Ana, Carlos]
Recursos Humanos: [Lucía]
TI: [Javier, Marta]

Salario promedio por departamento:
Ventas: 2850.0
Recursos Humanos: 2800.0
TI: 4250.0

Mapa nombre → salario:
{Ana=2500.0, Carlos=3200.0, Lucía=2800.0, Javier=4000.0, Marta=4500.0}

markdown
Copiar código

## 🛠️ Tecnologías
- **Lenguaje:** Kotlin
- **Editor:** IntelliJ IDEA

## ✍️ Autor
Santiago Castaño