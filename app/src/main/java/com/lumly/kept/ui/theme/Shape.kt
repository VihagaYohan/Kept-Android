package com.lumly.kept.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// Design system corner radius tokens
val RadiusExtraSmall = 4.dp
val RadiusSmall = 8.dp
val RadiusMedium = 16.dp
val RadiusLarge = 24.dp
val RadiusExtraLarge = 32.dp
val RadiusFull = 999.dp

val Shapes = Shapes(
    extraSmall = RoundedCornerShape(RadiusExtraSmall),
    small = RoundedCornerShape(RadiusSmall),
    medium = RoundedCornerShape(RadiusMedium),
    large = RoundedCornerShape(RadiusLarge),
    extraLarge = RoundedCornerShape(RadiusExtraLarge)
)
