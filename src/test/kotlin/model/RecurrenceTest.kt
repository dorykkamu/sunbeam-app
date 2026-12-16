package app.sunbeam.model


import java.time.DayOfWeek.*
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class RecurrenceTest {

    private val weekly = Recurrence.Weekly(setOf(MONDAY, THURSDAY))
    private val monthly = Recurrence.MonthlyOnDay(28)
    private val monthlyOnLastDay = Recurrence.MonthlyOnLastDay

    @Test
    fun `daily is due on any day`() {
        assertTrue(Recurrence.Daily.isDue(LocalDate.of(2026, 12, 14)))
    }

    @Test
    fun `weekly is due on selected day of the week`() {
        assertTrue(weekly.isDue(LocalDate.of(2026, 12, 14)))
        assertTrue(weekly.isDue(LocalDate.of(2026, 12, 17)))
    }

    @Test
    fun `weekly is not due on other days`() {
        assertFalse(weekly.isDue(LocalDate.of(2026, 12, 15)))
    }

    @Test
    fun `weekly rejects an empty set`() {
        assertFailsWith<IllegalArgumentException> {Recurrence.Weekly(emptySet())}
    }

    @Test
    fun `monthly is due on selected day of the month`() {
        assertTrue(monthly.isDue(LocalDate.of(2026, 12, 28)))
    }

    @Test
    fun `monthly is not due on other days`() {
        assertFalse(monthly.isDue(LocalDate.of(2026, 12, 29)))
    }

    @Test
    fun `monthly rejects invalid input that occurs after 28`() {
        assertFailsWith<IllegalArgumentException> {Recurrence.MonthlyOnDay(29)}
    }

    @Test
    fun `monthly on last day of month is due on 31st in a 31-day month`() {
        assertTrue(monthlyOnLastDay.isDue(LocalDate.of(2026, 12, 31)))
        assertFalse(monthlyOnLastDay.isDue(LocalDate.of(2026, 12, 30)))
    }

    @Test
    fun `monthly on last day is due on 28th feb in a normal year`() {
        assertTrue(monthlyOnLastDay.isDue(LocalDate.of(2026, 2, 28)))
    }

    @Test
    fun `monthly on last day is due on 29th feb in a leap year, not 28th`() {
        assertTrue(monthlyOnLastDay.isDue(LocalDate.of(2028, 2, 29)))
        assertFalse(monthlyOnLastDay.isDue(LocalDate.of(2028, 2, 28)))
    }


}