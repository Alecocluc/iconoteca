package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ClockClockwise: ImageVector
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
                moveTo(132f, 80f)
                verticalLineToRelative(45.74f)
                lineToRelative(38.06f, 22.83f)
                arcToRelative(4f, 4f, 0f, false, true, -4.12f, 6.86f)
                lineToRelative(-40f, -24f)
                arcTo(4f, 4f, 0f, false, true, 124f, 128f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(92f, -20f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(92.85f)
                curveTo(211.33f, 82.46f, 203f, 73f, 193.05f, 63f)
                arcToRelative(92f, 92f, 0f, true, false, -1.9f, 132f)
                arcToRelative(4f, 4f, 0f, false, false, -5.5f, -5.82f)
                arcToRelative(84f, 84f, 0f, true, true, 1.73f, -120.5f)
                curveTo(197.7f, 79f, 206.39f, 89f, 215.53f, 100f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 224f, 60f)
                close()
            }
        }.build()
        return _ClockClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ClockClockwise: ImageVector? = null
