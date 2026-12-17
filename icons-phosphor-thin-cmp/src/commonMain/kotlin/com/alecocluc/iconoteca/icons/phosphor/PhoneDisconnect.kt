package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PhoneDisconnect: ImageVector
    get() {
        if (_PhoneDisconnect != null) {
            return _PhoneDisconnect!!
        }
        _PhoneDisconnect = ImageVector.Builder(
            name = "PhoneDisconnect",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.79f, 93f)
                curveTo(174.15f, 38.34f, 81.85f, 38.34f, 27.21f, 93f)
                curveTo(8.69f, 111.5f, 6.9f, 138.81f, 22.85f, 159.39f)
                arcToRelative(12f, 12f, 0f, false, false, 13.83f, 3.77f)
                lineToRelative(49f, -17.39f)
                lineToRelative(0.15f, -0.06f)
                arcToRelative(12f, 12f, 0f, false, false, 7.31f, -8.79f)
                lineToRelative(5.9f, -29.51f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 2.51f, -3f)
                arcToRelative(80.59f, 80.59f, 0f, false, true, 52.5f, -0.12f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 2.52f, 2.94f)
                lineTo(162.81f, 137f)
                arcToRelative(12f, 12f, 0f, false, false, 7.29f, 8.69f)
                lineToRelative(0.15f, 0.06f)
                lineToRelative(49.07f, 17.41f)
                arcToRelative(12f, 12f, 0f, false, false, 13.83f, -3.77f)
                curveTo(249.1f, 138.81f, 247.31f, 111.5f, 228.79f, 93f)
                close()
                moveToRelative(-2f, 61.51f)
                arcToRelative(4f, 4f, 0f, false, true, -4.61f, 1.21f)
                lineToRelative(-0.15f, -0.06f)
                lineTo(173f, 138.24f)
                arcToRelative(4f, 4f, 0f, false, true, -2.37f, -2.87f)
                lineToRelative(-6.21f, -29.75f)
                arcToRelative(12f, 12f, 0f, false, false, -7.75f, -8.87f)
                arcToRelative(88.63f, 88.63f, 0f, false, false, -57.74f, 0.14f)
                arcToRelative(12f, 12f, 0f, false, false, -7.72f, 9f)
                lineToRelative(-5.9f, 29.51f)
                arcTo(4f, 4f, 0f, false, true, 83f, 138.26f)
                lineToRelative(-49f, 17.38f)
                lineToRelative(-0.15f, 0.06f)
                arcToRelative(4f, 4f, 0f, false, true, -4.61f, -1.21f)
                curveToRelative(-13.42f, -17.3f, -11.9f, -40.26f, 3.69f, -55.85f)
                curveTo(58.65f, 72.85f, 93.33f, 60f, 128f, 60f)
                reflectiveCurveToRelative(69.35f, 12.89f, 95.13f, 38.68f)
                curveTo(238.71f, 114.23f, 240.24f, 137.19f, 226.82f, 154.49f)
                close()
                moveTo(220f, 200f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 200f)
                close()
            }
        }.build()
        return _PhoneDisconnect!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDisconnect: ImageVector? = null
