package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Egg: ImageVector
    get() {
        if (_Egg != null) {
            return _Egg!!
        }
        _Egg = ImageVector.Builder(
            name = "Egg",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(185f, 60.67f)
                curveTo(167.18f, 34f, 145.87f, 18f, 128f, 18f)
                reflectiveCurveTo(88.82f, 34f, 71f, 60.67f)
                curveTo(52.57f, 88.32f, 42f, 121.61f, 42f, 152f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                curveTo(214f, 121.61f, 203.43f, 88.32f, 185f, 60.67f)
                close()
                moveTo(128f, 226f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, -74f, -74f)
                curveToRelative(0f, -28.08f, 9.84f, -58.94f, 27f, -84.67f)
                curveTo(96.11f, 44.65f, 114.56f, 30f, 128f, 30f)
                reflectiveCurveToRelative(31.89f, 14.65f, 47f, 37.33f)
                curveToRelative(17.15f, 25.73f, 27f, 56.59f, 27f, 84.67f)
                arcTo(74.09f, 74.09f, 0f, false, true, 128f, 226f)
                close()
            }
        }.build()
        return _Egg!!
    }

@Suppress("ObjectPropertyName")
private var _Egg: ImageVector? = null
