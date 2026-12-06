package com.audy.myrestaurantrecyclerview

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Restaurant(
    val name: String,
    val location: String,
    val rating: Double,
    val description: String,
    val photo: Int
) : Parcelable
