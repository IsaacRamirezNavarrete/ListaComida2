package com.example.listacomida.data

import com.example.listacomida.R
import com.example.listacomida.model.Platillo

class DataSourse {
    fun loadPlatillos(): List<Platillo>{
        return listOf(
            Platillo(R.string.desayuno_name,R.string.desayuno_precio,R.string.desayuno_oferta,R.drawable.desayuno),
            Platillo(R.string.hamburguesa_name,R.string.hamburguesa_precio,R.string.hamburguesa_oferta,R.drawable.hamburger),
            Platillo(R.string.pizza_name,R.string.pizza_precio,R.string.pizza_oferta,R.drawable.pizza),
            Platillo(R.string.postre_name,R.string.postre_precio,R.string.postre_oferta,R.drawable.postre),
            Platillo(R.string.pozole_name,R.string.pozole_precio,R.string.pozole_oferta,R.drawable.pozole),
            Platillo(R.string.tacos_name,R.string.tacos_precio,R.string.tacos_oferta,R.drawable.tacos),

            )
    }
}