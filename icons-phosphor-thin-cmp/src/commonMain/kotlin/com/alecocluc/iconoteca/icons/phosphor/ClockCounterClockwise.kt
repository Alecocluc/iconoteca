package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ClockCounterClockwise: ImageVector
    get() {
        if (_ClockCounterClockwise != null) {
            return _ClockCounterClockwise!!
        }
        _ClockCounterClockwise = ImageVector.Builder(
            name = "ClockCounterClockwise",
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
                moveToRelative(-4f, -44f)
                arcTo(91.42f, 91.42f, 0f, false, false, 62.93f, 63f)
                curveTo(53.05f, 73f, 44.66f, 82.47f, 36f, 92.86f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(40.47f)
                curveTo(49.61f, 89f, 58.3f, 79f, 68.6f, 68.6f)
                arcToRelative(84f, 84f, 0f, true, true, 1.75f, 120.49f)
                arcToRelative(4f, 4f, 0f, true, false, -5.5f, 5.82f)
                arcTo(92f, 92f, 0f, true, false, 128f, 36f)
                close()
            }
        }.build()
        return _ClockCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ClockCounterClockwise: ImageVector? = null
