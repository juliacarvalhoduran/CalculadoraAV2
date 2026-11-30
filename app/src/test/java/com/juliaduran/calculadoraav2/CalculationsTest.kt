package com.juliaduran.calculadoraav2
import com.juliaduran.calculadoraav2.domain.Calculations
import org.junit.Test
import org.junit.Assert.*
class CalculationsTest {
 @Test fun example(){assertEquals(22.49134948,Calculations.bmi(65.0,170.0),0.00001)}
 @Test fun boundaries(){assertEquals("Faixa adequada",Calculations.category(18.5));assertEquals("Sobrepeso",Calculations.category(25.0));assertEquals("Obesidade grau III",Calculations.category(40.0))}
 @Test fun invalid(){listOf("", "0", "-1", "NaN", "Infinity", "abc").forEach{assertNull(Calculations.parse(it))};assertEquals(65.5,Calculations.parse("65,5")!!,0.0)}
 @Test(expected=IllegalArgumentException::class) fun zeroHeight(){Calculations.bmi(65.0,0.0)}
}
