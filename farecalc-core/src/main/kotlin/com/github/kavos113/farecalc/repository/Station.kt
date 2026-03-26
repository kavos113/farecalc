package com.github.kavos113.farecalc.repository

import org.neo4j.driver.SessionConfig

data class Section(
    val from: String,
    val to: String,
    val line: String,
    val distance: Int
)

fun createStations(section: List<Section>) {
    DatabaseManager.driver.session(SessionConfig.forDatabase(DatabaseManager.dbName)).use { session ->
        session.executeWrite { tx ->
            val query = $$"""
                UNWIND $sections AS section
                
                MERGE (s1:Station {name: section.from})
                MERGE (s2:Station {name: section.to})
                
                MERGE (l:Line {name: section.line})
                
                MERGE (s1)-[:BELONGS_TO]->(l)
                MERGE (s2)-[:BELONGS_TO]->(l)
                
                MERGE (s1)-[r:CONNECTED_TO {line: section.line}]->(s2)
                SET r.distance = section.distance
                MERGE (s2)-[r2:CONNECTED_TO {line: section.line}]->(s1)
                SET r2.distance = section.distance
            """.trimIndent()

            val data = section.map {
                mapOf(
                    "from" to it.from,
                    "to" to it.to,
                    "line" to it.line,
                    "distance" to it.distance
                )
            }

            val result = tx.run(query, mapOf("sections" to data))
            result.consume()

            Unit
        }
    }
}