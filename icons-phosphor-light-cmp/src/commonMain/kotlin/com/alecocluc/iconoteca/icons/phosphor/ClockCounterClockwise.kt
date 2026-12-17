package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ClockCounterClockwise: ImageVector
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
                moveTo(134f, 80f)
                verticalLineToRelative(44.6f)
                lineToRelative(37.09f, 22.25f)
                arcToRelative(6f, 6f, 0f, false, true, -6.18f, 10.3f)
                lineToRelative(-40f, -24f)
                arcTo(6f, 6f, 0f, false, true, 122f, 128f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-6f, -46f)
                arcTo(93.4f, 93.4f, 0f, false, false, 61.51f, 61.56f)
                curveToRelative(-8.58f, 8.68f, -16f, 17f, -23.51f, 25.8f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(44.73f)
                curveTo(52.86f, 88.29f, 60.79f, 79.35f, 70f, 70f)
                arcToRelative(82f, 82f, 0f, true, true, 1.7f, 117.62f)
                arcToRelative(6f, 6f, 0f, true, false, -8.24f, 8.72f)
                arcTo(94f, 94f, 0f, true, false, 128f, 34f)
                close()
            }
        }.build()
        return _ClockCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ClockCounterClockwise: ImageVector? = null
