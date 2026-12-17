package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BracketsRound: ImageVector
    get() {
        if (_BracketsRound != null) {
            return _BracketsRound!!
        }
        _BracketsRound = ImageVector.Builder(
            name = "BracketsRound",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(82.33f, 222.19f)
                arcToRelative(12f, 12f, 0f, false, true, -16.5f, 4.09f)
                curveTo(64f, 225.16f, 20f, 198f, 20f, 128f)
                reflectiveCurveTo(64f, 30.84f, 65.83f, 29.72f)
                arcTo(12f, 12f, 0f, false, true, 78.24f, 50.25f)
                curveTo(76.71f, 51.21f, 44f, 72.31f, 44f, 128f)
                reflectiveCurveToRelative(32.85f, 76.88f, 34.25f, 77.75f)
                arcTo(12f, 12f, 0f, false, true, 82.33f, 222.19f)
                close()
                moveTo(190.17f, 29.72f)
                arcToRelative(12f, 12f, 0f, true, false, -12.42f, 20.53f)
                curveTo(179.15f, 51.12f, 212f, 72.19f, 212f, 128f)
                reflectiveCurveToRelative(-32.85f, 76.88f, -34.17f, 77.7f)
                arcToRelative(12f, 12f, 0f, true, false, 12.34f, 20.58f)
                curveTo(192f, 225.16f, 236f, 198f, 236f, 128f)
                reflectiveCurveTo(192f, 30.84f, 190.17f, 29.72f)
                close()
            }
        }.build()
        return _BracketsRound!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsRound: ImageVector? = null
