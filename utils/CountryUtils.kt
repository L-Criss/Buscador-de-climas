package com.tecsup.weatherexplorer.utils

object CountryUtils {

    private val countries = mapOf(

        "PE" to "Perú",

        "US" to "Estados Unidos",

        "MX" to "México",

        "AR" to "Argentina",

        "CL" to "Chile",

        "CO" to "Colombia",

        "ES" to "España"

    )

    fun getName(code: String): String {

        return countries[code] ?: code

    }

}