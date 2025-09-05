package com.example.listacomida.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Platillo(
    @StringRes val stringResourceId: Int,
    val Precio: Int,
    val Oferta: Int,
    @DrawableRes val drawableResourceId: Int,
)
