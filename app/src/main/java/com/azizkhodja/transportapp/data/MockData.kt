package com.azizkhodja.transportapp.data

import com.azizkhodja.transportapp.model.Route
import com.azizkhodja.transportapp.model.Stop
import com.azizkhodja.transportapp.model.Ticket
import com.azizkhodja.transportapp.model.User

object MockData {

    val routes = listOf(
        Route(1, "bus", "45", "Chilonzor", "Yunusobod", 1500, "25 daq", true),
        Route(2, "metro", "M1", "Hamid Olimjon", "Buyuk Ipak Yo'li", 1400, "18 daq", true),
        Route(3, "bus", "97", "Sergeli", "Markaz", 1500, "40 daq", false),
        Route(4, "taxi", "Yandex Go", "Istalgan joy", "Istalgan joy", 8000, "10 daq", true),
        Route(5, "train", "T3", "Toshkent", "Samarqand", 45000, "2 soat", true)
    )

    val stops = listOf(
        Stop(1, "Chilonzor metro", "120m", listOf("M1", "45")),
        Stop(2, "Yunusobod 1-kvartal", "340m", listOf("97")),
        Stop(3, "Beruniy", "500m", listOf("M2", "45"))
    )

    val user = User(
        name = "Azizxo\'ja Azimxo\'jayev",
        phone = "+998 99 786 35 70",
        balance = 45000
    )

    val tickets = listOf(
        Ticket(1, "45-avtobus", "Chilonzor → Yunusobod", "2025-05-07", 1500),
        Ticket(2, "M1-metro", "Hamid Olimjon → Buyuk Ipak Yo'li", "2025-05-06", 1400)
    )
}
