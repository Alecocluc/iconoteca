package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EggCrack: ImageVector
    get() {
        if (_EggCrack != null) {
            return _EggCrack!!
        }
        _EggCrack = ImageVector.Builder(
            name = "EggCrack",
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
                curveToRelative(10.52f, 0f, 24.12f, 9f, 36.78f, 23.77f)
                lineTo(123.52f, 100f)
                arcToRelative(6f, 6f, 0f, false, false, 3f, 9.82f)
                lineTo(153f, 116.43f)
                lineToRelative(-6.87f, 34.39f)
                arcToRelative(6f, 6f, 0f, false, false, 4.7f, 7.06f)
                arcTo(6.08f, 6.08f, 0f, false, false, 152f, 158f)
                arcToRelative(6f, 6f, 0f, false, false, 5.87f, -4.82f)
                lineToRelative(8f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, -4.42f, -7f)
                lineToRelative(-22.37f, -5.59f)
                lineToRelative(33.2f, -37.2f)
                quadToRelative(1.36f, 1.92f, 2.72f, 3.94f)
                curveToRelative(17.15f, 25.73f, 27f, 56.59f, 27f, 84.67f)
                arcTo(74.09f, 74.09f, 0f, false, true, 128f, 226f)
                close()
            }
        }.build()
        return _EggCrack!!
    }

@Suppress("ObjectPropertyName")
private var _EggCrack: ImageVector? = null
