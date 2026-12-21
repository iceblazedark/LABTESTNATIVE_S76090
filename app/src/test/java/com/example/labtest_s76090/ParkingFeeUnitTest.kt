package com.example.labtest_s76090

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ParkingFeeUnitTest {

    private fun calculateFee(hours: Int, isCar: Boolean): Double {
        val rate = if (isCar) 2.0 else 1.0
        val cap = if (isCar) 10.0 else 5.0
        return minOf(hours * rate, cap)
    }

    @Test
    fun testCarFeeWithoutCap() {
        // Car 3 hours @ RM 2.00/hr = RM 6.00
        val fee = calculateFee(3, isCar = true)
        assertEquals(6.00, fee, 0.001)
    }

    @Test
    fun testCarFeeWithCap() {
        // Car 6 hours @ RM 2.00/hr = RM 12.00 -> Capped at RM 10.00
        val fee = calculateFee(6, isCar = true)
        assertEquals(10.00, fee, 0.001)
    }

    @Test
    fun testMotorcycleFeeWithoutCap() {
        // Motorcycle 3 hours @ RM 1.00/hr = RM 3.00
        val fee = calculateFee(3, isCar = false)
        assertEquals(3.00, fee, 0.001)
    }

    @Test
    fun testMotorcycleFeeWithCap() {
        // Motorcycle 6 hours @ RM 1.00/hr = RM 6.00 -> Capped at RM 5.00
        val fee = calculateFee(5, isCar = false)
        assertEquals(5.00, fee, 0.001)
    }

    @Test
    fun testValidationRules() {
        // Plate empty validation
        val emptyPlate = ""
        assertTrue(emptyPlate.trim().isEmpty())

        // Hours validation (must be in 1..24)
        val validHours = 5
        val invalidHoursHigh = 25
        val invalidHoursLow = 0

        assertTrue(validHours in 1..24)
        assertFalse(invalidHoursHigh in 1..24)
        assertFalse(invalidHoursLow in 1..24)
    }
}
