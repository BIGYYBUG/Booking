package com.example.booking.model

data class Booking(
    val shipReference: String,
    val shipToken: String,
    val canIssueTicketChecking: Boolean,
    val expiryTime: String,
    val duration: Int,
    val segments: List<Segment>
)

data class Segment(
    val id: Int,
    val originAndDestinationPair: OriginDestinationPair
)

data class OriginDestinationPair(
    val origin: Port,
    val destination: Port,
    val originCity: String,
    val destinationCity: String
)

data class Port(
    val code: String,
    val displayName: String,
    val url: String
)
