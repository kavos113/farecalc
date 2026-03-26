package com.github.kavos113.farecalc.repository

import org.neo4j.driver.AuthTokens
import org.neo4j.driver.Driver
import org.neo4j.driver.GraphDatabase

object DatabaseManager {
    lateinit var driver: Driver
        private set

    fun init(uri: String, username: String, password: String) {
        driver = GraphDatabase.driver(uri, AuthTokens.basic(username, password))

        Runtime.getRuntime().addShutdownHook(Thread {
            driver.close()
        })
    }
}