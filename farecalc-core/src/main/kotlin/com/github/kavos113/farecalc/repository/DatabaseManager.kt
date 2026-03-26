package com.github.kavos113.farecalc.repository

import org.neo4j.driver.AuthTokens
import org.neo4j.driver.Driver
import org.neo4j.driver.GraphDatabase

object DatabaseManager {
    lateinit var driver: Driver
        private set

    lateinit var dbName: String
        private set

    fun init() {
        val uri = System.getenv("NEO4J_URI") ?: "bolt://localhost:7687"
        val username = System.getenv("NEO4J_USERNAME") ?: "neo4j"
        val password = System.getenv("NEO4J_PASSWORD") ?: "password"
        dbName = System.getenv("NEO4J_DB") ?: "neo4j"

        driver = GraphDatabase.driver(uri, AuthTokens.basic(username, password))

        Runtime.getRuntime().addShutdownHook(Thread {
            driver.close()
        })
    }
}