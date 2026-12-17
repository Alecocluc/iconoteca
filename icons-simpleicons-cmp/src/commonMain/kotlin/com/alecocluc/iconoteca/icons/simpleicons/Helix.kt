package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Helix: ImageVector
    get() {
        if (_Helix != null) {
            return _Helix!!
        }
        _Helix = ImageVector.Builder(
            name = "Helix",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.968f, 4.97f)
                lineTo(4.364f, 0f)
                verticalLineToRelative(3.55f)
                curveToRelative(0f, 0.449f, 0.239f, 0.863f, 0.627f, 1.087f)
                lineToRelative(4.276f, 2.47f)
                close()
                moveToRelative(5.339f, 3.083f)
                lineToRelative(-3.7f, 2.138f)
                lineToRelative(4.86f, 2.807f)
                curveToRelative(0.11f, -0.19f, 0.17f, -0.407f, 0.17f, -0.633f)
                verticalLineTo(9.552f)
                curveToRelative(0f, -0.452f, -0.241f, -0.87f, -0.633f, -1.096f)
                close()
                moveToRelative(1.33f, 12.397f)
                curveToRelative(0f, -0.449f, -0.24f, -0.863f, -0.627f, -1.087f)
                lineToRelative(-4.253f, -2.456f)
                lineToRelative(-3.7f, 2.137f)
                lineTo(19.637f, 24f)
                close()
                moveToRelative(-13.92f, -4.49f)
                lineToRelative(3.7f, -2.137f)
                curveToRelative(-2.703f, -1.562f, -4.884f, -2.82f, -4.884f, -2.82f)
                arcToRelative(1.26f, 1.26f, 0f, false, false, -0.17f, 0.632f)
                verticalLineToRelative(2.813f)
                curveToRelative(0f, 0.452f, 0.242f, 0.87f, 0.634f, 1.096f)
                close()
                moveToRelative(-0.287f, -1.252f)
                arcToRelative(0.93f, 0.93f, 0f, false, true, 0.343f, -0.342f)
                lineToRelative(12.455f, -7.194f)
                lineToRelative(-0.01f, 0.007f)
                lineToRelative(0.786f, -0.455f)
                curveToRelative(0.392f, -0.226f, 0.633f, -0.643f, 0.633f, -1.096f)
                verticalLineTo(2.815f)
                curveToRelative(0f, -0.452f, -0.241f, -0.87f, -0.633f, -1.096f)
                lineToRelative(-0.765f, -0.442f)
                arcToRelative(0.944f, 0.944f, 0f, false, true, -0.005f, 1.617f)
                lineToRelative(-0.006f, 0.004f)
                lineToRelative(-13.231f, 7.641f)
                arcToRelative(1.26f, 1.26f, 0f, false, false, -0.633f, 1.096f)
                verticalLineToRelative(2.813f)
                curveToRelative(0f, 0.453f, 0.24f, 0.87f, 0.633f, 1.096f)
                lineToRelative(0.72f, 0.416f)
                horizontalLineToRelative(0.002f)
                arcToRelative(0.944f, 0.944f, 0f, false, true, -0.29f, -1.252f)
                moveToRelative(12.873f, -6.652f)
                arcToRelative(0.945f, 0.945f, 0f, false, true, -0.07f, 1.575f)
                lineToRelative(-0.005f, 0.004f)
                lineToRelative(-13.231f, 7.641f)
                arcToRelative(1.26f, 1.26f, 0f, false, false, -0.633f, 1.096f)
                verticalLineToRelative(2.813f)
                curveToRelative(0f, 0.452f, 0.24f, 0.87f, 0.633f, 1.096f)
                lineToRelative(0.765f, 0.442f)
                arcToRelative(0.945f, 0.945f, 0f, false, true, 0.01f, -1.62f)
                lineToRelative(12.456f, -7.194f)
                lineToRelative(-0.01f, 0.006f)
                lineToRelative(0.786f, -0.454f)
                curveToRelative(0.392f, -0.226f, 0.633f, -0.644f, 0.633f, -1.096f)
                verticalLineTo(9.552f)
                curveToRelative(0f, -0.453f, -0.241f, -0.87f, -0.633f, -1.096f)
                lineToRelative(-0.697f, -0.403f)
                close()
            }
        }.build()
        return _Helix!!
    }

@Suppress("ObjectPropertyName")
private var _Helix: ImageVector? = null
