package app.sunbeam.model

enum class Species { DOG, CAT }

data class Pet(val id: Int, val species: Species, val breed: String?, val name: String)
