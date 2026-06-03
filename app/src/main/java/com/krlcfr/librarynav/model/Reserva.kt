package com.krlcfr.librarynav.model

data class Reserva(
    val nombreLibro: String,
    val autor: String,
    val fechaReserva: String,
    val codigoReserva: String,
    val estado: String
)
