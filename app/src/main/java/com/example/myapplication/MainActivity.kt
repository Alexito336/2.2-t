package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity

// 1. CLASE PRINCIPAL DE LA PANTALLA (Usa ComponentActivity para proyectos modernos)
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Instanciar el validador
        val validador = ValidadorTelefonos()

        // BANCO DE PRUEBAS AUTOMATIZADO (Resultados en la pestaña Logcat)
        val casosDePrueba = listOf(
            "Parentesis y guiones LADA 3" to "(664) 123-4567",
            "Parentesis y guiones LADA 2" to "(55) 1234-5678",
            "Espacios como separadores"   to "33 1234 5678",
            "Sin separadores (10 digitos)" to "9991234567",
            "LADA invalida (99)"          to "99 1234 5678",
            "LADA invalida (000)"         to "(000) 123-4567",
            "Menos de 10 digitos"         to "55 123 456",
            "Mas de 10 digitos"           to "55 1234 56789",
            "Contiene letras"             to "(55) 123A-5678",
            "Parentesis sin cerrar"       to "(55 1234-5678",
            "Numero vacio"                to "",
            "Numero nulo"                 to null
        )

        Log.d("ValidadorTel", "--- INICIANDO PRUEBAS DESDE ANDROID STUDIO ---")

        for ((escenario, entrada) in casosDePrueba) {
            val res = validador.validarTelefonoMexicano(entrada)
            Log.d("ValidadorTel", "Caso: $escenario | Entrada: '${entrada ?: "[NULL]"}' | Valido: ${if (res.isValid) "SI" else "NO"} | Tipo: ${res.type} | Msg: ${res.message}")
        }
    }
}

// 2. MODELO DE RESPUESTA
data class ResultadoValidacion(
    val isValid: Boolean,
    val type: String,
    val digits: String,
    val message: String
)

// 3. CLASE VALIDADORA CON REGEX
class ValidadorTelefonos {

    private val regexFormato = Regex("^(\\(\\d{2,3}\\)|\\d{2,3})[- ]?\\d{3,4}[- ]?\\d{4}$|^\\d{10}$")
    private val regexLadas = Regex("^(664|55|33|81|222|999|477)\\d+")
    private val regexFijos = Regex("^(55|33|81)\\d+")

    fun validarTelefonoMexicano(numero: String?): ResultadoValidacion {
        if (numero.isNullOrEmpty()) {
            return ResultadoValidacion(false, "N/A", "", "Error: Numero vacio o nulo")
        }

        if (!numero.matches(regexFormato)) {
            return ResultadoValidacion(false, "Invalido", "", "Error: Estructura incorrecta o letras")
        }

        val digitosPuros = numero.replace(Regex("\\D"), "")

        if (digitosPuros.length != 10) {
            return ResultadoValidacion(false, "Invalido", digitosPuros, "Error: No tiene 10 digitos")
        }

        if (!digitosPuros.matches(regexLadas)) {
            return ResultadoValidacion(false, "Invalido", digitosPuros, "Error: LADA no autorizada")
        }

        val tipo = if (digitosPuros.matches(regexFijos)) "Fijo" else "Movil"

        return ResultadoValidacion(true, tipo, digitosPuros, "Numero valido")
    }
}