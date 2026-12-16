package app.sunbeam.model

import java.time.DayOfWeek
import java.time.LocalDate

sealed interface Recurrence {

    fun isDue(date: LocalDate): Boolean =
        when (this) {
            Daily -> true
            is Weekly -> date.dayOfWeek in daysOfWeek
            is MonthlyOnDay -> date.dayOfMonth == dayOfMonth
            MonthlyOnLastDay -> date.dayOfMonth == date.lengthOfMonth()
        }

    data object Daily: Recurrence

    data class Weekly(
        val daysOfWeek: Set<DayOfWeek>
    ) : Recurrence {
        init {
          require(daysOfWeek.isNotEmpty()) { "Weekly must not be empty" }
       }
    }

    data class MonthlyOnDay(val dayOfMonth: Int) : Recurrence {
        init {
            require(dayOfMonth in 1..28) { "dayOfMonth must be 1..28, was $dayOfMonth" }
        }
    }

    data object MonthlyOnLastDay : Recurrence
}

