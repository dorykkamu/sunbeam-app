package app.sunbeam.model

import java.time.LocalDate
import java.time.LocalTime

data class Routine(val id: Int, val petId: Int, val title: String, val dueTime: LocalTime, val recurrence: Recurrence) {



}

