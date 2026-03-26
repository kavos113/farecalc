package com.github.kavos113.farecalc.batch

data class CsvFile(
    val company: String,
    val name: String,
    val path: String
)

data class Station(
    val name: String,
    val distance: Double
)

object SeedData {
    val masterFile = "/data/files.csv"
    val dataDir = "/data/"
}

fun main() {
    val inputStream = object {}.javaClass.getResourceAsStream(SeedData.masterFile)
        ?: throw IllegalStateException("Master file not found: ${SeedData.masterFile}")

    val files = mutableListOf<CsvFile>()
    inputStream.bufferedReader().use { reader ->
        reader.lineSequence()
            .drop(1)
            .forEach { line ->
                val parts = line.split(",")
                if (parts.size == 3) {
                    val csvFile = CsvFile(parts[0], parts[1], parts[2])

                    files.add(csvFile)
                } else {
                    println("Invalid line format: $line")
                }
            }
    }

    println("Seeded ${files.size} files:")
    files.forEach { println(it) }
}