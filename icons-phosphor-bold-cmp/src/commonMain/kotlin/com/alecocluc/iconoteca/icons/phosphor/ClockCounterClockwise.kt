package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ClockCounterClockwise: ImageVector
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
                moveTo(140f, 80f)
                verticalLineToRelative(41.21f)
                lineToRelative(34.17f, 20.5f)
                arcToRelative(12f, 12f, 0f, true, true, -12.34f, 20.58f)
                lineToRelative(-40f, -24f)
                arcTo(12f, 12f, 0f, false, true, 116f, 128f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(128f, 28f)
                arcTo(99.38f, 99.38f, 0f, false, false, 57.24f, 57.34f)
                curveToRelative(-4.69f, 4.74f, -9f, 9.37f, -13.24f, 14f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(57.77f)
                curveTo(63f, 86f, 68.37f, 80.22f, 74.26f, 74.26f)
                arcToRelative(76f, 76f, 0f, true, true, 1.58f, 109f)
                arcToRelative(12f, 12f, 0f, false, false, -16.48f, 17.46f)
                arcTo(100f, 100f, 0f, true, false, 128f, 28f)
                close()
            }
        }.build()
        return _ClockCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ClockCounterClockwise: ImageVector? = null
