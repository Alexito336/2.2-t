package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier

// 1. MODELO DE DATOS
data class Producto(
    val nombre: String,
    val categoria: String?,
    val precio: Double,
    val existencia: Int
)

// 2. ANALIZADOR DE INVENTARIO
class InventarioAnalyzer {
    private val productos = listOf(
        Producto("Laptop Asus", "Electronica", 15499.0, 8),
        Producto("Mouse Inalambrico", "Electronica", 350.0, 25),
        Producto("Teclado Mecanico", "Electronica", 1200.0, 0),
        Producto("Cafetera Oster", "Hogar", 899.0, 3),
        Producto("Sarten T-Fal", "Hogar", 450.0, 12),
        Producto("Licuadora Ninja", "Hogar", 2300.0, 1),
        Producto("Camisa Casual", "Ropa", 599.0, 15),
        Producto("Pantalon Jean", "Ropa", 799.0, 2),
        Producto("Tenis Deportivos", "Ropa", 1899.0, 6),
        Producto("Martillo Truper", "Ferreteria", 180.0, 20),
        Producto("Destornillador", "Ferreteria", 85.0, 0),
        Producto("Cinta Aislar", null, 45.0, 50),
        Producto("Llavero Multiusos", null, 120.0, 4),
        Producto("Paquete Pilas AA", "Electronica", 250.0, 14),
        Producto("Almohada Memory Foam", null, 650.0, 0)
    )

    fun generarReporteCompleto() {
        println("==========================================================================")
        println("                REPORTE FINAL: SMART INVENTORY ANALYZER                   ")
        println("==========================================================================")

        println("\n--- LISTADO COMPLETO DE PRODUCTOS ---")
        println(String.format("%-22s | %-15s | %-10s | %-10s", "Nombre", "Categoria", "Precio", "Existencia"))
        println("-".repeat(65))
        productos.forEach { prod ->
            val catTexto = prod.categoria ?: "[SIN CATEGORIA]"
            println(String.format("%-22s | %-15s | $%-9.2f | %-10d", prod.nombre, catTexto, prod.precio, prod.existencia))
        }

        println("\n--- CLASIFICACION POR RANGO DE PRECIOS ---")
        val economicos = productos.filter { it.precio < 500 }
        val intermedios = productos.filter { it.precio in 500.0..2000.0 }
        val premium = productos.filter { it.precio > 2000 }
        println("Economicos (< $500): ${economicos.size} productos")
        println("Intermedios ($500 - $2000): ${intermedios.size} productos")
        println("Premium (> $2000): ${premium.size} productos")

        println("\n--- PRODUCTOS AGOTADOS ---")
        val agotados = productos.filter { it.existencia == 0 }
        if (agotados.isEmpty()) println("Ninguno") else agotados.forEach { println("- ${it.nombre}") }

        println("\n--- PRODUCTOS CON INVENTARIO BAJO ---")
        val bajo = productos.filter { it.existencia in 1..3 }
        if (bajo.isEmpty()) println("Ninguno") else bajo.forEach { println("- ${it.nombre} (${it.existencia} uds)") }

        println("\n--- AGRUPACION POR CATEGORIA ---")
        val agrupados = productos.groupBy { it.categoria }
        agrupados.forEach { (categoria, lista) ->
            println(" * ${categoria ?: "SIN CATEGORIA"} (${lista.size} productos):")
            lista.forEach { println("   -> ${it.nombre} ($${it.precio})") }
        }

        val valorTotal = productos.sumOf { it.precio * it.existencia }
        val promedio = productos.map { it.precio }.average()
        val caro = productos.maxByOrNull { it.precio }
        val menosStock = productos.minByOrNull { it.existencia }

        println("\n==========================================================================")
        println("                          ESTADISTICAS GENERALES                          ")
        println("==========================================================================")
        println(String.format("Valor Total del Inventario : $%.2f", valorTotal))
        println(String.format("Precio Promedio del Catalogo: $%.2f", promedio))
        println("Producto mas Caro           : ${caro?.nombre} ($${caro?.precio})")
        println("Producto con Menor Stock    : ${menosStock?.nombre} (${menosStock?.existencia} uds)")
    }
}

// 3. ACTIVIDAD PRINCIPAL MÓVIL (Usa ComponentActivity nativa de Compose)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Ejecuta el analizador automáticamente en la consola al iniciar la App
        val analyzer = InventarioAnalyzer()
        analyzer.generarReporteCompleto()

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Text(text = "Proyecto del Inventario Iniciado. Revisa la pestaña 'Logcat' abajo.")
                }
            }
        }
    }
}