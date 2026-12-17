package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ClockClockwise: ImageVector
    get() {
        if (_ClockClockwise != null) {
            return _ClockClockwise!!
        }
        _ClockClockwise = ImageVector.Builder(
            name = "ClockClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 80f)
                verticalLineToRelative(43.47f)
                lineToRelative(36.12f, 21.67f)
                arcToRelative(8f, 8f, 0f, false, true, -8.24f, 13.72f)
                lineToRelative(-40f, -24f)
                arcTo(8f, 8f, 0f, false, true, 120f, 128f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(91.06f, -23.39f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(206f, 70.71f)
                curveToRelative(-3.23f, -3.51f, -6.56f, -7f, -10.1f, -10.59f)
                arcToRelative(96f, 96f, 0f, true, false, -2f, 137.7f)
                arcToRelative(8f, 8f, 0f, false, false, -11f, -11.64f)
                arcTo(80f, 80f, 0f, true, true, 184.54f, 71.4f)
                curveToRelative(3.54f, 3.58f, 6.87f, 7.1f, 10.11f, 10.63f)
                lineTo(178.34f, 98.34f)
                arcTo(8f, 8f, 0f, false, false, 184f, 112f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 227.06f, 56.61f)
                close()
            }
        }.build()
        return _ClockClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ClockClockwise: ImageVector? = null
