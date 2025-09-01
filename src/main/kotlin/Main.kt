fun main() {
    // 2. Lista de empleados
    val empleados = listOf(
        Empleado("Ana", 25, 2500.0, "Ventas"),
        Empleado("Carlos", 32, 3200.0, "Ventas"),
        Empleado("Lucía", 28, 2800.0, "Recursos Humanos"),
        Empleado("Javier", 35, 4000.0, "TI"),
        Empleado("Marta", 42, 4500.0, "TI")
    )

    // 3. Filtrar mayores de 30 años
    val mayores30 = empleados.filter { it.edad > 30 }
    println("Empleados mayores de 30 años:")
    mayores30.forEach { println(it) }

    // 4. Agrupar por departamento
    val agrupados = empleados.groupBy { it.departamento }
    println("\nEmpleados agrupados por departamento:")
    agrupados.forEach { (departamento, lista) ->
        println("$departamento: ${lista.map { it.nombre }}")
    }

    // 5. Salario promedio por departamento
    val promedioPorDepto = empleados.groupBy { it.departamento }
        .mapValues { (_, lista) -> lista.map { it.salario }.average() }
    println("\nSalario promedio por departamento:")
    promedioPorDepto.forEach { (depto, promedio) ->
        println("$depto: $promedio")
    }

    // 6. Convertir a mapa nombre → salario
    val mapaNombreSalario = empleados.associate { it.nombre to it.salario }
    println("\nMapa nombre → salario:")
    println(mapaNombreSalario)
}
