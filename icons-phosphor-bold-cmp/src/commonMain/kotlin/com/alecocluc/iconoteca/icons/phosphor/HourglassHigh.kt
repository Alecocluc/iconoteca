package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HourglassHigh: ImageVector
    get() {
        if (_HourglassHigh != null) {
            return _HourglassHigh!!
        }
        _HourglassHigh = ImageVector.Builder(
            name = "HourglassHigh",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 20f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 40f)
                verticalLineTo(76f)
                arcToRelative(20.1f, 20.1f, 0f, false, false, 8f, 16f)
                lineToRelative(48f, 36f)
                lineTo(60f, 164f)
                arcToRelative(20.1f, 20.1f, 0f, false, false, -8f, 16f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(180.36f)
                arcToRelative(20.13f, 20.13f, 0f, false, false, -7.94f, -16f)
                lineTo(147.9f, 128f)
                lineToRelative(48.16f, -36.4f)
                arcToRelative(20.13f, 20.13f, 0f, false, false, 7.94f, -16f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 184f, 20f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineTo(60f)
                horizontalLineTo(76f)
                verticalLineTo(44f)
                close()
                moveToRelative(-52f, 69f)
                lineTo(89.33f, 84f)
                horizontalLineToRelative(77f)
                close()
                moveToRelative(52f, 99f)
                horizontalLineTo(76f)
                verticalLineTo(182f)
                lineToRelative(52f, -39f)
                lineToRelative(52f, 39.33f)
                close()
            }
        }.build()
        return _HourglassHigh!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassHigh: ImageVector? = null
