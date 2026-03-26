package com.github.kavos113.farecalc.batch

import com.github.kavos113.farecalc.repository.Section
import com.github.kavos113.farecalc.repository.createStations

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
    const val masterFile = "/data/files.csv"
    const val dataDir = "/data/"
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

    val sections = files
        .flatMap { file ->
            val stations = readLineFile(file.path)

            stations.zipWithNext { from, to ->
                println("Processing section: ${from.name} to ${to.name} on line ${file.name} with distance ${to.distance - from.distance}")

                val toDistance = (to.distance * 10).toInt()
                val fromDistance = (from.distance * 10).toInt()

                Section(
                    from = from.name,
                    to = to.name,
                    line = file.name,
                    distance = toDistance - fromDistance
                )
            }
        }

    createStations(sections)
}

fun readLineFile(path: String): List<Station> {
    val inputStream = object {}.javaClass.getResourceAsStream("${SeedData.dataDir}$path")
        ?: throw IllegalStateException("Line file not found: $path")

    val stations = mutableListOf<Station>()
    inputStream.bufferedReader().use { reader ->
        reader.lineSequence()
            .drop(1)
            .forEach { line ->
                val parts = line.split(",")
                if (parts.size == 2) {
                    val station = Station(parts[0], parts[1].toDoubleOrNull() ?: 0.0)

                    stations.add(station)
                } else {
                    println("Invalid line format: $line")
                }
            }
    }

    return stations
}