package com.gituhb.kavos113.repository

import com.gituhb.kavos113.model.FareRequest
import com.gituhb.kavos113.model.Path

fun getPaths(request: FareRequest): Path {
    DatabaseManager.driver.session()

    return Path(
        stations = listOf(request.startStation, request.endStation),
        totalFare = 100
    )
}