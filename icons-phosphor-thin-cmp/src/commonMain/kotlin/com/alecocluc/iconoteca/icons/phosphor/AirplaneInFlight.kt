package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AirplaneInFlight: ImageVector
    get() {
        if (_AirplaneInFlight != null) {
            return _AirplaneInFlight!!
        }
        _AirplaneInFlight = ImageVector.Builder(
            name = "AirplaneInFlight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 216f)
                close()
                moveToRelative(24f, -80f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(61.06f)
                arcToRelative(35.79f, 35.79f, 0f, false, true, -34.48f, -25.66f)
                lineTo(12.52f, 91.45f)
                arcTo(12f, 12f, 0f, false, true, 24f, 76f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineTo(57.66f, 100f)
                horizontalLineToRelative(29.7f)
                lineTo(76.63f, 67.79f)
                arcTo(12f, 12f, 0f, false, true, 88f, 52f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineTo(145.66f, 100f)
                horizontalLineTo(208f)
                arcTo(36f, 36f, 0f, false, true, 244f, 136f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, -2.83f, -1.17f)
                lineTo(94.35f, 60f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -3.8f, 5.26f)
                lineTo(96.7f, 102.74f)
                arcTo(4f, 4f, 0f, false, true, 92.91f, 108f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, -1.17f)
                lineTo(30.35f, 84f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -3.83f, 5.15f)
                lineToRelative(14.07f, 46.9f)
                arcTo(27.83f, 27.83f, 0f, false, false, 61.06f, 156f)
                horizontalLineTo(236f)
                close()
            }
        }.build()
        return _AirplaneInFlight!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneInFlight: ImageVector? = null
