package com.github.kavos113.farecalc.repository

import com.github.kavos113.farecalc.model.FareRequest
import com.github.kavos113.farecalc.model.Path

fun getPaths(request: FareRequest): Path {
    DatabaseManager.driver.session()

    return Path(
        stations = listOf(request.startStation, request.endStation),
        totalFare = 100
    )
}