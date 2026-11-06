package org.insbaixcamp.appfitnessa

import org.insbaixcamp.appfitnessa.tools.CalcularIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalcularIMCTest {
    @Test
    fun calcularIMCPesNormal(){
        var pesActual = 75.0
        var alçada = 175
        var imc = CalcularIMC.calcularIMC(pesActual, alçada)
        assertEquals(24.49, imc,0.1)
    }

    }
